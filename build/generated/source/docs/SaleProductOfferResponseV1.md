

# SaleProductOfferResponseV1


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
|**name** | **String** | Name (title) of an offer. Length cannot be more than 75 characters. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#tytul-oferty\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt;  / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#offer-title\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt; . |  [optional] |
|**payments** | [**Payments**](Payments.md) |  |  [optional] |
|**sellingMode** | [**SellingMode**](SellingMode.md) |  |  [optional] |
|**location** | [**Location**](Location.md) |  |  [optional] |
|**images** | **List&lt;String&gt;** |  |  [optional] |
|**description** | [**StandardizedDescription**](StandardizedDescription.md) |  |  [optional] |
|**external** | [**ExternalId**](ExternalId.md) |  |  [optional] |
|**sizeTable** | [**SizeTable**](SizeTable.md) |  |  [optional] |
|**taxSettings** | [**OfferTaxSettings**](OfferTaxSettings.md) |  |  [optional] |
|**messageToSellerSettings** | [**MessageToSellerSettings**](MessageToSellerSettings.md) |  |  [optional] |



