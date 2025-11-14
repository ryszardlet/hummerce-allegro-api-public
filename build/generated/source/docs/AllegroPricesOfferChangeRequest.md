

# AllegroPricesOfferChangeRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**status** | [**StatusEnum**](#StatusEnum) | Use it to update the consent on the base marketplace of the offer. |  [optional] |
|**additionalMarketplaces** | [**Map&lt;String, AllegroPricesAccountChangeRequestAdditionalMarketplacesValue&gt;**](AllegroPricesAccountChangeRequestAdditionalMarketplacesValue.md) | Use it to update the consent on marketplaces other than the base marketplace of the offer. |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| ALLOWED | &quot;ALLOWED&quot; |
| DENIED | &quot;DENIED&quot; |



