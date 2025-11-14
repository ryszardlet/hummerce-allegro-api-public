

# BadgeApplicationProcess

Information about processing of the application.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**status** | [**StatusEnum**](#StatusEnum) |  |  |
|**rejectionReasons** | [**List&lt;BadgeApplicationRejectionReason&gt;**](BadgeApplicationRejectionReason.md) | A list of rejection reasons for the badge application. Returned for process.status &#x3D; DECLINED only. |  |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| REQUESTED | &quot;REQUESTED&quot; |
| PROCESSED | &quot;PROCESSED&quot; |
| DECLINED | &quot;DECLINED&quot; |



