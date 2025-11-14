

# AllegroPricesEligibilityResponse


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**consent** | [**ConsentEnum**](#ConsentEnum) |  |  [optional] |
|**qualification** | [**AllegroPricesQualificationResponse**](AllegroPricesQualificationResponse.md) |  |  [optional] |
|**additionalMarketplaces** | [**Map&lt;String, AllegroPricesEligibilityResponseAdditionalMarketplacesValue&gt;**](AllegroPricesEligibilityResponseAdditionalMarketplacesValue.md) | Eligibility state on marketplces other than the base marketplace of the account. |  [optional] |



## Enum: ConsentEnum

| Name | Value |
|---- | -----|
| ALLOWED | &quot;ALLOWED&quot; |
| DENIED | &quot;DENIED&quot; |



