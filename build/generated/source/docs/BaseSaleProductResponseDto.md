

# BaseSaleProductResponseDto


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** |  |  |
|**name** | **String** | Name of the product. |  |
|**description** | [**StandardizedDescription**](StandardizedDescription.md) |  |  [optional] |
|**category** | [**ProductCategoryWithPath**](ProductCategoryWithPath.md) |  |  |
|**images** | [**List&lt;ImageUrl&gt;**](ImageUrl.md) |  |  [optional] |
|**parameters** | [**List&lt;ProductParameterDto&gt;**](ProductParameterDto.md) |  |  [optional] |
|**isDraft** | **Boolean** | Flag that informs if product is waiting for resolution of basic parameters change proposal. |  [optional] |
|**aiCoCreatedContent** | [**AiCoCreatedContent**](AiCoCreatedContent.md) |  |  [optional] |
|**trustedContent** | [**TrustedContent**](TrustedContent.md) |  |  [optional] |
|**hasProtectedBrand** | **Boolean** | Flag that informs if product is a part of a protected brand&#39;s assortment and its use may be restricted. |  [optional] |
|**productSafety** | [**SaleProductSafetyDto**](SaleProductSafetyDto.md) |  |  [optional] |
|**publication** | [**BaseSaleProductResponseDtoPublication**](BaseSaleProductResponseDtoPublication.md) |  |  [optional] |



