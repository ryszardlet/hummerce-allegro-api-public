

# SmartOfferClassificationReportConditionsInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**code** | **String** | Technical condition name |  [optional] |
|**name** | **String** | Condition name |  [optional] |
|**description** | **String** | Brief condition description, might contain useful instructions to help making that particular condition pass |  [optional] |
|**fulfilled** | **Boolean** | Indicates whether this condition is met |  [optional] |
|**passedDeliveryMethods** | [**List&lt;DeliveryMethodId&gt;**](DeliveryMethodId.md) | Set of delivery methods that meet this condition. May be null if the condition does not apply to delivery methods. |  [optional] |
|**failedDeliveryMethods** | [**List&lt;DeliveryMethodId&gt;**](DeliveryMethodId.md) | Set of delivery methods that fail to meet this condition. May be null if the condition does not apply to delivery methods. |  [optional] |



