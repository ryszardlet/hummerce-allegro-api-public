package com.hummerce.modules.allegroApi.utils;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.hummerce.modules.allegroApi.offer.model.SaleProductOffer;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.media.ArraySchema;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.parser.OpenAPIV3Parser;
import io.swagger.v3.parser.core.models.ParseOptions;

import javax.validation.constraints.NotNull;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.time.Instant;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.*;

/**
 * Klasa służąca do porównywania definicji schematu Swagger/OpenAPI z klasą Java.
 * Porównuje strukturę, typy pól oraz status 'required', rekursywnie analizując zagnieżdżone obiekty.
 */
public class CompareApiChanges {

    private final List<String> differences = new ArrayList<>();
    private final List<String> compatibilities = new ArrayList<>();
    private final Set<String> comparedPaths = new HashSet<>();
    private OpenAPI openApi;

    private static final String SWAGGER_FILE_PATH = "src/main/resources/swagger.yaml";
    // Compare the base schema that both request/patch/response compose with
    private static final String TARGET_SCHEMA_NAME = "SaleProductOffer";
    private static final Class<?> TARGET_JAVA_CLASS = SaleProductOffer.class;

private static final Set<String> KNOWN_ISSUES = new HashSet<>(Arrays.asList(
        // In StandardizedDescription item 'type' is required; Java model treats it as optional.
        "[SaleProductOffer.description.sections[].items[].type] Field is REQUIRED in Swagger but optional in Java class 'DescriptionSectionItem'"
    ));

    public static void main(String[] args) {
        CompareApiChanges comparator = new CompareApiChanges();
        boolean allIssuesKnown = comparator.performComparisonAndCheckIfAllIssuesAreKnown();

        if (!allIssuesKnown) {
            System.err.println("\nAPI CONSISTENCY VALIDATION FAILED: New, unknown differences were found.");
            System.exit(1);
        } else {
            System.out.println("\nAPI CONSISTENCY VALIDATION PASSED: All found differences are known issues.");
            System.exit(0);
        }
    }

    public boolean performComparisonAndCheckIfAllIssuesAreKnown() {
        performComparison();
        if (differences.isEmpty()) {
            return true;
        }
        for (String difference : differences) {
            if (!KNOWN_ISSUES.contains(difference)) {
                return false;
            }
        }
        return true;
    }

    public boolean performComparison() {
        try {
            ParseOptions options = new ParseOptions();
            options.setResolve(true);
            openApi = new OpenAPIV3Parser().read(SWAGGER_FILE_PATH, null, options);

            if (openApi == null) {
                differences.add("Failed to parse OpenAPI specification.");
                return false;
            }

            Schema<?> targetSchema = openApi.getComponents().getSchemas().get(TARGET_SCHEMA_NAME);
            if (targetSchema == null) {
                differences.add("Schema '" + TARGET_SCHEMA_NAME + "' not found in OpenAPI specification.");
                return false;
            }

            System.out.println("Successfully loaded and parsed OpenAPI spec. Starting comparison...");
            compareSchemaToJavaClass(targetSchema, TARGET_JAVA_CLASS, TARGET_SCHEMA_NAME);
            verifyPathsUseTargetSchema();
            compareRelevantOperationRequestSchemas();

        } catch (Exception e) {
            differences.add("An unexpected error occurred during comparison: " + e.getMessage());
            e.printStackTrace();
        } finally {
            printReport();
        }
        return differences.isEmpty();
    }

    private void printReport() {
        System.out.println("\n==========================================================");
        System.out.println("COMPARISON REPORT: SWAGGER SCHEMA VS. JAVA CLASS");
        System.out.println("Schema: " + TARGET_SCHEMA_NAME + " vs Class: " + TARGET_JAVA_CLASS.getName());
        System.out.println("==========================================================");

        if (differences.isEmpty()) {
            System.out.println("SUCCESS: Schema '" + TARGET_SCHEMA_NAME + "' is structurally consistent with Java class '" + TARGET_JAVA_CLASS.getName() + "'.");
        } else {
            System.out.println("FAILURE: Found " + differences.size() + " critical differences:");
            differences.sort(String::compareTo);
            for (int i = 0; i < differences.size(); i++) {
                System.out.println((i + 1) + ". " + differences.get(i));
            }
        }

        if (!compatibilities.isEmpty()) {
            System.out.println("\n--- Notices & Compatibilities ---");
            compatibilities.sort(String::compareTo);
            for (String compatibility : compatibilities) {
                System.out.println("- " + compatibility);
            }
        }
    }

