

# CheckoutForm


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** | Checkout form id |  |
|**messageToSeller** | **String** | Message from buyer to seller |  [optional] |
|**buyer** | [**CheckoutFormBuyerReference**](CheckoutFormBuyerReference.md) |  |  |
|**payment** | [**CheckoutFormPaymentReference**](CheckoutFormPaymentReference.md) |  |  [optional] |
|**status** | **CheckoutFormStatus** |  |  |
|**fulfillment** | [**CheckoutFormFulfillment**](CheckoutFormFulfillment.md) |  |  [optional] |
|**delivery** | [**CheckoutFormDeliveryReference**](CheckoutFormDeliveryReference.md) |  |  [optional] |
|**invoice** | [**CheckoutFormInvoiceInfo**](CheckoutFormInvoiceInfo.md) |  |  [optional] |
|**lineItems** | [**List&lt;CheckoutFormLineItem&gt;**](CheckoutFormLineItem.md) |  |  |
|**surcharges** | [**List&lt;CheckoutFormPaymentReference&gt;**](CheckoutFormPaymentReference.md) |  |  |
|**discounts** | [**List&lt;CheckoutFormDiscount&gt;**](CheckoutFormDiscount.md) | Deprecated. This field is deprecated in favor of &#x60;lineItems[].discounts&#x60; and will be removed in the future. |  |
|**note** | [**CheckoutFormNoteReference**](CheckoutFormNoteReference.md) |  |  [optional] |
|**marketplace** | [**CheckoutFormMarketplace**](CheckoutFormMarketplace.md) |  |  [optional] |
|**summary** | [**CheckoutFormSummary**](CheckoutFormSummary.md) |  |  |
|**updatedAt** | **String** | Provided in [ISO 8601 format](https://en.wikipedia.org/wiki/ISO_8601). |  [optional] |
|**revision** | **String** | Checkout form revision |  [optional] |



