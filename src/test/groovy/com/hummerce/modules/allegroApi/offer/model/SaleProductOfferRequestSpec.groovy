package com.hummerce.modules.allegroApi.offer.model

import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module
import spock.lang.Specification

import java.lang.reflect.Field
import java.lang.reflect.ParameterizedType
import java.lang.reflect.Type
import java.nio.file.Paths
import java.lang.reflect.Modifier


/**
 *
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 *
 */
class SaleProductOfferRequestSpec extends Specification {

	def "should have all required fields from JSON"() {
		given:
			def requiredFields = [
					"productSet", "b2b", "attachments", "fundraisingCampaign", "additionalServices",
					"stock", "delivery", "publication", "additionalMarketplaces", "compatibilityList",
					"language", "category", "parameters", "afterSalesServices", "sizeTable",
					"contact", "discounts", "name", "payments", "sellingMode",
					"location", "images", "description", "external",
					"taxSettings", "messageToSellerSettings"
			]

		when:
			def fields = SaleProductOffer.declaredFields.collect { it.name }

		then:
			requiredFields.every { fields.contains(it) }
	}

	def "should not have all fields from JSON file defined"() {
		given:
			def jsonFile = Paths.get("src/test/resources/saleProductOfferRequestWithAdditionalParameters.json").toFile()
			def objectMapper = new ObjectMapper()
			def jsonContent = objectMapper.readValue(jsonFile, Map)
		expect:
			!validateFieldsRecursively(SaleProductOffer, jsonContent)
	}

	/*
	def "should have all fields from JSON file recursively"() {
		given:
			def jsonFile = Paths.get("src/test/resources/saleProductOfferRequest.json").toFile()
			def objectMapper = new ObjectMapper()
			objectMapper.registerModule(new Jdk8Module());
			def jsonContent = objectMapper.readValue(jsonFile, SaleProductOffer)

		expect:
			validateFieldsRecursively(SaleProductOffer, jsonContent)
	}
	 */

	private boolean validateFieldsRecursively(Class clazz, Object jsonValue) {
		if (!(jsonValue instanceof Map)) {
			return true; // Jeśli to nie jest Map, uznajemy, że jest poprawne
		}

		Map<String, Object> jsonMap = (Map<String, Object>) jsonValue;

		// Obsługa polimorfizmu
		if (Modifier.isAbstract(clazz.getModifiers()) || clazz.isInterface()) {
			// Sprawdź, czy JSON zawiera pole 'type'
			if (jsonMap.containsKey("type")) {
				String typeValue = (String) jsonMap.get("type");

				// Mapowanie wartości 'type' na konkretne podklasy
				Class<?> subclass = null;
				if ("ID".equals(typeValue)) {
					subclass = ResponsibleProducerId.class;
				} else if ("NAME".equals(typeValue)) {
					subclass = ResponsibleProducerName.class;
				} else {
					System.out.println("Nieznany typ: " + typeValue);
					return false;
				}

				// Rekurencyjna walidacja z użyciem podklasy
				return validateFieldsRecursively(subclass, jsonValue);
			} else {
				System.out.println("Brak pola 'type' dla klasy polimorficznej: " + clazz.getSimpleName());
				return false;
			}
		}

		// Pobierz wszystkie pola, włączając dziedziczone
		Map<String, Field> classFields = new HashMap<>();
		Class currentClass = clazz;
		while (currentClass != null && currentClass != Object.class) {
			for (Field field : currentClass.getDeclaredFields()) {
				classFields.put(field.getName(), field);
			}
			currentClass = currentClass.getSuperclass();
		}

		for (Map.Entry<String, Object> entry : jsonMap.entrySet()) {
			String key = entry.getKey();
			Object value = entry.getValue();

			Field field = classFields.get(key);
			if (field == null) {
				System.out.println("Brak pola w klasie " + clazz.getSimpleName() + ": " + key);
				return false;
			}

			Class<?> fieldType = field.getType();

			if (value instanceof Map) {
				if (Map.class.isAssignableFrom(fieldType)) {
					// Jeśli pole jest Mapą, waliduj jego wpisy
					// Implementacja zależy od Twoich potrzeb
					return true; // Upraszczamy dla tego przykładu
				} else {
					if (!validateFieldsRecursively(fieldType, value)) {
						return false;
					}
				}
			} else if (value instanceof List) {
				if (List.class.isAssignableFrom(fieldType)) {
					Type genericType = field.getGenericType();
					if (genericType instanceof ParameterizedType) {
						Type listType = ((ParameterizedType) genericType).getActualTypeArguments()[0];
						if (listType instanceof Class && !((List<?>) value).isEmpty()) {
							if (!validateFieldsRecursively((Class<?>) listType, ((List<?>) value).get(0))) {
								return false;
							}
						}
					}
				}
			}
		}
		return true;
	}


	private boolean validateMapEntries(field, Map value) {
		def genericTypes = field.genericType as ParameterizedType
		def valueType = genericTypes.actualTypeArguments[1]
		value.every { mapKey, mapValue ->
			if (mapValue instanceof Map) {
				return validateFieldsRecursively(valueType, mapValue)
			}
			return true
		}
	}

	private boolean validateMapValue(field, value) {
		def genericTypes = field.genericType as ParameterizedType
		def valueType = genericTypes.actualTypeArguments[1]
		if (value instanceof Map) {
			return validateFieldsRecursively(valueType, value)
		}
		return true
	}
}
