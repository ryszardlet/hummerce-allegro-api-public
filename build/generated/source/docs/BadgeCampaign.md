

# BadgeCampaign


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Badge campaign ID. |  |
|**name** | **String** | Badge campaign name. |  |
|**marketplace** | [**MarketplaceReference**](MarketplaceReference.md) |  |  |
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**eligibility** | [**UserCampaignEligibility**](UserCampaignEligibility.md) |  |  |
|**application** | [**ApplicationTimePolicy**](ApplicationTimePolicy.md) |  |  |
|**visibility** | [**VisibilityTimePolicy**](VisibilityTimePolicy.md) |  |  |
|**publication** | [**PublicationTimePolicy**](PublicationTimePolicy.md) |  |  |
|**regulationsLink** | **String** | Link to campaign Terms &amp; Conditions |  |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| DISCOUNT | &quot;DISCOUNT&quot; |
| STANDARD | &quot;STANDARD&quot; |
| SOURCING | &quot;SOURCING&quot; |



