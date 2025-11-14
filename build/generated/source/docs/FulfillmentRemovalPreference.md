

# FulfillmentRemovalPreference

Represents seller preference how to handle goods that should be removed from 1F warehouse.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**operation** | [**OperationEnum**](#OperationEnum) | Preference what kind of operation to execute on undesirable items WITHDRAWAL/DISPOSAL (required). |  |
|**address** | [**FulfillmentWithdrawalAddress**](FulfillmentWithdrawalAddress.md) |  |  [optional] |



## Enum: OperationEnum

| Name | Value |
|---- | -----|
| WITHDRAWAL | &quot;WITHDRAWAL&quot; |
| DISPOSAL | &quot;DISPOSAL&quot; |



