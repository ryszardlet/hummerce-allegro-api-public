

# PickupDto


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** |  |  [optional] |
|**carrierPickupId** | **String** | Pickup identification number used in the carrier systems. |  [optional] |
|**carrier** | **String** | ID of carrier that handles the service of the shipment. |  [optional] |
|**pickupCarrier** | **String** | ID of carrier that transports the package from the pickup. |  [optional] |
|**address** | [**SenderAddressDto**](SenderAddressDto.md) |  |  [optional] |
|**shipmentIds** | **List&lt;String&gt;** | List of shipment IDs regarding this pickup. |  [optional] |
|**waybills** | **List&lt;String&gt;** | List of waybills regarding this pickup. |  [optional] |



