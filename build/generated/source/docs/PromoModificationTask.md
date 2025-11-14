

# PromoModificationTask


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**offer** | [**OfferId**](OfferId.md) |  |  [optional] |
|**marketplaceId** | **String** |  |  [optional] |
|**scheduledAt** | **OffsetDateTime** | Date on which the promotion modification task was scheduled: Format (ISO 8601) - yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSSZ. |  [optional] |
|**finishedAt** | **OffsetDateTime** | Date on which the promotion modification task finished processing: Format (ISO 8601) - yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSSZ. |  [optional] |
|**status** | [**StatusEnum**](#StatusEnum) |  |  [optional] |
|**errors** | [**List&lt;Error&gt;**](Error.md) | The list of all the error objects explaining the error. |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| DONE | &quot;DONE&quot; |
| ERROR | &quot;ERROR&quot; |
| IN_PROGRESS | &quot;IN_PROGRESS&quot; |



