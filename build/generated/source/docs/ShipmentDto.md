

# ShipmentDto


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** |  |  [optional] |
|**deliveryMethodId** | **String** | Id of delivery method, chosen by buyer in order. |  [optional] |
|**credentialsId** | **String** | ID of merchant agreement, registered in WZA. For Allegro methods, this field is null. |  [optional] |
|**sender** | [**SenderAddressDto**](SenderAddressDto.md) |  |  [optional] |
|**receiver** | [**ReceiverAddressDto**](ReceiverAddressDto.md) |  |  [optional] |
|**pickup** | [**ShipmentPickupAddressDto**](ShipmentPickupAddressDto.md) |  |  [optional] |
|**referenceNumber** | **String** | Shipment identifier in own system. Example: &#x60;Ordering number&#x60;. |  [optional] |
|**packages** | [**List&lt;PackageDto&gt;**](PackageDto.md) |  |  [optional] |
|**insurance** | [**InsuranceDto**](InsuranceDto.md) |  |  [optional] |
|**cashOnDelivery** | [**CashOnDeliveryDto**](CashOnDeliveryDto.md) |  |  [optional] |
|**createdDate** | **String** | Shipment creation date |  [optional] |
|**canceledDate** | **String** | Shipment cancellation date. Only for canceled shipments, in all other cases is null. |  [optional] |
|**carrier** | **String** | ID of carrier which carries out a shipment |  [optional] |
|**labelFormat** | [**LabelFormatEnum**](#LabelFormatEnum) | Label file format. |  [optional] |
|**additionalServices** | **List&lt;String&gt;** | List of additional services. |  [optional] |
|**additionalProperties** | **Map&lt;String, String&gt;** | Key-Value map defining non-standard, carrier specific features. List of the supported properties is located as sub-resource in /shipment-management/delivery-services. |  [optional] |
|**transport** | **List&lt;String&gt;** | List with identifiers of the carriers that take part in the transport of this shipment. Often it is a single value list, when only one carrier is involved. There are shipments where multiple carriers are used to deliver the package, mainly in a case of international shipments, then there will be two or more values. |  [optional] |
|**pickupAvailable** | **Boolean** | Information about pickup order option availability for this shipment. True if it is possible to order a pickup for given shipment. |  [optional] |



## Enum: LabelFormatEnum

| Name | Value |
|---- | -----|
| PDF | &quot;PDF&quot; |
| ZPL | &quot;ZPL&quot; |
| EPL | &quot;EPL&quot; |



