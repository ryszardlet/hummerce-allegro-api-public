

# ReserveInfo

Contains information about amount of reserve and its sufficiency for next days. If status is set to NOT_ENOUGH_DATA value of will not be sent.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**outOfStockIn** | **BigDecimal** | Prediction of number of days in which inventory will be sold out. |  [optional] |
|**status** | [**StatusEnum**](#StatusEnum) | Gives information about inventory, that can not be expressed using &#x60;outOfStockIn&#x60; property. Can be one of the given values: NOT_ENOUGH_DATA - not enough data to calculate sufficiency, LOW_STOCK - inventory quantity will run out soon (in 14 days or less) NORMAL - prediction can be calculated, EXCESS_ONE_YEAR - amount of inventory will not be exhausted in (approximately) one year threshold. |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| NOT_ENOUGH_DATA | &quot;NOT_ENOUGH_DATA&quot; |
| LOW_STOCK | &quot;LOW_STOCK&quot; |
| NORMAL | &quot;NORMAL&quot; |
| EXCESS_ONE_YEAR | &quot;EXCESS_ONE_YEAR&quot; |



