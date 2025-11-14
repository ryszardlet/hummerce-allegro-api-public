

# CheckoutFormLineItem

Order item

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** | Line item identifier |  |
|**offer** | [**OfferReference**](OfferReference.md) |  |  |
|**quantity** | **BigDecimal** | quantity |  |
|**originalPrice** | [**Price**](Price.md) |  |  |
|**price** | [**Price**](Price.md) |  |  |
|**reconciliation** | [**LineItemReconciliation**](LineItemReconciliation.md) |  |  [optional] |
|**selectedAdditionalServices** | [**List&lt;CheckoutFormAdditionalService&gt;**](CheckoutFormAdditionalService.md) |  |  [optional] |
|**vouchers** | [**List&lt;LineItemVoucher&gt;**](LineItemVoucher.md) |  |  [optional] |
|**tax** | [**CheckoutFormLineItemTax**](CheckoutFormLineItemTax.md) |  |  [optional] |
|**boughtAt** | **OffsetDateTime** | ISO date when offer was bought |  [optional] |
|**discounts** | [**List&lt;LineItemDiscount&gt;**](LineItemDiscount.md) |  |  [optional] |



