

# CheckoutFormAddWaybillRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**carrierId** | **String** | Supported carriers are available via &lt;a href&#x3D;\&quot;#operation/getOrdersCarriersUsingGET\&quot; target&#x3D;\&quot;_blank\&quot;&gt;shipping carriers resource&lt;/a&gt;. |  |
|**waybill** | **String** | Waybill number (parcel tracking number). Cannot be empty and must be no longer than 64 characters. |  |
|**carrierName** | **String** | Carrier name to be provided only if carrierId is OTHER, otherwise it’s ignored. Must be no longer than 30 characters. |  [optional] |
|**lineItems** | [**List&lt;CheckoutFormAddWaybillRequestLineItemsInner&gt;**](CheckoutFormAddWaybillRequestLineItemsInner.md) | List of order line items. They must be from the order specified in the path parameter. When list is not provided or it is empty it means that every item from an order is included in shipment. |  [optional] |



