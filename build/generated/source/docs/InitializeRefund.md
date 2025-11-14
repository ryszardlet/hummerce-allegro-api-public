

# InitializeRefund


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**payment** | [**RefundPayment**](RefundPayment.md) |  |  |
|**order** | [**RefundOrder**](RefundOrder.md) |  |  [optional] |
|**commandId** | **String** | Command UUID. If empty, idempotency will not be supported. |  [optional] |
|**reason** | [**ReasonEnum**](#ReasonEnum) | Reason for a payment refund. |  |
|**lineItems** | [**List&lt;RefundLineItem&gt;**](RefundLineItem.md) | List of order&#39;s line items which can be refunded. |  [optional] |
|**delivery** | [**InitializeRefundDelivery**](InitializeRefundDelivery.md) |  |  [optional] |
|**overpaid** | [**InitializeRefundOverpaid**](InitializeRefundOverpaid.md) |  |  [optional] |
|**surcharges** | [**List&lt;PaymentsSurcharge&gt;**](PaymentsSurcharge.md) | List of surcharges for payment which can be refunded. |  [optional] |
|**additionalServices** | [**InitializeRefundAdditionalServices**](InitializeRefundAdditionalServices.md) |  |  [optional] |
|**sellerComment** | **String** | Sellers optional justification for refund. |  [optional] |



## Enum: ReasonEnum

| Name | Value |
|---- | -----|
| REFUND | &quot;REFUND&quot; |
| COMPLAINT | &quot;COMPLAINT&quot; |
| PRODUCT_NOT_AVAILABLE | &quot;PRODUCT_NOT_AVAILABLE&quot; |
| PAID_VALUE_TOO_LOW | &quot;PAID_VALUE_TOO_LOW&quot; |
| OVERPAID | &quot;OVERPAID&quot; |
| CANCELLED_BY_BUYER | &quot;CANCELLED_BY_BUYER&quot; |
| NOT_COLLECTED | &quot;NOT_COLLECTED&quot; |



