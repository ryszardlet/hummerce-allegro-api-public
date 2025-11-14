

# FulfillmentWithdrawalAddress

Represents information about address passed for withdrawal purpose.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**company** | **String** | Delivery recipient name (required). |  |
|**street** | **String** | The name of the street, building number and so on, where the building is located (required). |  |
|**postalCode** | **String** | The code used for postal delivery purposes (required). |  |
|**city** | **String** | The name of the city or town (required). |  |
|**countryCode** | **String** | The country code where the address is located (required). |  |
|**phone** | [**PhoneNumberWithCountryCode**](PhoneNumberWithCountryCode.md) |  |  |
|**additionalInfo** | **String** | Additional info which can be passed on courier label but only for parcels with larger dimensions sent not by WzA (SwA). |  [optional] |



