

# SmartSellerClassificationReportConditionsInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**code** | **String** | Technical condition name |  [optional] |
|**name** | **String** | Condition name |  [optional] |
|**description** | **String** | Brief condition description, might contain useful instructions to help making that particular condition pass |  [optional] |
|**value** | **BigDecimal** | Value of related user attribute that this condition tests. Has to be greater that threshold if present. |  [optional] |
|**threshold** | **BigDecimal** | Minimum required &#x60;value&#x60; of related user attribute. |  [optional] |
|**fulfilled** | **Boolean** | Indicates whether this condition is met |  [optional] |
|**required** | **Boolean** | Indicates whether this condition is required to obtain Smart! status. Please note that certain conditions may be required (or not) based on result of checking other conditions. |  [optional] |



