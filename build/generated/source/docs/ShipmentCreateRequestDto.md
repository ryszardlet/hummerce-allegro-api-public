

# ShipmentCreateRequestDto


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**deliveryMethodId** | **String** | Id of delivery method, chosen by buyer in order. |  |
|**credentialsId** | **String** | ID of merchant agreement, registered in WZA. Value should be read from /shipment-management/delivery-services. For Allegro Standard methods, this field should be null. |  [optional] |
|**sender** | [**SenderAddressDto**](SenderAddressDto.md) |  |  |
|**receiver** | [**ReceiverAddressDto**](ReceiverAddressDto.md) |  |  |
|**pickup** | [**ShipmentPickupAddressDto**](ShipmentPickupAddressDto.md) |  |  [optional] |
|**referenceNumber** | **String** | Shipment identifier in own system. Example: &#x60;Ordering number&#x60;. |  [optional] |
|**packages** | [**List&lt;PackageRequestDto&gt;**](PackageRequestDto.md) |  |  |
|**insurance** | [**InsuranceDto**](InsuranceDto.md) |  |  [optional] |
|**cashOnDelivery** | [**CashOnDeliveryDto**](CashOnDeliveryDto.md) |  |  [optional] |
|**labelFormat** | [**LabelFormatEnum**](#LabelFormatEnum) | Label file format. |  [optional] |
|**additionalServices** | **List&lt;String&gt;** | List of additional services. |  [optional] |
|**additionalProperties** | **Map&lt;String, String&gt;** | Key-Value map defining non-standard, carrier specific features. List of the supported properties is located as sub-resource in /shipment-management/delivery-services. |  [optional] |



## Enum: LabelFormatEnum

| Name | Value |
|---- | -----|
| PDF | &quot;PDF&quot; |
| ZPL | &quot;ZPL&quot; |