    private void compareSchemaToJavaClass(Schema<?> schema, Class<?> javaClass, String path) {
        String comparisonKey = path + "<->" + javaClass.getName();
        if (comparedPaths.contains(comparisonKey)) {
            return;
        }
        comparedPaths.add(comparisonKey);

        Schema<?> effectiveSchema = mergeAllOf(schema);

        // If the schema is for a simple type (not an object), compare it directly and stop.
        if (effectiveSchema.getType() != null && !"object".equals(effectiveSchema.getType())) {
            if (!isJavaTypeCompatible(javaClass, effectiveSchema.getType(), effectiveSchema.getFormat())) {
                differences.add(String.format("[%s] Type mismatch: Swagger type '%s' (format: '%s') is not compatible with Java type '%s'", path, effectiveSchema.getType(), effectiveSchema.getFormat(), javaClass.getSimpleName()));
            }
            return;
        }


        Map<String, Schema> schemaProperties = effectiveSchema.getProperties() != null ? effectiveSchema.getProperties() : Collections.emptyMap();
        Map<String, Field> javaFields = getAllFields(javaClass);

        for (Map.Entry<String, Schema> entry : schemaProperties.entrySet()) {
            String swaggerFieldName = entry.getKey();
            Schema swaggerProperty = entry.getValue();
            String currentPath = path + "." + swaggerFieldName;

            Field javaField = findJavaField(javaFields, swaggerFieldName);

            if (javaField == null) {
                differences.add(String.format("[%s] Field exists in Swagger but is MISSING in Java class '%s'", currentPath, javaClass.getSimpleName()));
                continue;
            }

            compareTypes(swaggerProperty, javaField, currentPath);

            boolean isSwaggerRequired = effectiveSchema.getRequired() != null && effectiveSchema.getRequired().contains(swaggerFieldName);
            boolean isJavaRequired = javaField.getType().isPrimitive()
                    || javaField.isAnnotationPresent(NotNull.class)
                    || javaField.isAnnotationPresent(javax.annotation.Nonnull.class);
            if (isSwaggerRequired && !isJavaRequired) {
                // If the field is the discriminator, many models rely on @JsonTypeInfo instead of @NotNull.
                if (effectiveSchema.getDiscriminator() != null &&
                        Objects.equals(effectiveSchema.getDiscriminator().getPropertyName(), swaggerFieldName)) {
                    compatibilities.add(String.format("[%s] Field is REQUIRED in Swagger as discriminator; Java may enforce via @JsonTypeInfo rather than @NotNull", currentPath));
                } else {
                    differences.add(String.format("[%s] Field is REQUIRED in Swagger but optional in Java class '%s'", currentPath, javaClass.getSimpleName()));
                }
            } else if (!isSwaggerRequired && isJavaRequired) {
                compatibilities.add(String.format("[%s] Field is optional in Swagger but REQUIRED in Java class '%s' (primitive or @NotNull)", currentPath, javaClass.getSimpleName()));
            }
        }

        // Extra fields in Java: if not in base schema, check if present in request/patch/response schemas used by the relevant paths.
        for (Field field : javaFields.values()) {
            String javaFieldName = getFieldNameFromAnnotation(field);
            if (!schemaProperties.containsKey(javaFieldName)) {
                if (existsInRelevantOperationSchemas(javaFieldName)) {
                    compatibilities.add(String.format(
                            "[%s] Field '%s' not in base '%s' but present in request/response schema used by paths",
                            path, javaFieldName, TARGET_SCHEMA_NAME));
                } else {
                    differences.add(String.format("[%s] Field '%s' exists in Java class but is MISSING in Swagger schema", path, javaFieldName));
                }
            }
        }
    }

