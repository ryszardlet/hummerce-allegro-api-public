

# ProductSetElementProduct

You should enter the product identifier (UUID or EAN) or a complete product definition.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | **String** | Product name. |  [optional] |
|**category** | [**ProductCategory**](ProductCategory.md) |  |  [optional] |
|**id** | **String** | Product id. |  [optional] |
|**idType** | [**IdTypeEnum**](#IdTypeEnum) | Type of id. This field is optional. It helps in finding products more accurately. If an idType is not set, a given id is understood as a product&#39;s id.  - &#x60;GTIN&#x60; - restricts the search filtering to GTINs (Global Trade Item Number), e.g. EAN, ISBN, UPC.  - &#x60;MPN&#x60; - restricts the search filtering to MPNs (Manufacturer Part Number). |  [optional] |
|**parameters** | [**List&lt;ParameterProductOfferRequest&gt;**](ParameterProductOfferRequest.md) | List of product parameters. |  [optional] |
|**images** | **List&lt;String&gt;** | List of product images. |  [optional] |



## Enum: IdTypeEnum

| Name | Value |
|---- | -----|
| GTIN | &quot;GTIN&quot; |
| MPN | &quot;MPN&quot; |



