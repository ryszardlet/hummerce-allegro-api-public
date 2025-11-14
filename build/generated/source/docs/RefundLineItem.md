

# RefundLineItem


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** | The line-item identifier. |  |
|**type** | [**TypeEnum**](#TypeEnum) | Type for line items refund. QUANTITY is provided when you can refund one or more items. AMOUNT is provided when you can refund a partial price. |  |
|**quantity** | **BigDecimal** | This field is provided for QUANTITY type only. It specifies how many items will be refunded. |  [optional] |
|**value** | [**RefundLineItemValue**](RefundLineItemValue.md) |  |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| AMOUNT | &quot;AMOUNT&quot; |
| QUANTITY | &quot;QUANTITY&quot; |