    private Schema<?> mergeAllOf(Schema<?> originalSchema) {
        Schema<?> resolvedSchema = resolveSchema(originalSchema);
        if (resolvedSchema.getAllOf() == null || resolvedSchema.getAllOf().isEmpty()) {
            return resolvedSchema;
        }

        Schema mergedSchema = new Schema();
        Map<String, Schema> properties = new LinkedHashMap<>();
        List<String> required = new ArrayList<>();

        for (Schema<?> subSchemaRef : resolvedSchema.getAllOf()) {
            Schema<?> subSchema = mergeAllOf(subSchemaRef); // Recursive merge
            if (subSchema.getProperties() != null) {
                // Deep-merge properties to avoid losing types when a later allOf fragment only carries descriptions
                for (Map.Entry<String, Schema> e : subSchema.getProperties().entrySet()) {
                    String key = e.getKey();
                    Schema<?> incoming = e.getValue();
                    Schema<?> existing = properties.get(key);
                    if (existing == null) {
                        properties.put(key, incoming);
                    } else {
                        properties.put(key, mergePropertySchemas(existing, incoming));
                    }
                }
            }
            if (subSchema.getRequired() != null) {
                required.addAll(subSchema.getRequired());
            }
        }
        if (resolvedSchema.getProperties() != null) {
            for (Map.Entry<String, Schema> e : resolvedSchema.getProperties().entrySet()) {
                String key = e.getKey();
                Schema<?> incoming = e.getValue();
                Schema<?> existing = properties.get(key);
                if (existing == null) {
                    properties.put(key, incoming);
                } else {
                    properties.put(key, mergePropertySchemas(existing, incoming));
                }
            }
        }
        if (resolvedSchema.getRequired() != null) {
            required.addAll(resolvedSchema.getRequired());
        }

        mergedSchema.setProperties(properties);
        mergedSchema.setRequired(new ArrayList<>(new LinkedHashSet<>(required))); // Remove duplicates
        mergedSchema.setType("object"); // Merged schema is always an object
        return mergedSchema;
    }

    private void verifyPathsUseTargetSchema() {
        if (openApi.getPaths() == null) return;
        checkPathForSchema("/sale/product-offers", "post");
        checkPathForSchema("/sale/product-offers/{offerId}", "patch");
    }

    private void compareRelevantOperationRequestSchemas() {
        // Ensure we also compare full request schemas so added request-only fields are caught
        compareRequestSchemaFor("/sale/product-offers", "post");
        compareRequestSchemaFor("/sale/product-offers/{offerId}", "patch");
    }

    private void compareRequestSchemaFor(String pathKey, String method) {
        if (openApi.getPaths() == null || openApi.getPaths().get(pathKey) == null) return;
        io.swagger.v3.oas.models.PathItem pi = openApi.getPaths().get(pathKey);
        io.swagger.v3.oas.models.Operation op = null;
        switch (method.toLowerCase(Locale.ROOT)) {
            case "post": op = pi.getPost(); break;
            case "patch": op = pi.getPatch(); break;
            default: return;
        }
        if (op == null || op.getRequestBody() == null || op.getRequestBody().getContent() == null) return;
        for (Map.Entry<String, io.swagger.v3.oas.models.media.MediaType> e : op.getRequestBody().getContent().entrySet()) {
            io.swagger.v3.oas.models.media.MediaType mt = e.getValue();
            Schema<?> s = mt.getSchema();
            if (s == null) continue;
            String label = componentNameOr(pathKey + " " + method.toUpperCase(Locale.ROOT) + " request");
            if (s.get$ref() != null) {
                label = refName(s.get$ref());
            }
            compareSchemaToJavaClass(s, TARGET_JAVA_CLASS, label);
        }
    }

    private void checkPathForSchema(String pathKey, String method) {
        if (openApi.getPaths().get(pathKey) == null) {
            differences.add("Path '" + pathKey + "' not found in OpenAPI specification.");
            return;
        }
        io.swagger.v3.oas.models.PathItem pathItem = openApi.getPaths().get(pathKey);
        io.swagger.v3.oas.models.Operation op = null;
        switch (method.toLowerCase(Locale.ROOT)) {
            case "post": op = pathItem.getPost(); break;
            case "patch": op = pathItem.getPatch(); break;
            default: break;
        }
        if (op == null) {
            differences.add("Operation '" + method.toUpperCase(Locale.ROOT) + "' not found for path '" + pathKey + "'.");
            return;
        }
        boolean referenced = false;
        if (op.getRequestBody() != null && op.getRequestBody().getContent() != null) {
            for (io.swagger.v3.oas.models.media.MediaType media : op.getRequestBody().getContent().values()) {
                if (media.getSchema() != null && schemaIncludesComponent(media.getSchema(), TARGET_SCHEMA_NAME)) {
                    referenced = true;
                    compatibilities.add("Path '" + pathKey + "' request body composes schema '" + TARGET_SCHEMA_NAME + "'.");
                    break;
                }
            }
        }
        if (op.getResponses() != null) {
            for (io.swagger.v3.oas.models.responses.ApiResponse resp : op.getResponses().values()) {
                if (resp.getContent() == null) continue;
                for (io.swagger.v3.oas.models.media.MediaType media : resp.getContent().values()) {
                    if (media.getSchema() != null && schemaIncludesComponent(media.getSchema(), TARGET_SCHEMA_NAME)) {
                        referenced = true;
                        compatibilities.add("Path '" + pathKey + "' response composes schema '" + TARGET_SCHEMA_NAME + "'.");
                        break;
                    }
                }
            }
        }
        if (!referenced) {
            differences.add("Schema '" + TARGET_SCHEMA_NAME + "' not referenced (directly or via allOf) in path '" + pathKey + "'.");
        }
    }

