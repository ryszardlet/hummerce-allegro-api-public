

# AdditionalMarketplacesVisibility

Offer additional marketplaces visibility information.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Additional marketplace ID. |  |
|**status** | [**StatusEnum**](#StatusEnum) | Marketplace visibility qualification status. |  |
|**refusalReasons** | [**List&lt;RefusalReason&gt;**](RefusalReason.md) | Reasons of visibility refusal. |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| APPROVED | &quot;APPROVED&quot; |
| REFUSED | &quot;REFUSED&quot; |
| IN_PROGRESS | &quot;IN_PROGRESS&quot; |



