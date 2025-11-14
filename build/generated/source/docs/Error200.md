

# Error200


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**code** | **String** | The error code. You can use this code when contacting us about any problems with our systems. |  [optional] |
|**details** | **String** | For some cases, this field provides more details regarding the error. This field can not be null. |  [optional] |
|**message** | **String** | A message directed to the developer of the program. This message give you some more technical details on what exactly has happened. |  [optional] |
|**path** | **String** | This field will point to a specific field in object if the error is connected to a problem with such specific field. This field can be empty |  [optional] |
|**userMessage** | **String** | The message that can be presented directly to your user. It will not contain any technical information. This message is translated based on the value of the &#x60;Accept-Language&#x60; header. By default message in Polish is returned. |  [optional] |



