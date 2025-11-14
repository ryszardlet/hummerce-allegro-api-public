

# SaleProductDto


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Product id. |  |
|**name** | **String** | Product name. |  |
|**category** | [**ProductCategoryWithPath**](ProductCategoryWithPath.md) |  |  |
|**images** | [**List&lt;ImageUrl&gt;**](ImageUrl.md) | List of product images. |  [optional] |
|**parameters** | [**List&lt;ProductParameterDto&gt;**](ProductParameterDto.md) | List of product parameters. |  [optional] |
|**offerRequirements** | [**OfferRequirements**](OfferRequirements.md) |  |  [optional] |
|**compatibilityList** | [**SaleProductCompatibilityList**](SaleProductCompatibilityList.md) |  |  [optional] |
|**tecdocSpecification** | [**TecdocSpecification**](TecdocSpecification.md) |  |  [optional] |
|**description** | [**StandardizedDescription**](StandardizedDescription.md) |  |  [optional] |
|**isDraft** | **Boolean** | Flag that informs if product is waiting for resolution of basic parameters change proposal. |  [optional] |
|**aiCoCreatedContent** | [**AiCoCreatedContent**](AiCoCreatedContent.md) |  |  [optional] |
|**trustedContent** | [**TrustedContent**](TrustedContent.md) |  |  [optional] |
|**hasProtectedBrand** | **Boolean** | Flag that informs if product is a part of a protected brand&#39;s assortment and its use may be restricted. |  [optional] |
|**publication** | [**SaleProductDtoPublication**](SaleProductDtoPublication.md) |  |  [optional] |
|**productSafety** | [**SaleProductSafetyDto**](SaleProductSafetyDto.md) |  |  [optional] |



