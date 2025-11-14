

# CategoryParameterOptions

A list of the different options which can be used with this parameter.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**variantsAllowed** | **Boolean** | Parameters with this option enabled can be used for offer variants creation. |  [optional] |
|**variantsEqual** | **Boolean** | All offer variants must have the same values in parameters with this option enabled. |  [optional] |
|**ambiguousValueId** | **String** | Indicates what value in the dictionary is defined as an ambiguous one. Only parameters with dictionaries might have this option defined. |  [optional] |
|**dependsOnParameterId** | **String** | Indicates whether this parameter&#39;s allowed values depend on another parameter&#39;s values. This field is set only for dictionary parameters which have at least one dictionary value with dependent values (see also &#x60;dictionary[].dependsOnValueIds&#x60;). Otherwise this field is null.  |  [optional] |
|**describesProduct** | **Boolean** | Indicates if parameter is used to define products. |  [optional] |
|**customValuesEnabled** | **Boolean** | Indicates if a custom value can be added to a parameter with an ambiguous value. |  [optional] |



