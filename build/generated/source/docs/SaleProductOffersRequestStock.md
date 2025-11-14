

# SaleProductOffersRequestStock


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**available** | **Integer** | Quantity of this offer available for sale - how many times this offer can be sold. Offer can be activated only with stock being greater then 0. Setting this quantity to 0 for &#39;ACTIVE&#39; or &#39;ACTIVATING&#39; offer will trigger changing its status to &#39;ENDED&#39;. |  [optional] |
|**unit** | [**UnitEnum**](#UnitEnum) | Stock unit |  [optional] |



## Enum: UnitEnum

| Name | Value |
|---- | -----|
| UNIT | &quot;UNIT&quot; |
| PAIR | &quot;PAIR&quot; |
| SET | &quot;SET&quot; |



