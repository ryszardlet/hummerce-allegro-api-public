

# CheckoutFormAddWaybillCreated


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Identifier of a shipment. |  [optional] |
|**waybill** | **String** | Waybill number (parcel tracking number). Cannot be empty and must be no longer than 64 characters. |  [optional] |
|**carrierId** | **String** | Supported carriers are available via &lt;a href&#x3D;\&quot;#operation/getOrdersCarriersUsingGET\&quot; target&#x3D;\&quot;_blank\&quot;&gt;shipping carriers resource&lt;/a&gt;. |  [optional] |
|**carrierName** | **String** | Carrier name to be provided only if carrierId is OTHER, otherwise it’s ignored. Must be no longer than 30 characters. |  [optional] |
|**lineItems** | [**List&lt;CheckoutFormAddWaybillCreatedLineItemsInner&gt;**](CheckoutFormAddWaybillCreatedLineItemsInner.md) | List of order line items. They must be from the order specified in the path parameter. List cannot be empty. |  [optional] |
|**createdAt** | **String** | Date and time of the parcel tracking number registration in UTC (ISO8601 format). |  [optional] |



