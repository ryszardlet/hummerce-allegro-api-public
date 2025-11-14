

# MyBidResponse

bid response

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**maxAmount** | [**MaxPrice**](MaxPrice.md) |  |  |
|**minimalPriceMet** | **Boolean** | This indicates if the minimal price of the auction has been met or is not set at all. A minimal price can be set by the seller and is the minimum amount the seller is willing to sell the item for. If the highest bid is not higher than the minimal price when the auction ends, the listing ends and the item is not sold. |  [optional] |
|**highBidder** | **Boolean** | Is this bid currently winning? |  |
|**auction** | [**AuctionDetails**](AuctionDetails.md) |  |  |



