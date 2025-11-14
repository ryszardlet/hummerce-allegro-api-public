

# ListingResponseFilters


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Identifier of the filter. Should be used as query parameter key, optionally followed by idSuffix from parameter value (only for NUMERIC filters). |  [optional] |
|**type** | [**TypeEnum**](#TypeEnum) | The type of the filter:   - *MULTI* - multiple choice filter,  - *SINGLE* - single select (dropdown) filter,  - *NUMERIC* - range of numeric values (search offers with value matching this range),  - *NUMERIC_SINGLE* - single numeric value (search offers with given value matching the range defined in offer),  - *TEXT* - filter allowing user to input any text. |  [optional] |
|**name** | **String** | Name of the filter. |  [optional] |
|**values** | [**List&lt;ListingResponseFiltersValues&gt;**](ListingResponseFiltersValues.md) | Available filter values. |  [optional] |
|**minValue** | **BigDecimal** | Minimum valid value for filters of type NUMERIC. |  [optional] |
|**maxValue** | **BigDecimal** | Maximum valid value for filters of type NUMERIC. |  [optional] |
|**unit** | **String** | Unit of the NUMERIC/NUMERIC_SINGLE filter. |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| MULTI | &quot;MULTI&quot; |
| SINGLE | &quot;SINGLE&quot; |
| NUMERIC | &quot;NUMERIC&quot; |
| NUMERIC_SINGLE | &quot;NUMERIC_SINGLE&quot; |
| TEXT | &quot;TEXT&quot; |



