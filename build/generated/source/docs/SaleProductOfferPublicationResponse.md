

# SaleProductOfferPublicationResponse


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**duration** | **String** | This field must be set to one of the following:&lt;br/&gt; - for auctions: 1 day, 3 days, 5 days, 7 days, 10 days&lt;br/&gt; - for buy-now offers: 3 days, 5 days, 7 days, 10 days, 20 days, 30 days&lt;br/&gt; - for advertisements: 10 days, 20 days, 30 days.&lt;br/&gt; The value is in ISO 8601 format (example: PT24H, PT72H). |  [optional] |
|**startingAt** | **OffsetDateTime** | Publication starting date: Format (ISO 8601) - &lt;code&gt;yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSSZ&lt;/code&gt;. Cannot be modified after activation or ending of the offer. |  [optional] |
|**status** | **OfferStatus** |  |  [optional] |
|**republish** | **Boolean** | Whether to republish an offer after ending. Automatically republish offers or auctions:&lt;/br&gt; - &#x60;BUY_NOW&#x60; offer type are republished with initial stock, regardless of how many items you have sold.&lt;/br&gt; - &#x60;AUCTION&#x60; offer type are republished only if they were not concluded with purchase.&lt;/br&gt; - &#x60;ADVERTISEMENT&#x60; offer type are republished until it will be finished manually. |  [optional] |
|**endingAt** | **OffsetDateTime** | Publication ending date: Format (ISO 8601) - &lt;code&gt;yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSSZ&lt;/code&gt;. Cannot be modified, except for charity auctions by selected partners and not after activation nor ending of the offer. |  [optional] |
|**endedBy** | [**EndedByEnum**](#EndedByEnum) | Indicates the reason for ending the offer: - &#x60;USER&#x60; - offer ended by the seller. - &#x60;ADMIN&#x60; - offer ended by an admin. - &#x60;EXPIRATION&#x60; - offer duration had expired (valid for offers with specified duration). - &#x60;EMPTY_STOCK&#x60; - offer ended because all available items had been sold out. - &#x60;PRODUCT_DETACHMENT&#x60; - offer ended because its link to the product was removed. Status will only occur   if the base marketplace of offer requires full productization. - &#x60;ERROR&#x60; - offer ended due to internal problem with offer publication. The publication command responded with   success status, but further processing failed. |  [optional] [readonly] |
|**marketplaces** | [**SaleProductOfferPublicationMarketplacesResponse**](SaleProductOfferPublicationMarketplacesResponse.md) |  |  [optional] |



## Enum: EndedByEnum

| Name | Value |
|---- | -----|
| USER | &quot;USER&quot; |
| ADMIN | &quot;ADMIN&quot; |
| EXPIRATION | &quot;EXPIRATION&quot; |
| EMPTY_STOCK | &quot;EMPTY_STOCK&quot; |
| PRODUCT_DETACHMENT | &quot;PRODUCT_DETACHMENT&quot; |
| ERROR | &quot;ERROR&quot; |



