

# StockSellingStats

Represents selling stats of given product in merchant's stock.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**lastWeekAverage** | **BigDecimal** | Moving daily sales average calculated for last week (7 calendar days before current day), rounded to integer using \&quot;half up\&quot; logic. Doesn&#39;t include sales for current day. Note that this number is not stable and might change between subsequent requests due to e.g. cancellations of orders within the calculation period. |  [optional] |
|**lastThirtyDaysSum** | **BigDecimal** | Total sales for the last 30 calendar days. Doesn&#39;t include sales for current day. Note that this number is not stable and might change between subsequent requests due to e.g. cancellations of orders within the calculation period. |  [optional] |



