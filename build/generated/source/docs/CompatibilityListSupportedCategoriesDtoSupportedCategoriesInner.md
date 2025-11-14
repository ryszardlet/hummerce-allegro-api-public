

# CompatibilityListSupportedCategoriesDtoSupportedCategoriesInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**categoryId** | **String** | Identifier of the category, where you can use the compatibility list in an offer listed in the category or in all subcategories, which belongs to returned category. |  [optional] |
|**name** | **String** | Name of supported category. |  [optional] |
|**itemsType** | **String** | Type of the compatible item. |  [optional] |
|**inputType** | [**InputTypeEnum**](#InputTypeEnum) | Type of the representation of compatible item. &lt;ul&gt; &lt;li&gt;&#x60;TEXT&#x60; - item on compatibility list has to be provided as plain text.&lt;/li&gt; &lt;li&gt;&#x60;ID&#x60; - item on compatibility list has to be provided as identifier of compatible product. To obtain it please use &lt;a href&#x3D;\&quot;/documentation/#tag/Compatibility-List/paths/~1sale~1compatible-products/get\&quot;&gt;compatible-products&lt;/a&gt; resource together with &#x60;itemsType&#x60; supported in particular category. &lt;/li&gt; &lt;/ul&gt;  |  [optional] |
|**validationRules** | [**CompatibilityListSupportedCategoriesDtoSupportedCategoriesInnerValidationRules**](CompatibilityListSupportedCategoriesDtoSupportedCategoriesInnerValidationRules.md) |  |  [optional] |



## Enum: InputTypeEnum

| Name | Value |
|---- | -----|
| TEXT | &quot;TEXT&quot; |
| ID | &quot;ID&quot; |



