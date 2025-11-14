

# ReceivingStatus


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**quantity** | **Integer** | Product quantity. |  [optional] |
|**receivedType** | [**ReceivedTypeEnum**](#ReceivedTypeEnum) | Received item condition. |  [optional] |
|**reasonCode** | [**ReasonCodeEnum**](#ReasonCodeEnum) | The reasonCode indicates the condition of the product after unpacking. For sellable product is given the reasonCode SELLABLE. For a product that is not suitable for sale receives a code specifying a detailed reason for rejection, e.g. \&quot;DAMAGED_IN_TRANSPORT\&quot; or \&quot;NO_BARCODE\&quot; |  [optional] |



## Enum: ReceivedTypeEnum

| Name | Value |
|---- | -----|
| SELLABLE | &quot;SELLABLE&quot; |
| DAMAGE | &quot;DAMAGE&quot; |
| REJECT | &quot;REJECT&quot; |



## Enum: ReasonCodeEnum

| Name | Value |
|---- | -----|
| SELLABLE | &quot;SELLABLE&quot; |
| DAMAGED_CARRIER_CLAIM | &quot;DAMAGED_CARRIER_CLAIM&quot; |
| DAMAGED_IN_TRANSPORT | &quot;DAMAGED_IN_TRANSPORT&quot; |
| NO_BARCODE | &quot;NO_BARCODE&quot; |
| PRODUCT_NOT_ACCEPTABLE_IN_FULFILLMENT | &quot;PRODUCT_NOT_ACCEPTABLE_IN_FULFILLMENT&quot; |
| SHORT_EXPIRY_DATE | &quot;SHORT_EXPIRY_DATE&quot; |
| UNACCEPTABLE_HAZMAT | &quot;UNACCEPTABLE_HAZMAT&quot; |
| UNACCEPTABLE_PRODUCT_SIZE | &quot;UNACCEPTABLE_PRODUCT_SIZE&quot; |
| UNACCEPTABLE_PRODUCT_VARIANT | &quot;UNACCEPTABLE_PRODUCT_VARIANT&quot; |
| UNSCANNABLE_BARCODE | &quot;UNSCANNABLE_BARCODE&quot; |



