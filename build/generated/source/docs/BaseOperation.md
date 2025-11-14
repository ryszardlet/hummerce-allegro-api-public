

# BaseOperation


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | **String** | Type of the operation. |  |
|**group** | [**GroupEnum**](#GroupEnum) | The group to which the given operation type belongs. |  |
|**wallet** | [**Wallet**](Wallet.md) |  |  |
|**value** | [**OperationValue**](OperationValue.md) |  |  |
|**occurredAt** | **OffsetDateTime** | Date and time of the operation in ISO 8601 format. |  |
|**marketplaceId** | **String** | The marketplace ID where operation was made. Value may be &#x60;null&#x60; for operations not assigned to any marketplace. |  [optional] |



## Enum: GroupEnum

| Name | Value |
|---- | -----|
| INCOME | &quot;INCOME&quot; |
| OUTCOME | &quot;OUTCOME&quot; |
| REFUND | &quot;REFUND&quot; |
| BLOCKADES | &quot;BLOCKADES&quot; |



