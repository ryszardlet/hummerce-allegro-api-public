

# BadgeOperation


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Badge operation ID. |  |
|**type** | [**TypeEnum**](#TypeEnum) | Badge operation type. |  |
|**createdAt** | **String** | Provided in [ISO 8601 format](https://en.wikipedia.org/wiki/ISO_8601). |  |
|**updatedAt** | **String** | Provided in [ISO 8601 format](https://en.wikipedia.org/wiki/ISO_8601). |  |
|**campaign** | [**BadgeApplicationCampaign**](BadgeApplicationCampaign.md) |  |  |
|**offer** | [**BadgeApplicationOffer**](BadgeApplicationOffer.md) |  |  |
|**process** | [**BadgeOperationProcess**](BadgeOperationProcess.md) |  |  |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| UPDATE | &quot;UPDATE&quot; |
| FINISH | &quot;FINISH&quot; |



