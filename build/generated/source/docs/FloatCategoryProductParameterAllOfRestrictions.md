

# FloatCategoryProductParameterAllOfRestrictions

The restrictions on values of this parameter.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**min** | **BigDecimal** | The minimum value of this parameter. Lower than or equal to &#x60;max&#x60;. |  [optional] |
|**max** | **BigDecimal** | The maximum value of this parameter. Greater than or equal to &#x60;min&#x60;. |  [optional] |
|**range** | **Boolean** | Indicates whether this is a range parameter. If this is &#x60;true&#x60;, then you have to provide two values for this parameter - &#x60;from&#x60; and &#x60;to&#x60;. Both these values have to be between the &#x60;min&#x60; and &#x60;max&#x60;. |  [optional] |
|**precision** | **Integer** | Number of digits you can provide after a comma that can be transferred in the parameter value. |  [optional] |



