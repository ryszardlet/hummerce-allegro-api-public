

# CashOnDeliveryLimitDto

Definition of cash on delivery specification for method. If null, then COD is not supported.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**limit** | **BigDecimal** | Maximum value |  [optional] |
|**currency** | **String** | Supported currency: &#39;PLN&#39; | &#39;CZK |  [optional] |
|**paymentType** | [**PaymentTypeEnum**](#PaymentTypeEnum) | Type of payment: Money transfer to merchant bank account or internal wallet payout |  [optional] |
|**forceRequireIban** | **Boolean** | Defined that COD required IBAN for process shipment. If true, then request of shipment creation without IBAN will be rejected. |  [optional] |



## Enum: PaymentTypeEnum

| Name | Value |
|---- | -----|
| MONEY_TRANSFER | &quot;MONEY_TRANSFER&quot; |
| WALLET_TRANSFER | &quot;WALLET_TRANSFER&quot; |



