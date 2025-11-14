

# SaleProductOfferRequestV1AllOfDelivery


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**handlingTime** | **String** | Handling time, ISO 8601 duration format. This field must be set to one of the following: PT0S for immediately, PT24H, P2D, P3D, P4D, P5D, P7D, P10D, P14D, P21D, P30D, P60D. |  [optional] |
|**shippingRates** | **Object** | You should enter the shipping rates identifier or name. |  [optional] |
|**additionalInfo** | **String** | Additional information about delivery. Parameter is deprecated and will be removed in the future. Additional information is only visible on marketplace &#x60;allegro-pl&#x60;. |  [optional] |
|**shipmentDate** | **OffsetDateTime** | Shipment date: Format (ISO 8601) - yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSSZ. |  [optional] |



