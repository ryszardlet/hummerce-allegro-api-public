

# DictionaryCategoryParameterAllOfDictionary


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | The ID of the dictionary value. Use it to set the value in an offer or in a product. |  [optional] |
|**value** | **String** | The label of the dictionary value in Polish. |  [optional] |
|**dependsOnValueIds** | **List&lt;String&gt;** | The IDs of dictionary values from another parameter that this parameter value can be combined with. The other parameter has the id from &#x60;options.dependsOnParameterId&#x60;. Empty if this parameter value can be combined with any value from other parameters. Otherwise, this value might be set in the offer only when one of the given values of &#x60;dependsOnValueIds&#x60; is set as well. |  [optional] |



