

# QuantityModification

The way the offer quantity should be changed. One of two ways is possible: new quantity, increase/decrease quantity and only one can be chosen at once.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**changeType** | [**ChangeTypeEnum**](#ChangeTypeEnum) | modification type |  [optional] |
|**value** | **Integer** | - For changeType &#x3D; \&quot;FIXED\&quot;, a new stock quantity &gt; 0 - For changeType &#x3D; \&quot;GAIN\&quot;, an increase/decrease in stock quantity |  [optional] |



## Enum: ChangeTypeEnum

| Name | Value |
|---- | -----|
| FIXED | &quot;FIXED&quot; |
| GAIN | &quot;GAIN&quot; |



