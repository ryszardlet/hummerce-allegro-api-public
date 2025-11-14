

# DeliverySettingsResponseJoinPolicy

Policy of calculating delivery costs.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**strategy** | [**StrategyEnum**](#StrategyEnum) | Strategy used to calculate delivery cost for items from offers with different delivery costs. The possible values:   * &#x60;MAX&#x60; - The buyer will pay for the most expensive delivery   * &#x60;MIN&#x60; - The buyer will pay for the cheapest delivery   * &#x60;SUM&#x60; - Items will be sent in separate parcels and delivery costs will be sum of delivery costs for each item. |  |



## Enum: StrategyEnum

| Name | Value |
|---- | -----|
| MIN | &quot;MIN&quot; |
| MAX | &quot;MAX&quot; |
| SUM | &quot;SUM&quot; |



