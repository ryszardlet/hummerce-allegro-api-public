

# CustomerReturnRefundRejectionRequestRejection

Refund rejection

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**code** | [**CodeEnum**](#CodeEnum) | Refund rejection code |  |
|**reason** | **String** | Refund rejection reason, required when code is REFUND_REJECTED |  [optional] |



## Enum: CodeEnum

| Name | Value |
|---- | -----|
| REFUND_REJECTED | &quot;REFUND_REJECTED&quot; |
| NEW_ITEM_SENT | &quot;NEW_ITEM_SENT&quot; |
| ITEM_FIXED | &quot;ITEM_FIXED&quot; |
| MISSING_PART_SENT | &quot;MISSING_PART_SENT&quot; |



