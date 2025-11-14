

# DeliveryServiceDto

Primary object for Ship with Allegro. It's strongly related to delivery-method selected by buyer in purchase process and represent how shipment will be delivered. Delivery services contains set of features like cash on delivery support, additional parcel protection, additional services used to shipment creation.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | [**DeliveryServiceIdDto**](DeliveryServiceIdDto.md) |  |  [optional] |
|**name** | **String** | Name of delivery service. &lt;br/&gt; For Allegro Standard method, name of service will be exactly same and occurs only once: eg. &#39;Allegro Courier DPD&#39;. &lt;br/&gt; For merchant&#39;s controlled method, name is concatenation of method name and credential name: eg. &#39;Courier DPD (My agreement)&#39;. |  [optional] |
|**carrierId** | **String** |  |  [optional] |
|**additionalServices** | [**List&lt;AdditionalServiceDto&gt;**](AdditionalServiceDto.md) |  |  [optional] |
|**additionalProperties** | [**List&lt;AdditionalPropertyDto&gt;**](AdditionalPropertyDto.md) |  |  [optional] |
|**owner** | [**OwnerEnum**](#OwnerEnum) | Define delivery method type. ALLEGRO - Allegro Standard. Client - Merchant carrier agreement |  [optional] |
|**marketplaces** | **List&lt;String&gt;** | List of marketplaces supported by service |  [optional] |
|**packageTypes** | [**List&lt;PackageTypesEnum&gt;**](#List&lt;PackageTypesEnum&gt;) | List of supported package types |  [optional] |
|**cashOnDelivery** | [**CashOnDeliveryLimitDto**](CashOnDeliveryLimitDto.md) |  |  [optional] |
|**insurance** | [**LimitWithCurrencyDto**](LimitWithCurrencyDto.md) |  |  [optional] |
|**features** | **Map&lt;String, String&gt;** | A map of service-specific features. List of key will be builded per services. |  [optional] |



## Enum: OwnerEnum

| Name | Value |
|---- | -----|
| ALLEGRO | &quot;ALLEGRO&quot; |
| CLIENT | &quot;CLIENT&quot; |



## Enum: List&lt;PackageTypesEnum&gt;

| Name | Value |
|---- | -----|
| DOX | &quot;DOX&quot; |
| PACKAGE | &quot;PACKAGE&quot; |
| PALLET | &quot;PALLET&quot; |
| OTHER | &quot;OTHER&quot; |



