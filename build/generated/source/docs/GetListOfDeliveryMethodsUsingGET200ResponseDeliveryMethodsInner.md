

# GetListOfDeliveryMethodsUsingGET200ResponseDeliveryMethodsInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Delivery method id. |  [optional] |
|**name** | **String** | Delivery method name. Please note that only method ids are unique, not method names. For duplicate names, check the marketplaces, paymentPolicy and allegroEndorsed properties as well. |  [optional] |
|**marketplaces** | **List&lt;String&gt;** | List of marketplace ids where this delivery method is available for buyers. |  [optional] |
|**paymentPolicy** | [**PaymentPolicyEnum**](#PaymentPolicyEnum) | Whether the payment is to be collected in advance or on delivery. |  [optional] |
|**allegroEndorsed** | **Boolean** | Indicates Allegro signed delivery method, which allows to easily distinguish similar delivery methods with various restrictions, e.g. Allegro Paczkomaty 24/7 InPost from Paczkomaty 24/7. |  [optional] |
|**dispatchCountry** | **String** | Country code from which the shipment is dispatched, if null the country is undefined and the shipment can be dispatched from any country. |  [optional] |
|**destinationCountry** | **String** | Country code to which the shipment is being sent. |  [optional] |
|**shippingRatesConstraints** | [**GetListOfDeliveryMethodsUsingGET200ResponseDeliveryMethodsInnerShippingRatesConstraints**](GetListOfDeliveryMethodsUsingGET200ResponseDeliveryMethodsInnerShippingRatesConstraints.md) |  |  [optional] |



## Enum: PaymentPolicyEnum

| Name | Value |
|---- | -----|
| IN_ADVANCE | &quot;IN_ADVANCE&quot; |
| CASH_ON_DELIVERY | &quot;CASH_ON_DELIVERY&quot; |



