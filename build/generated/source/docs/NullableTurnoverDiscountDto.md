

# NullableTurnoverDiscountDto

Turnover discount for a marketplace.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**marketplaceId** | **String** | Marketplace ID. |  [optional] |
|**status** | [**StatusEnum**](#StatusEnum) | Turnover discount status. |  [optional] |
|**definitions** | [**List&lt;TurnoverDiscountDefinitionDto&gt;**](TurnoverDiscountDefinitionDto.md) | Definitions currently active or active in the future. |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| ACTIVATING | &quot;ACTIVATING&quot; |
| ACTIVE | &quot;ACTIVE&quot; |
| DEACTIVATING | &quot;DEACTIVATING&quot; |
| NULL | &quot;null&quot; |



