

# CheckoutFormInvoiceAddressCompany

Setting the value to null indicates a private purchase, while any other value indicates a corporate purchase.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | **String** | Name of a company for which invoice should be issued. |  |
|**ids** | [**List&lt;CheckoutFormInvoiceAddressCompanyId&gt;**](CheckoutFormInvoiceAddressCompanyId.md) | Tax ids of a company for which invoice should be issued. |  [optional] |
|**vatPayerStatus** | [**VatPayerStatusEnum**](#VatPayerStatusEnum) | The vat payer status: - &#x60;ACTIVE&#x60; - user explicitly declared as an active VAT taxpayer, - &#x60;NON_ACTIVE&#x60; - user explicitly declared as not an active VAT taxpayer, - &#x60;NOT_APPLICABLE&#x60; - user hasn&#39;t declared the VAT taxpayer status, or it&#39;s not applicable for given address type or provided company numbers. |  |
|**taxId** | **String** | Tax id. |  [optional] |



## Enum: VatPayerStatusEnum

| Name | Value |
|---- | -----|
| ACTIVE | &quot;ACTIVE&quot; |
| NON_ACTIVE | &quot;NON_ACTIVE&quot; |
| NOT_APPLICABLE | &quot;NOT_APPLICABLE&quot; |