    private boolean schemaIncludesComponent(Schema<?> schema, String componentName) {
        if (schema == null) return false;
        // Resolve $ref names
        if (schema.get$ref() != null) {
            String ref = schema.get$ref();
            String name = ref.substring(ref.lastIndexOf('/') + 1);
            if (componentName.equals(name)) return true;
            Schema<?> resolved = openApi.getComponents().getSchemas().get(name);
            return schemaIncludesComponent(resolved, componentName);
        }
        // Check allOf chain
        if (schema.getAllOf() != null) {
            for (Schema<?> s : schema.getAllOf()) {
                if (schemaIncludesComponent(s, componentName)) return true;
            }
        }
        // For arrays or maps, inspect items/additionalProperties
        if (schema instanceof ArraySchema) {
            Schema<?> items = ((ArraySchema) schema).getItems();
            return schemaIncludesComponent(items, componentName);
        }
        if (schema.getAdditionalProperties() instanceof Schema) {
            return schemaIncludesComponent((Schema<?>) schema.getAdditionalProperties(), componentName);
        }
        return false;
    }

    private String componentNameOr(String fallback) {
        return fallback;
    }

    private String refName(String ref) {
        return ref.substring(ref.lastIndexOf('/') + 1);
    }

    private boolean existsInRelevantOperationSchemas(String propertyName) {
        List<Schema<?>> schemas = collectRelevantOperationSchemas();
        for (Schema<?> s : schemas) {
            if (schemaHasTopLevelProperty(s, propertyName)) return true;
        }
        return false;
    }

    private List<Schema<?>> collectRelevantOperationSchemas() {
        List<Schema<?>> list = new ArrayList<>();
        if (openApi.getPaths() == null) return list;
        addSchemasFromOperation(list, "/sale/product-offers", "post");
        addSchemasFromOperation(list, "/sale/product-offers/{offerId}", "patch");
        return list;
    }

    private void addSchemasFromOperation(List<Schema<?>> out, String pathKey, String method) {
        if (openApi.getPaths().get(pathKey) == null) return;
        io.swagger.v3.oas.models.Operation op;
        io.swagger.v3.oas.models.PathItem pi = openApi.getPaths().get(pathKey);
        switch (method.toLowerCase(Locale.ROOT)) {
            case "post": op = pi.getPost(); break;
            case "patch": op = pi.getPatch(); break;
            default: return;
        }
        if (op == null) return;
        if (op.getRequestBody() != null && op.getRequestBody().getContent() != null) {
            for (io.swagger.v3.oas.models.media.MediaType mt : op.getRequestBody().getContent().values()) {
                if (mt.getSchema() != null) out.add(mt.getSchema());
            }
        }
        if (op.getResponses() != null) {
            for (io.swagger.v3.oas.models.responses.ApiResponse resp : op.getResponses().values()) {
                if (resp.getContent() == null) continue;
                for (io.swagger.v3.oas.models.media.MediaType mt : resp.getContent().values()) {
                    if (mt.getSchema() != null) out.add(mt.getSchema());
                }
            }
        }
    }

    private boolean schemaHasTopLevelProperty(Schema<?> schema, String propertyName) {
        Schema<?> merged = mergeAllOf(schema);
        Map<String, Schema> props = merged.getProperties();
        return props != null && props.containsKey(propertyName);
    }

