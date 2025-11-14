

# ParametersForPreviewPrice


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**category** | [**Category**](Category.md) |  |  |
|**condition** | [**ConditionEnum**](#ConditionEnum) | Offer condition, if is new, used or other. |  [optional] |
|**duration** | [**DurationEnum**](#DurationEnum) |  |  [optional] |
|**hasAnyQuantity** | **Boolean** |  |  [optional] |
|**numberOfBigPhotos** | **Integer** | If set, minimum value 0 |  [optional] |
|**numberOfPhotos** | **Integer** | If set, minimum value 0 |  [optional] |
|**quantity** | **Integer** | Quantity of items to be sold. If set, minimum value 1 |  [optional] |
|**shop** | **Boolean** | Deprecated. Value &#39;true&#39; sets the &#39;offer.type&#39; field to &#39;shop&#39;, value &#39;false&#39; to &#39;offer&#39;. This field is ignored if &#39;offer.type&#39; field is set. |  [optional] |
|**soldQuantity** | **Integer** | Quantity of sold items. Relates to commission success fee. If set, minimum value 1 |  [optional] |
|**type** | [**TypeEnum**](#TypeEnum) | Offer type. &#39;type&#39; or &#39;shop&#39; fields must be provided. Takes precedence over &#39;shop&#39; field. **Note:** if type &#x3D; &#39;advertisement&#39; then either &#39;quantity&#39; or &#39;soldQuantity&#39; field must be set. |  [optional] |
|**unitPrice** | **BigDecimal** |  |  |
|**bold** | **Boolean** |  |  [optional] |
|**highlight** | **Boolean** |  |  [optional] |
|**departmentPage** | **Boolean** |  |  [optional] |
|**emphasized** | **Boolean** |  |  [optional] |
|**emphasizedHighlightBoldPackage** | **Boolean** |  |  [optional] |
|**multiVariant** | **Boolean** |  |  [optional] |



## Enum: ConditionEnum

| Name | Value |
|---- | -----|
| NEW | &quot;NEW&quot; |
| USED | &quot;USED&quot; |
| OTHER | &quot;OTHER&quot; |



## Enum: DurationEnum

| Name | Value |
|---- | -----|
| PT72H | &quot;PT72H&quot; |
| PT120H | &quot;PT120H&quot; |
| PT168H | &quot;PT168H&quot; |
| PT240H | &quot;PT240H&quot; |
| PT336H | &quot;PT336H&quot; |
| PT480H | &quot;PT480H&quot; |
| PT720H | &quot;PT720H&quot; |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| SHOP | &quot;shop&quot; |
| OFFER | &quot;offer&quot; |
| ADVERTISEMENT | &quot;advertisement&quot; |



