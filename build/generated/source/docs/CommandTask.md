

# CommandTask

Status of single command task.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**field** | **String** | Modified field as JSON path. |  [optional] |
|**message** | **String** | General fail reason. You should check the errors structure to get more detailed information of the encountered errors. |  [optional] |
|**offer** | [**OfferId**](OfferId.md) |  |  [optional] |
|**status** | **String** | Available statuses: NEW, SUCCESS, FAIL |  [optional] |
|**errors** | [**List&lt;Error&gt;**](Error.md) | The list of error objects explaining the problems with command processing for the given offer. |  [optional] |



