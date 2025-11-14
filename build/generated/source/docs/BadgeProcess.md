

# BadgeProcess

Information about badge processing.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**status** | [**StatusEnum**](#StatusEnum) |  |  |
|**rejectionReasons** | [**List&lt;BadgeApplicationRejectionReason&gt;**](BadgeApplicationRejectionReason.md) | A list of messages with rejection reasons. Returned for process.status &#x3D; DECLINED only. |  |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| IN_VERIFICATION | &quot;IN_VERIFICATION&quot; |
| WAITING_FOR_PUBLICATION | &quot;WAITING_FOR_PUBLICATION&quot; |
| ACTIVE | &quot;ACTIVE&quot; |
| FINISHED | &quot;FINISHED&quot; |
| DECLINED | &quot;DECLINED&quot; |



