

# OfferSellingMode

This section describes the selling format and prices.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**format** | **SellingModeFormat** |  |  [optional] |
|**price** | [**OfferPrice**](OfferPrice.md) |  |  [optional] |
|**fixedPrice** | [**OfferFixedPrice**](OfferFixedPrice.md) |  |  [optional] |
|**popularity** | **Integer** | Lower bound of popularity range of the offer for *BUY_NOW* selling format. |  [optional] |
|**popularityRange** | **String** | Popularity ranges of the offer for *BUY_NOW* selling format. Possible values: 0, [1-5], [6-10], [11-20], [21-50], [51-100] and [101+] |  [optional] |
|**bidCount** | **Integer** | Number of bidders for *AUCTION* selling format. |  [optional] |



