

# ReceivingState


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**updatedAt** | **OffsetDateTime** | The date and time when report was updated last time. Provided in [ISO 8601 format](link: https://en.wikipedia.org/wiki/ISO_8601). |  [optional] |
|**stage** | [**StageEnum**](#StageEnum) | Stage of Advance Ship Notice receiving |  [optional] |
|**displayNumber** | **String** | A human friendly identifier of Advance Ship Notice. |  [optional] |
|**content** | [**List&lt;ReceivingEntry&gt;**](ReceivingEntry.md) | The list of products with receiving status. |  [optional] |



## Enum: StageEnum

| Name | Value |
|---- | -----|
| IN_PROGRESS | &quot;IN_PROGRESS&quot; |
| COMPLETED | &quot;COMPLETED&quot; |



