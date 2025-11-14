

# AutomaticPricingOfferRuleConfigurationPriceRange

Price range. This field is optional.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) | Price range currency type.  * &#x60;BASE_MARKETPLACE_CURRENCY&#x60; - The price must be defined in the same currency as offer base marketplace currency.  * &#x60;MARKETPLACE_CURRENCY&#x60; - The price must be defined in the same currency as marketplace currency. For a base marketplace this is the only accepted value.  |  |
|**minPrice** | [**AutomaticPricingOfferRuleConfigurationPriceRangeMinPrice**](AutomaticPricingOfferRuleConfigurationPriceRangeMinPrice.md) |  |  |
|**maxPrice** | [**AutomaticPricingOfferRuleConfigurationPriceRangeMaxPrice**](AutomaticPricingOfferRuleConfigurationPriceRangeMaxPrice.md) |  |  |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| BASE_MARKETPLACE_CURRENCY | &quot;BASE_MARKETPLACE_CURRENCY&quot; |
| MARKETPLACE_CURRENCY | &quot;MARKETPLACE_CURRENCY&quot; |



