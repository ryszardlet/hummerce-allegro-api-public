

# RefundClaimLineItem

Purchase associated with the refund application.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | ID of the purchase associated with the refund application. |  [optional] |
|**quantity** | **Integer** | Total quantity of product purchased by the buyer. Equal to or greater than quantity for which the seller filed the refund application. |  [optional] |
|**boughtAt** | **OffsetDateTime** | Date when the purchase was made. |  [optional] |
|**offer** | [**RefundClaimLineItemOffer**](RefundClaimLineItemOffer.md) |  |  [optional] |



