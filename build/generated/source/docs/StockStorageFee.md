

# StockStorageFee

Information about storage fee for a given product in merchant's stock.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**status** | [**StatusEnum**](#StatusEnum) | Status of the storage fee. * NOT_APPLICABLE - fee for yesterday has not been charged. * CHARGED - the fee has been charged on seller&#39;s billing.  |  [optional] |
|**feeStatusAt** | **String** | Date when the fee was charged. Normally we return the data for the day before. However, due to asynchronous nature of fee update process, which are calculated overnight, it is possible to have some outdated entries when querying during fee recalculation process. This value allows to ensure that you work on the most recent data. |  [optional] |
|**details** | [**StockStorageFeeDetails**](StockStorageFeeDetails.md) |  |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| NOT_APPLICABLE | &quot;NOT_APPLICABLE&quot; |
| CHARGED | &quot;CHARGED&quot; |



