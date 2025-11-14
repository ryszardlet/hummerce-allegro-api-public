

# AutomaticPricingRuleResponse


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Identifier of a automatic pricing rule. |  |
|**type** | **AutomaticPricingRuleType** |  |  |
|**name** | **String** | The rule name. Default rule names are automatically translated based on the value provided in the the \&quot;Accept-Language\&quot; header. |  |
|**_default** | **Boolean** | Indicates whether a rule is default (true) or created by merchant (false). |  |
|**updatedAt** | **OffsetDateTime** | The date the rule was last modified in ISO 8601 format. |  |
|**_configuration** | [**AutomaticPricingRuleConfiguration**](AutomaticPricingRuleConfiguration.md) |  |  [optional] |



