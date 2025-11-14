

# CategoryDto

The category data.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | The ID of the category. This can be either in UUID format or an integer format. You should be ready to accept any string value as the category ID. |  [optional] |
|**leaf** | **Boolean** | Indicates whether the category is at the lowest level. Leaf categories do not have any children. Offers can be listed only in leaf categories. |  [optional] |
|**name** | **String** | Name of the category in Polish. |  [optional] |
|**options** | [**CategoryOptionsDto**](CategoryOptionsDto.md) |  |  [optional] |
|**parent** | [**CategoryDtoParent**](CategoryDtoParent.md) |  |  [optional] |



