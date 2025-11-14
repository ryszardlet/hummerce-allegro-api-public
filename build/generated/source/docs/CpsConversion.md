

# CpsConversion

Represents a CPS conversion.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Unique identifier of the conversion. |  [optional] |
|**status** | [**StatusEnum**](#StatusEnum) | Current status of the conversion. |  [optional] |
|**lastModifiedAt** | **OffsetDateTime** | Date and time when the conversion was last modified. |  [optional] |
|**orderCreatedAt** | **OffsetDateTime** | Date and time when the related order was created. |  [optional] |
|**quantity** | **Integer** | Number of ordered items associated with the conversion subtracted by number of items returned. |  [optional] |
|**marketplace** | [**CpsConversionMarketplace**](CpsConversionMarketplace.md) |  |  [optional] |
|**offer** | [**CpsConversionOffer**](CpsConversionOffer.md) |  |  [optional] |
|**commission** | [**CpsConversionCommission**](CpsConversionCommission.md) |  |  [optional] |
|**publisherUrlParameters** | **Map&lt;String, String&gt;** | Parameters from the publisher&#39;s URL. |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| CREATED | &quot;CREATED&quot; |
| REJECTED | &quot;REJECTED&quot; |
| CONFIRMED | &quot;CONFIRMED&quot; |



