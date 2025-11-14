

# Dispute


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Identifier of the dispute |  |
|**subject** | [**Subject**](Subject.md) |  |  |
|**status** | [**StatusEnum**](#StatusEnum) |  |  |
|**messagesStatus** | [**MessagesStatusEnum**](#MessagesStatusEnum) |  |  |
|**buyer** | [**DisputeUser**](DisputeUser.md) |  |  |
|**checkoutForm** | [**DisputeCheckoutForm**](DisputeCheckoutForm.md) |  |  |
|**message** | [**DisputeFirstMessage**](DisputeFirstMessage.md) |  |  |
|**messagesCount** | **Integer** |  |  |
|**openedDate** | **OffsetDateTime** | Recent date when the dispute has been opened or reopened |  [optional] |
|**lastMessageCreationDate** | **OffsetDateTime** |  |  |
|**claim** | [**DisputeClaim**](DisputeClaim.md) |  |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| CLOSED | &quot;CLOSED&quot; |
| ONGOING | &quot;ONGOING&quot; |
| UNRESOLVED | &quot;UNRESOLVED&quot; |



## Enum: MessagesStatusEnum

| Name | Value |
|---- | -----|
| NEW | &quot;NEW&quot; |
| SELLER_REPLIED | &quot;SELLER_REPLIED&quot; |
| BUYER_REPLIED | &quot;BUYER_REPLIED&quot; |
| ALLEGRO_ADVISOR_REPLIED | &quot;ALLEGRO_ADVISOR_REPLIED&quot; |



