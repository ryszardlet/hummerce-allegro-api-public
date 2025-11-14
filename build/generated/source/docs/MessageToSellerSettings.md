

# MessageToSellerSettings

Defines message to the seller settings options.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**mode** | [**ModeEnum**](#ModeEnum) | Specify message to seller type.  * &#x60;OPTIONAL&#x60;: buyer is able to enter a message for the seller  * &#x60;HIDDEN&#x60;: there is no message box for the seller  * &#x60;REQUIRED&#x60;: buyer is forced to enter a message for the seller (limited to categories with &#x60;sellerCanRequirePurchaseComments&#x60; option) |  [optional] |
|**hint** | **String** | Specify hint for REQUIRED message displayed for buyer |  [optional] |



## Enum: ModeEnum

| Name | Value |
|---- | -----|
| OPTIONAL | &quot;OPTIONAL&quot; |
| HIDDEN | &quot;HIDDEN&quot; |
| REQUIRED | &quot;REQUIRED&quot; |



