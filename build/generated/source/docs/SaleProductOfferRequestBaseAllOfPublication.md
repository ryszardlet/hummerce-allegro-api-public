

# SaleProductOfferRequestBaseAllOfPublication


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**duration** | **String** | This field must be set to one of the following:&lt;br/&gt; - for auctions: 1 day, 3 days, 5 days, 7 days, 10 days&lt;br/&gt; - for buy-now offers: 3 days, 5 days, 7 days, 10 days, 20 days, 30 days&lt;br/&gt; - for advertisements: 10 days, 20 days, 30 days.&lt;br/&gt; The value is in ISO 8601 format (example: PT24H, PT72H). |  [optional] |
|**startingAt** | **OffsetDateTime** | Publication starting date: Format (ISO 8601) - &lt;code&gt;yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSSZ&lt;/code&gt;. Cannot be modified after activation or ending of the offer. |  [optional] |
|**endingAt** | **OffsetDateTime** | Publication ending date: Format (ISO 8601) - &lt;code&gt;yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSSZ&lt;/code&gt;. Cannot be modified, except for charity auctions by selected partners and not after activation nor ending of the offer. |  [optional] |
|**status** | **OfferStatus** |  |  [optional] |