    private Schema<?> resolveSchema(Schema<?> schema) {
        if (schema.get$ref() != null) {
            String ref = schema.get$ref();
            String schemaName = ref.substring(ref.lastIndexOf('/') + 1);
            Schema resolved = openApi.getComponents().getSchemas().get(schemaName);
            if (resolved == null) {
                throw new IllegalStateException("Could not resolve schema reference: " + ref);
            }
            return resolved;
        }
        return schema;
    }

    private Schema<?> mergePropertySchemas(Schema<?> base, Schema<?> override) {
        // If override provides no structural info, keep base
        boolean overrideHasStructure = (override.getType() != null)
                || (override.getProperties() != null && !override.getProperties().isEmpty())
                || (override instanceof ArraySchema)
                || (override.get$ref() != null)
                || (override.getAdditionalProperties() instanceof Schema);
        if (!overrideHasStructure) {
            return base;
        }

        // Start with a shallow copy of base, then prefer non-null values from override
        Schema<?> merged = new Schema<>();
        merged.setType(override.getType() != null ? override.getType() : base.getType());
        merged.setFormat(override.getFormat() != null ? override.getFormat() : base.getFormat());
        merged.setNullable(Boolean.TRUE.equals(override.getNullable()) ? true : Boolean.TRUE.equals(base.getNullable()));
        merged.set$ref(override.get$ref() != null ? override.get$ref() : base.get$ref());

        // Merge object properties
        Map<String, Schema> props = new LinkedHashMap<>();
        if (base.getProperties() != null) props.putAll(base.getProperties());
        if (override.getProperties() != null) {
            for (Map.Entry<String, Schema> e : override.getProperties().entrySet()) {
                String key = e.getKey();
                Schema<?> inc = e.getValue();
                Schema<?> exist = props.get(key);
                if (exist == null) props.put(key, inc);
                else props.put(key, mergePropertySchemas(exist, inc));
            }
        }
        if (!props.isEmpty()) merged.setProperties(props);

        // Merge array item types
        if (base instanceof ArraySchema || override instanceof ArraySchema) {
            ArraySchema arr = new ArraySchema();
            Schema<?> baseItems = base instanceof ArraySchema ? ((ArraySchema) base).getItems() : null;
            Schema<?> overItems = override instanceof ArraySchema ? ((ArraySchema) override).getItems() : null;
            if (baseItems != null && overItems != null) arr.setItems(mergePropertySchemas(baseItems, overItems));
            else arr.setItems(overItems != null ? overItems : baseItems);
            return arr;
        }

        // Merge map additionalProperties
        if (override.getAdditionalProperties() instanceof Schema || base.getAdditionalProperties() instanceof Schema) {
            Schema<?> baseAp = base.getAdditionalProperties() instanceof Schema ? (Schema<?>) base.getAdditionalProperties() : null;
            Schema<?> overAp = override.getAdditionalProperties() instanceof Schema ? (Schema<?>) override.getAdditionalProperties() : null;
            merged.setAdditionalProperties(overAp != null ? mergePropertySchemas(baseAp != null ? baseAp : new Schema<>(), overAp) : baseAp);
        }

        return merged;
    }

    private void compareTypes(Schema<?> swaggerProperty, Field javaField, String path) {
        Schema<?> effectiveSwaggerProperty = mergeAllOf(swaggerProperty);
        String swaggerType = effectiveSwaggerProperty.getType();
        String swaggerFormat = effectiveSwaggerProperty.getFormat();
        Class<?> javaType = javaField.getType();

        if ("object".equals(swaggerType) || (swaggerType == null && effectiveSwaggerProperty.getProperties() != null && !effectiveSwaggerProperty.getProperties().isEmpty())) {
            if (effectiveSwaggerProperty.getAdditionalProperties() instanceof Schema) {
                if (!Map.class.isAssignableFrom(javaType)) {
                    differences.add(String.format("[%s] Type mismatch: Swagger expects a Map, Java has '%s'", path, javaType.getSimpleName()));
                    return;
                }
                Type valueType = getMapValueType(javaField);
                if (valueType instanceof Class) {
                    compareSchemaToJavaClass((Schema<?>) effectiveSwaggerProperty.getAdditionalProperties(), (Class<?>) valueType, path + "[value]");
                } else {
                    compatibilities.add(String.format("[%s] Cannot determine generic value type for Map. Skipping deep check.", path));
                }
            } else {
                compareSchemaToJavaClass(effectiveSwaggerProperty, javaType, path);
            }
        } else if ("array".equals(swaggerType)) {
            if (!Collection.class.isAssignableFrom(javaType) && !javaType.isArray()) {
                differences.add(String.format("[%s] Type mismatch: Swagger expects an array, Java has '%s'", path, javaType.getSimpleName()));
                return;
            }
            Schema<?> itemsSchema = ((ArraySchema) effectiveSwaggerProperty).getItems();
            Class<?> itemClass = getCollectionItemType(javaField);
            if (itemClass != null) {
                compareSchemaToJavaClass(itemsSchema, itemClass, path + "[]");
            } else {
                compatibilities.add(String.format("[%s] Could not determine generic type for Java Collection. Skipping item type check.", path));
            }
        } else {
            if (!isJavaTypeCompatible(javaType, swaggerType, swaggerFormat)) {
                differences.add(String.format("[%s] Type mismatch: Swagger type '%s' (format: '%s') is not compatible with Java type '%s'", path, swaggerType, swaggerFormat, javaType.getSimpleName()));
            }
        }
    }

