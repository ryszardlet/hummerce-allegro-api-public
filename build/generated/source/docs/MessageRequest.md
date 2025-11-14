

# MessageRequest

Request body to add message to the dispute. Presence of text or attachment fields or both is required.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**text** | **String** |  |  |
|**attachments** | [**List&lt;DisputeAttachmentId&gt;**](DisputeAttachmentId.md) |  |  [optional] |
|**type** | [**TypeEnum**](#TypeEnum) | Type of message, &#x60;END_REQUEST&#x60; is only allowed for disputes while return-related types are only allowed for claims. |  |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| REGULAR | &quot;REGULAR&quot; |
| END_REQUEST | &quot;END_REQUEST&quot; |
| RETURN_REQUIRED_SELLER_LABEL | &quot;RETURN_REQUIRED_SELLER_LABEL&quot; |
| RETURN_REQUIRED_CUSTOM | &quot;RETURN_REQUIRED_CUSTOM&quot; |
| RETURN_NOT_REQUIRED | &quot;RETURN_NOT_REQUIRED&quot; |



