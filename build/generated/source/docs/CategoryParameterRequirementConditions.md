

# CategoryParameterRequirementConditions

Restricts the circumstances when this parameter is required. `null` if solely the `required` flag determines if this parameter is required. Present if this parameter is required only if all of the contained conditions of all condition types are fulfilled. At least one condition is contained if this field is present.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**parametersWithValue** | [**List&lt;CategoryParameterWithValue&gt;**](CategoryParameterWithValue.md) | Condition type which requires this parameter only if each of the given other parameters has filled in one of the respective given value ids in an offer or product. Empty if no condition of this type is present. |  |
|**parametersWithoutValue** | [**List&lt;CategoryParameterWithoutValue&gt;**](CategoryParameterWithoutValue.md) | Condition type which requires this parameter only if each of the given other parameters has filled neither a value nor a value id in an offer or product. Empty if no condition of this type is present. |  |



