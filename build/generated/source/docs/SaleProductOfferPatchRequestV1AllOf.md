

# SaleProductOfferPatchRequestV1AllOf


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**productSet** | [**List&lt;SaleProductOfferRequestV1AllOfProductSetInner&gt;**](SaleProductOfferRequestV1AllOfProductSetInner.md) |  |  [optional] |
|**b2b** | [**B2b**](B2b.md) |  |  [optional] |
|**attachments** | [**List&lt;ProductOfferAttachmentInner&gt;**](ProductOfferAttachmentInner.md) | An array of offer attachments. |  [optional] |
|**fundraisingCampaign** | [**ProductOfferFundraisingCampaignRequest**](ProductOfferFundraisingCampaignRequest.md) |  |  [optional] |
|**additionalServices** | [**ProductOfferAdditionalServicesRequest**](ProductOfferAdditionalServicesRequest.md) |  |  [optional] |
|**compatibilityList** | [**SaleProductOfferRequestV1AllOfCompatibilityList**](SaleProductOfferRequestV1AllOfCompatibilityList.md) |  |  [optional] |
|**delivery** | [**SaleProductOfferRequestV1AllOfDelivery**](SaleProductOfferRequestV1AllOfDelivery.md) |  |  [optional] |
|**stock** | [**SaleProductOffersRequestStock**](SaleProductOffersRequestStock.md) |  |  [optional] |
|**publication** | [**SaleProductOfferPublicationRequest**](SaleProductOfferPublicationRequest.md) |  |  [optional] |
|**additionalMarketplaces** | [**Map&lt;String, AdditionalMarketplacesRequestValue&gt;**](AdditionalMarketplacesRequestValue.md) | Selected information about the offer in each additional service. This field does not contain information about the base marketplace of the offer.&lt;br/&gt; Possible values of &#x60;marketplaceId&#x60; can be obtained from &#x60;GET /marketplaces&#x60; resource.&lt;/br&gt; See [Allegro foreign marketplaces](https://developer.allegro.pl/tutorials/listing-and-managing-offers-on-foreign-marketplaces-7GndGjeAATn) for more details regarding this field. |  [optional] |
|**language** | **String** | Declared base language of the offer. |  [optional] |



