

# SellerRebateDto


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**benefits** | [**List&lt;Benefit&gt;**](Benefit.md) | What kind of rebate will be given |  |
|**createdAt** | **OffsetDateTime** | when was this rebate created |  [optional] |
|**id** | **String** | Rebate identifier |  |
|**offerCriteria** | [**List&lt;SellerRebateOfferCriterion&gt;**](SellerRebateOfferCriterion.md) | What offers will be included |  |
|**status** | [**StatusEnum**](#StatusEnum) |  |  |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| ACTIVE | &quot;ACTIVE&quot; |
| INACTIVE | &quot;INACTIVE&quot; |
| SUSPENDED | &quot;SUSPENDED&quot; |



