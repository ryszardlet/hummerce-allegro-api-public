

# Pos


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | UUID. When creating a point of service (Post) the field is ignored. It is required when updating (Put) a point of service. |  [optional] |
|**externalId** | **String** | ID from external client system. |  [optional] |
|**name** | **String** |  |  |
|**seller** | [**Seller**](Seller.md) |  |  [optional] |
|**type** | **String** | Indicates point type. The only valid value so far is PICKUP_POINT. |  |
|**address** | [**Address**](Address.md) |  |  |
|**phoneNumber** | **String** |  |  [optional] |
|**email** | **String** |  |  [optional] |
|**locations** | [**List&lt;PosLocation&gt;**](PosLocation.md) | IDs for a location. When creating (Post) or updating (Put) a point of service the field is ignored. |  [optional] |
|**openHours** | [**List&lt;OpenHour&gt;**](OpenHour.md) | Possible empty list of opening hours. |  |
|**serviceTime** | **String** | Delivery time / Time period for receipt. Date format ISO 8601 e.g. &#39;PT24H&#39; |  [optional] |
|**payments** | [**List&lt;Payment&gt;**](Payment.md) | An empty list of payment types is available. |  [optional] |
|**confirmationType** | **String** | Confirmation method: AWAIT_CONTACT - We will inform you about the time of receipt, CALL_US - Please make an appointment, CONTACT_NOT_REQUIRED - Contact is not required. |  |
|**status** | **String** | Point of service status: ACTIVE - active, TEMPORARILY_CLOSED - temporarily closed, CLOSED_DOWN - closed down, DELETED - deleted. |  |
|**createdAt** | **String** | Creation date. Date format (ISO 8601) - yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSSZ When creating (Post) or updating (Put) a point of service the field is ignored. |  [optional] |
|**updatedAt** | **String** | Modification date. Date format (ISO 8601) - yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSSZ When creating (Post) or updating (Put) a point of service the field is ignored. |  [optional] |



