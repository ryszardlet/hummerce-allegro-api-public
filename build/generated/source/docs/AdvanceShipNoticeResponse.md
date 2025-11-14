

# AdvanceShipNoticeResponse


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** | An UUID identifier of ASN. |  |
|**displayNumber** | **String** | A human friendly identifier of ASN. |  |
|**status** | **AdvanceShipNoticeStatus** |  |  |
|**createdAt** | **OffsetDateTime** | The date and time of Advance Ship Notice creation. Provided in [ISO 8601 format](link: https://en.wikipedia.org/wiki/ISO_8601). |  |
|**updatedAt** | **OffsetDateTime** | The date and time of last Advance Ship Notice update. Provided in [ISO 8601 format](link: https://en.wikipedia.org/wiki/ISO_8601). |  |
|**items** | [**List&lt;ProductItem&gt;**](ProductItem.md) | A list of product items. |  |
|**handlingUnit** | [**HandlingUnit**](HandlingUnit.md) |  |  [optional] |
|**labels** | [**Labels**](Labels.md) |  |  [optional] |
|**shipping** | [**ShippingExtended**](ShippingExtended.md) |  |  [optional] |
|**submittedAt** | **OffsetDateTime** | The date and time of Advance Ship Notice submission. Provided in [ISO 8601 format](link: https://en.wikipedia.org/wiki/ISO_8601). |  [optional] |
|**volumeInCc** | **BigDecimal** | Total volume (in cubic centimeters) of all items, declared by the merchant or calculated based on product dimensions stored in the product catalog. |  [optional] |



