

# SaleProductOfferResponseV1AllOf


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** |  |  [optional] |
|**productSet** | [**List&lt;SaleProductOfferResponseV1AllOfProductSetInner&gt;**](SaleProductOfferResponseV1AllOfProductSetInner.md) |  |  [optional] |
|**category** | [**OfferCategory**](OfferCategory.md) |  |  [optional] |
|**attachments** | [**List&lt;ProductOfferAttachmentInner&gt;**](ProductOfferAttachmentInner.md) | An array of offer attachments. |  [optional] |
|**fundraisingCampaign** | [**ProductOfferFundraisingCampaignResponse**](ProductOfferFundraisingCampaignResponse.md) |  |  [optional] |
|**additionalServices** | [**ProductOfferAdditionalServicesResponse**](ProductOfferAdditionalServicesResponse.md) |  |  [optional] |
|**delivery** | [**DeliveryProductOfferResponse**](DeliveryProductOfferResponse.md) |  |  [optional] |
|**publication** | [**SaleProductOfferPublicationResponse**](SaleProductOfferPublicationResponse.md) |  |  [optional] |
|**additionalMarketplaces** | [**Map&lt;String, AdditionalMarketplacesResponseValue&gt;**](AdditionalMarketplacesResponseValue.md) | Selected information about the offer in each additional service. This field does not contain information about the base marketplace of the offer. You will find all available marketplaces here. Even if the seller does not want the offer to be visible in the additional service, we will return it in response. |  [optional] |
|**b2b** | [**B2b**](B2b.md) |  |  [optional] |
|**compatibilityList** | [**CompatibilityListProductOfferResponse**](CompatibilityListProductOfferResponse.md) |  |  [optional] |
|**language** | **String** | Declared base language of the offer. |  [optional] |
|**validation** | [**Validation**](Validation.md) |  |  [optional] |
|**warnings** | [**List**](List.md) |  |  [optional] |
|**afterSalesServices** | [**AfterSalesServices**](AfterSalesServices.md) |  |  [optional] |
|**discounts** | [**DiscountsProductOfferResponse**](DiscountsProductOfferResponse.md) |  |  [optional] |
|**stock** | [**Stock**](Stock.md) |  |  [optional] |
|**parameters** | [**List&lt;ParameterProductOfferResponse&gt;**](ParameterProductOfferResponse.md) | List of offer parameters. |  [optional] |
|**contact** | [**SaleProductOfferResponseV1AllOfContact**](SaleProductOfferResponseV1AllOfContact.md) |  |  [optional] |
|**createdAt** | **OffsetDateTime** | Creation date: Format (ISO 8601) - yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSSZ. Cannot be modified. |  [optional] |
|**updatedAt** | **OffsetDateTime** | Last update date: Format (ISO 8601) - yyyy-MM-dd&#39;T&#39;HH:mm:ss.SSSZ. Cannot be modified. |  [optional] |