    private boolean isJavaTypeCompatible(Class<?> javaType, String swaggerType, String swaggerFormat) {
        if (swaggerType == null) return false;
        switch (swaggerType) {
            case "string":
                if ("uuid".equals(swaggerFormat))
                    return javaType.equals(UUID.class) || javaType.equals(String.class); // Be lenient
                if ("date".equals(swaggerFormat)) return javaType.equals(LocalDate.class);
                if ("date-time".equals(swaggerFormat))
                    return javaType.equals(OffsetDateTime.class) || javaType.equals(java.time.LocalDateTime.class) || javaType.equals(Instant.class);
                if (javaType.isEnum()) {
                    compatibilities.add(String.format("Field of type Enum '%s' in Java is treated as compatible with 'string' in Swagger.", javaType.getSimpleName()));
                    return true;
                }
                return javaType.equals(String.class);
            case "integer":
                if ("int64".equals(swaggerFormat)) return javaType.equals(Long.class) || javaType.equals(long.class);
                return javaType.equals(Integer.class) || javaType.equals(int.class);
            case "number":
                if ("float".equals(swaggerFormat)) return javaType.equals(Float.class) || javaType.equals(float.class);
                if ("double".equals(swaggerFormat)) return javaType.equals(Double.class) || javaType.equals(double.class);
                return Number.class.isAssignableFrom(javaType) || javaType.equals(float.class) || javaType.equals(double.class);
            case "boolean":
                return javaType.equals(Boolean.class) || javaType.equals(boolean.class);
            default:
                return false;
        }
    }

    private Map<String, Field> getAllFields(Class<?> clazz) {
        Map<String, Field> fields = new HashMap<>();
        Class<?> currentClass = clazz;
        while (currentClass != null && !currentClass.equals(Object.class)) {
            for (Field field : currentClass.getDeclaredFields()) {
                if (field.isSynthetic() || java.lang.reflect.Modifier.isStatic(field.getModifiers())) continue;
                field.setAccessible(true);
                String fieldName = getFieldNameFromAnnotation(field);
                fields.putIfAbsent(fieldName, field);
            }
            currentClass = currentClass.getSuperclass();
        }
        return fields;
    }

    private String getFieldNameFromAnnotation(Field field) {
        JsonProperty jsonProperty = field.getAnnotation(JsonProperty.class);
        if (jsonProperty != null && !jsonProperty.value().isEmpty()) {
            return jsonProperty.value();
        }
        return field.getName();
    }

    private Field findJavaField(Map<String, Field> javaFields, String swaggerFieldName) {
        return javaFields.get(swaggerFieldName);
    }

    private Class<?> getCollectionItemType(Field field) {
        if (field.getType().isArray()) return field.getType().getComponentType();
        if (Collection.class.isAssignableFrom(field.getType())) {
            return getGenericType(field, 0);
        }
        return null;
    }

    private Type getMapValueType(Field field) {
        if (Map.class.isAssignableFrom(field.getType())) {
            return getGenericType(field, 1);
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    private <T> T getGenericType(Field field, int index) {
        Type genericType = field.getGenericType();
        if (genericType instanceof ParameterizedType) {
            ParameterizedType pType = (ParameterizedType) genericType;
            if (pType.getActualTypeArguments().length > index) {
                return (T) pType.getActualTypeArguments()[index];
            }
        }
        return null;
    }
}
