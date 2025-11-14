

# GetShippingRatesSetUsingGET200Response


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Shipping rates set ID (UUID) When creating a shipping rates set (Post) the field is ignored. It is required when updating (Put) a shipping rates. |  [optional] |
|**name** | **String** | User defined name of the shipping rates set. It may only contain: letters, numbers, hyphens, dots, commas and spaces. |  [optional] |
|**rates** | [**List&lt;ShippingRate&gt;**](ShippingRate.md) |  |  |
|**lastModified** | **String** | Date and time of the last modification of the set in UTC ISO 8601 format. When creating (Post) or updating (Put) a shipping rates set the field is ignored. |  [optional] |
|**features** | [**GetListOfShippingRatestUsingGET200ResponseShippingRatesInnerFeatures**](GetListOfShippingRatestUsingGET200ResponseShippingRatesInnerFeatures.md) |  |  [optional] |



