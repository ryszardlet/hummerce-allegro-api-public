

# PromoOptionsModification


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**modificationType** | [**ModificationTypeEnum**](#ModificationTypeEnum) | Type of modification to be applied. |  [optional] |
|**packageType** | [**PackageTypeEnum**](#PackageTypeEnum) | Type of promotion package to be changed/removed. |  [optional] |
|**packageId** | **String** | Promotion package identifier. |  [optional] |



## Enum: ModificationTypeEnum

| Name | Value |
|---- | -----|
| CHANGE | &quot;CHANGE&quot; |
| REMOVE_WITH_END_OF_CYCLE | &quot;REMOVE_WITH_END_OF_CYCLE&quot; |
| REMOVE_NOW | &quot;REMOVE_NOW&quot; |



## Enum: PackageTypeEnum

| Name | Value |
|---- | -----|
| BASE | &quot;BASE&quot; |
| EXTRA | &quot;EXTRA&quot; |



