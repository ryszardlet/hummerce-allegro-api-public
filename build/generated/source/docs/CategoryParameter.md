

# CategoryParameter


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | The ID of the parameter. |  [optional] |
|**name** | **String** | The name of the parameter in Polish. |  [optional] |
|**type** | **String** | The type of the parameter. Other fields in this structure may appear based on the type of the parameter. |  |
|**required** | **Boolean** | Indicates whether the value of this parameter must be set in an offer. Offers without required parameters set cannot be published. See also &#x60;requiredIf&#x60;. |  [optional] |
|**requiredForProduct** | **Boolean** | Indicates whether the value of this parameter must be set in a product. Product without required parameters set cannot be created. |  [optional] |
|**requiredIf** | [**CategoryParameterRequirementConditions**](CategoryParameterRequirementConditions.md) |  |  [optional] |
|**displayedIf** | [**CategoryParameterDisplayConditions**](CategoryParameterDisplayConditions.md) |  |  [optional] |
|**unit** | **String** | The unit in which values of the parameter are used. May be &#x60;null&#x60;. |  [optional] |
|**options** | [**CategoryParameterOptions**](CategoryParameterOptions.md) |  |  [optional] |



