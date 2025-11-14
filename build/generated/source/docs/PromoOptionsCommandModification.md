

# PromoOptionsCommandModification


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**basePackage** | [**PromoOptionsCommandModificationBasePackage**](PromoOptionsCommandModificationBasePackage.md) |  |  [optional] |
|**extraPackages** | [**List&lt;PromoOptionsCommandModificationPackage&gt;**](PromoOptionsCommandModificationPackage.md) | Extra packages to be set on offer. Omitting this parameter will preserve the packages already present. |  [optional] |
|**modificationTime** | [**ModificationTimeEnum**](#ModificationTimeEnum) | Time at which the modification will be applied. |  [optional] |



## Enum: ModificationTimeEnum

| Name | Value |
|---- | -----|
| NOW | &quot;NOW&quot; |
| END_OF_CYCLE | &quot;END_OF_CYCLE&quot; |



