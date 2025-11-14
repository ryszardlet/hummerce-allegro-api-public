

# BillingEntry


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** | ID of the returned billing entry. |  [optional] |
|**occurredAt** | **OffsetDateTime** | Date of billing entry. |  [optional] |
|**type** | [**BillingEntryType**](BillingEntryType.md) |  |  [optional] |
|**offer** | [**BillingEntryOffer**](BillingEntryOffer.md) |  |  [optional] |
|**value** | [**BillingEntryValue**](BillingEntryValue.md) |  |  [optional] |
|**tax** | [**BillingEntryTax**](BillingEntryTax.md) |  |  [optional] |
|**balance** | [**BillingEntryBalance**](BillingEntryBalance.md) |  |  [optional] |
|**order** | [**BillingEntryOrder**](BillingEntryOrder.md) |  |  [optional] |
|**additionalInfo** | [**List&lt;BillingEntryAdditionalInfoInner&gt;**](BillingEntryAdditionalInfoInner.md) | Additional information associated with the returned billing entry. |  [optional] |



