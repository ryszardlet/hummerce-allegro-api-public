

# OfferEventEndedOfferAllOfPublication

Information about publication of the given offer.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**endedBy** | [**EndedByEnum**](#EndedByEnum) | Indicates the reason for ending the offer:  - &#x60;USER&#x60; - offer ended by the seller.  - &#x60;ADMIN&#x60; - offer ended by an admin.  - &#x60;EXPIRATION&#x60; - offer duration had expired (valid for offers with specified duration).  - &#x60;EMPTY_STOCK&#x60; - offer ended because all available items had been sold out.  - &#x60;PRODUCT_DETACHMENT&#x60; - offer ended because its link to the product was removed. Status will only occur    if the base marketplace of offer requires full productization.  - &#x60;ERROR&#x60; - offer ended due to internal problem with offer publication. The publication command responded with    success status, but further processing failed.  - &#x60;UNKNOWN&#x60; - in rare cases the reason might be unknown. |  |



## Enum: EndedByEnum

| Name | Value |
|---- | -----|
| USER | &quot;USER&quot; |
| ADMIN | &quot;ADMIN&quot; |
| EXPIRATION | &quot;EXPIRATION&quot; |
| EMPTY_STOCK | &quot;EMPTY_STOCK&quot; |
| PRODUCT_DETACHMENT | &quot;PRODUCT_DETACHMENT&quot; |
| ERROR | &quot;ERROR&quot; |
| UNKNOWN | &quot;UNKNOWN&quot; |



