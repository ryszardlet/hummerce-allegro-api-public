

# ClaimStatusChangeRequest

Request to change status of a claim

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**status** | [**StatusEnum**](#StatusEnum) |  |  |
|**message** | **String** |  |  |
|**partialRefund** | [**Price**](Price.md) |  |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| ACCEPTED_REPAIR | &quot;ACCEPTED_REPAIR&quot; |
| ACCEPTED_REFUND | &quot;ACCEPTED_REFUND&quot; |
| ACCEPTED_EXCHANGE | &quot;ACCEPTED_EXCHANGE&quot; |
| ACCEPTED_PARTIAL_REFUND | &quot;ACCEPTED_PARTIAL_REFUND&quot; |
| REJECTED_ADDITIONAL_REQUIREMENTS_NOT_COMPLETED | &quot;REJECTED_ADDITIONAL_REQUIREMENTS_NOT_COMPLETED&quot; |
| REJECTED_PRODUCT_NOT_RETURNED | &quot;REJECTED_PRODUCT_NOT_RETURNED&quot; |
| REJECTED_PRODUCT_DAMAGED_BY_USER | &quot;REJECTED_PRODUCT_DAMAGED_BY_USER&quot; |
| REJECTED_PRODUCT_CONFORMS_TO_CONTRACT | &quot;REJECTED_PRODUCT_CONFORMS_TO_CONTRACT&quot; |
| REJECTED_MINOR_DEFECT | &quot;REJECTED_MINOR_DEFECT&quot; |
| REJECTED_OTHER | &quot;REJECTED_OTHER&quot; |



