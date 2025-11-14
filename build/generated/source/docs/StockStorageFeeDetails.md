

# StockStorageFeeDetails

Details about charged storage fee. Only present in case of CHARGED status, null otherwise.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**chargedItemsQuantity** | **BigDecimal** | Number of items, for which storage fee was charged. For example seller might have 20 items in total, but only 3 of them are stored longer than free storage period, so the fee is applied only for them. |  [optional] |
|**amountNet** | **BigDecimal** | Total net amount of the charged fee. |  [optional] |
|**amountGross** | **BigDecimal** | Total gross amount of the charged fee. |  [optional] |
|**currency** | **String** | Currency in which the fee was charged. |  [optional] |



