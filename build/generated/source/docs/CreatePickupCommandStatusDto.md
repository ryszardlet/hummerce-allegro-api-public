

# CreatePickupCommandStatusDto


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**commandId** | **String** | Command UUID |  [optional] |
|**status** | [**StatusEnum**](#StatusEnum) |  |  [optional] |
|**errors** | [**List&lt;Error400&gt;**](Error400.md) | List of errors. Available only, if operation finished with ERROR. |  [optional] |
|**pickupId** | **String** | Generated internal pickup ID. Available only, if operation finished with SUCCESS. |  [optional] |
|**carrierPickupId** | **String** | Generated Carrier Pickup ID. Available only, if operation finished with SUCCESS. |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| IN_PROGRESS | &quot;IN_PROGRESS&quot; |
| SUCCESS | &quot;SUCCESS&quot; |
| ERROR | &quot;ERROR&quot; |



