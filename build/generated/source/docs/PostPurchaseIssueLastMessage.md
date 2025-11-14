

# PostPurchaseIssueLastMessage

Summary of the most recent message data

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**status** | [**StatusEnum**](#StatusEnum) | Status of the last message in a dispute or claim:   - *NEW* - The seller never sent a message in the chat. Latest message could have been sent by buyer or advisor.   - *SELLER_REPLIED* - The last message was written by the seller.   - *BUYER_REPLIED - The last message was written by the buyer and the seller has written at least one message previously.   - *ALLEGRO_ADVISOR_REPLIED - The last message was written by an advisor and the seller has written at least one message previously. |  [optional] |
|**createdAt** | **OffsetDateTime** |  |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| NEW | &quot;NEW&quot; |
| SELLER_REPLIED | &quot;SELLER_REPLIED&quot; |
| BUYER_REPLIED | &quot;BUYER_REPLIED&quot; |
| ALLEGRO_ADVISOR_REPLIED | &quot;ALLEGRO_ADVISOR_REPLIED&quot; |



