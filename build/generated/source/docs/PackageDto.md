

# PackageDto


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**waybill** | **String** | Waybill number (carrier tracking number). |  [optional] |
|**type** | [**TypeEnum**](#TypeEnum) |  |  [optional] |
|**length** | [**DimensionValue**](DimensionValue.md) |  |  [optional] |
|**width** | [**DimensionValue**](DimensionValue.md) |  |  [optional] |
|**height** | [**DimensionValue**](DimensionValue.md) |  |  [optional] |
|**weight** | [**WeightValue**](WeightValue.md) |  |  [optional] |
|**textOnLabel** | **String** | Additional information on the package label. |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| DOX | &quot;DOX&quot; |
| PACKAGE | &quot;PACKAGE&quot; |
| PALLET | &quot;PALLET&quot; |
| OTHER | &quot;OTHER&quot; |



