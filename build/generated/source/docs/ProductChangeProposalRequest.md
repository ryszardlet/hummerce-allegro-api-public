

# ProductChangeProposalRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | **String** | Proposed product name. |  |
|**note** | **String** | Note about product changes proposal. |  [optional] |
|**category** | [**ProductCategory**](ProductCategory.md) |  |  |
|**images** | [**List&lt;ImageUrl&gt;**](ImageUrl.md) | List of product images. At least one image is required. |  |
|**parameters** | [**List&lt;ProductParameter&gt;**](ProductParameter.md) | List of product parameters. |  |
|**notifyViaEmailAfterVerification** | **Boolean** | Receive an email notification after product changes proposal resolution. |  [optional] |
|**language** | **String** | Language of provided proposal data. |  |



