

# AlleDiscountGetWithdrawCommandResponseOutput

Withdraw offer command output data.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**status** | [**StatusEnum**](#StatusEnum) | Status field possible values:   - NEW - command processing has not started   - IN_PROGRESS - command is being processed   - FAILED - processing of the command failed. Offer will not participate in AlleDiscount.   - SUCCESSFUL - processing of the command was successful. New participation was created. To make sure that the offer is participating in AlleDiscount, request the participation status. |  [optional] |
|**createdAt** | **OffsetDateTime** | Command creation date. ISO 8601 format. |  [optional] |
|**updatedAt** | **OffsetDateTime** | Command update date. ISO 8601 format. |  [optional] |
|**withdrawnOfferParticipation** | [**AlleDiscountGetWithdrawCommandResponseOutputWithdrawnOfferParticipation**](AlleDiscountGetWithdrawCommandResponseOutputWithdrawnOfferParticipation.md) |  |  [optional] |
|**errors** | [**List&lt;ErrorsHolder&gt;**](ErrorsHolder.md) |  |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| NEW | &quot;NEW&quot; |
| IN_PROGRESS | &quot;IN_PROGRESS&quot; |
| SUCCESSFUL | &quot;SUCCESSFUL&quot; |
| FAILED | &quot;FAILED&quot; |



