

# Message


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** |  |  |
|**status** | [**StatusEnum**](#StatusEnum) |  |  |
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**createdAt** | **OffsetDateTime** |  |  |
|**thread** | [**ThreadId**](ThreadId.md) |  |  |
|**author** | [**MessageAuthor**](MessageAuthor.md) |  |  |
|**text** | **String** |  |  |
|**subject** | **String** |  |  [optional] |
|**relatesTo** | [**MessageRelatedObject**](MessageRelatedObject.md) |  |  |
|**hasAdditionalAttachments** | **Boolean** |  |  |
|**attachments** | [**List&lt;MessageAttachmentInfo&gt;**](MessageAttachmentInfo.md) |  |  |
|**additionalInformation** | [**MessageAdditionalInformation**](MessageAdditionalInformation.md) |  |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| VERIFYING | &quot;VERIFYING&quot; |
| BLOCKED | &quot;BLOCKED&quot; |
| DELIVERED | &quot;DELIVERED&quot; |
| INTERACTING | &quot;INTERACTING&quot; |
| DISMISSED | &quot;DISMISSED&quot; |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| ASK_QUESTION | &quot;ASK_QUESTION&quot; |
| MAIL | &quot;MAIL&quot; |
| MESSAGE_CENTER | &quot;MESSAGE_CENTER&quot; |



