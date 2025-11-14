

# SaleProductOfferPatchRequestV1


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**productSet** | [**List&lt;SaleProductOfferRequestV1AllOfProductSetInner&gt;**](SaleProductOfferRequestV1AllOfProductSetInner.md) |  |  [optional] |
|**b2b** | [**B2b**](B2b.md) |  |  [optional] |
|**attachments** | [**List&lt;ProductOfferAttachmentInner&gt;**](ProductOfferAttachmentInner.md) | An array of offer attachments. |  [optional] |
|**fundraisingCampaign** | [**ProductOfferFundraisingCampaignRequest**](ProductOfferFundraisingCampaignRequest.md) |  |  [optional] |
|**additionalServices** | [**ProductOfferAdditionalServicesRequest**](ProductOfferAdditionalServicesRequest.md) |  |  [optional] |
|**compatibilityList** | [**SaleProductOfferRequestV1AllOfCompatibilityList**](SaleProductOfferRequestV1AllOfCompatibilityList.md) |  |  [optional] |
|**delivery** | [**SaleProductOfferRequestBaseAllOfDelivery**](SaleProductOfferRequestBaseAllOfDelivery.md) |  |  [optional] |
|**stock** | [**SaleProductOffersRequestStock**](SaleProductOffersRequestStock.md) |  |  [optional] |
|**publication** | [**SaleProductOfferRequestBaseAllOfPublication**](SaleProductOfferRequestBaseAllOfPublication.md) |  |  [optional] |
|**additionalMarketplaces** | [**Map&lt;String, AdditionalMarketplacesRequestValue&gt;**](AdditionalMarketplacesRequestValue.md) | Selected information about the offer in each additional service. This field does not contain information about the base marketplace of the offer.&lt;br/&gt; Possible values of &#x60;marketplaceId&#x60; can be obtained from &#x60;GET /marketplaces&#x60; resource.&lt;/br&gt; See [Allegro foreign marketplaces](https://developer.allegro.pl/tutorials/listing-and-managing-offers-on-foreign-marketplaces-7GndGjeAATn) for more details regarding this field. |  [optional] |
|**language** | **String** | Declared base language of the offer. |  [optional] |
|**category** | [**SaleProductOfferRequestBaseAllOfCategory**](SaleProductOfferRequestBaseAllOfCategory.md) |  |  [optional] |
|**parameters** | [**List&lt;ParameterProductOfferRequest&gt;**](ParameterProductOfferRequest.md) |  |  [optional] |
|**afterSalesServices** | [**AfterSalesServicesProductOfferRequest**](AfterSalesServicesProductOfferRequest.md) |  |  [optional] |
|**sizeTable** | [**SizeTable**](SizeTable.md) |  |  [optional] |
|**contact** | [**SaleProductOfferRequestBaseAllOfContact**](SaleProductOfferRequestBaseAllOfContact.md) |  |  [optional] |
|**discounts** | [**DiscountsProductOfferRequest**](DiscountsProductOfferRequest.md) |  |  [optional] |
|**name** | **String** | Name (title) of an offer. Length cannot be more than 75 characters. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#tytul-oferty\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt;  / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#offer-title\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt; . |  [optional] |
|**payments** | [**Payments**](Payments.md) |  |  [optional] |
|**sellingMode** | [**SellingMode**](SellingMode.md) |  |  [optional] |
|**location** | [**Location**](Location.md) |  |  [optional] |
|**images** | **List&lt;String&gt;** |  |  [optional] |
|**description** | [**StandardizedDescription**](StandardizedDescription.md) |  |  [optional] |
|**external** | [**ExternalId**](ExternalId.md) |  |  [optional] |
|**taxSettings** | [**OfferTaxSettings**](OfferTaxSettings.md) |  |  [optional] |
|**messageToSellerSettings** | [**MessageToSellerSettings**](MessageToSellerSettings.md) |  |  [optional] |



