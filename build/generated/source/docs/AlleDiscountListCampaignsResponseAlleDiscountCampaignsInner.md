

# AlleDiscountListCampaignsResponseAlleDiscountCampaignsInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | The id of the campaign. |  [optional] |
|**name** | **String** | Name of the campaign. |  [optional] |
|**type** | [**TypeEnum**](#TypeEnum) | Field providing info about the type of the campaign. Two possible values:   - SOURCING - no additional requirements.   - DISCOUNT - requires price lower than the lowest from 30 days, created badge has crossed out price. |  [optional] |
|**visibility** | [**AlleDiscountListCampaignsResponseAlleDiscountCampaignsInnerVisibility**](AlleDiscountListCampaignsResponseAlleDiscountCampaignsInnerVisibility.md) |  |  [optional] |
|**application** | [**AlleDiscountListCampaignsResponseAlleDiscountCampaignsInnerApplication**](AlleDiscountListCampaignsResponseAlleDiscountCampaignsInnerApplication.md) |  |  [optional] |
|**publication** | [**AlleDiscountListCampaignsResponseAlleDiscountCampaignsInnerPublication**](AlleDiscountListCampaignsResponseAlleDiscountCampaignsInnerPublication.md) |  |  [optional] |
|**marketplace** | [**AlleDiscountListCampaignsResponseAlleDiscountCampaignsInnerMarketplace**](AlleDiscountListCampaignsResponseAlleDiscountCampaignsInnerMarketplace.md) |  |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| SOURCING | &quot;SOURCING&quot; |
| DISCOUNT | &quot;DISCOUNT&quot; |



