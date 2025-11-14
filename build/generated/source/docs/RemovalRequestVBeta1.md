

# RemovalRequestVBeta1

Submitted removal request, null if removal was not requested

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**createdAt** | **String** | Removal request creation datetime in ISO 8601 format |  |
|**message** | **String** | Message containing explanation for removing rating |  |
|**language** | **String** | Language of the message |  [optional] |
|**source** | [**SourceEnum**](#SourceEnum) | Message containing information who requested removing of a rating |  [optional] |



## Enum: SourceEnum

| Name | Value |
|---- | -----|
| SELLER | &quot;SELLER&quot; |
| ADMIN | &quot;ADMIN&quot; |



