

# PostPurchaseIssue


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Identifier of the issue |  [optional] |
|**type** | [**TypeEnum**](#TypeEnum) | Whether the issue is a dispute or a claim |  [optional] |
|**referenceNumber** | **String** | Human readable claim identifier. Null for disputes |  [optional] |
|**decisionDueDate** | **OffsetDateTime** | Deadline for claim acceptance or rejection. Null for disputes |  [optional] |
|**openedDate** | **OffsetDateTime** | The most recent date when the issue has been opened or reopened |  [optional] |
|**subject** | **String** | Subject of the issue |  [optional] |
|**buyer** | [**PostPurchaseIssueUser**](PostPurchaseIssueUser.md) |  |  [optional] |
|**checkoutForm** | [**PostPurchaseIssueCheckoutForm**](PostPurchaseIssueCheckoutForm.md) |  |  [optional] |
|**currentState** | [**PostPurchaseIssueState**](PostPurchaseIssueState.md) |  |  [optional] |
|**chat** | [**PostPurchaseIssueChat**](PostPurchaseIssueChat.md) |  |  [optional] |
|**expectations** | [**List&lt;PostPurchaseIssueExpectation&gt;**](PostPurchaseIssueExpectation.md) | A list of expected solutions |  [optional] |
|**description** | **String** |  |  [optional] |
|**offer** | [**PostPurchaseIssueOffer**](PostPurchaseIssueOffer.md) |  |  [optional] |
|**product** | [**PostPurchaseIssueProduct**](PostPurchaseIssueProduct.md) |  |  [optional] |
|**reason** | [**PostPurchaseIssueReason**](PostPurchaseIssueReason.md) |  |  [optional] |
|**right** | [**RightEnum**](#RightEnum) | Field only present for claims (not disputes) |  [optional] |
|**attachments** | [**List&lt;PostPurchaseIssueAttachment&gt;**](PostPurchaseIssueAttachment.md) |  |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| DISPUTE | &quot;DISPUTE&quot; |
| CLAIM | &quot;CLAIM&quot; |



## Enum: RightEnum

| Name | Value |
|---- | -----|
| WARRANTY | &quot;WARRANTY&quot; |
| COMPLAINT | &quot;COMPLAINT&quot; |
| NULL | &quot;null&quot; |



