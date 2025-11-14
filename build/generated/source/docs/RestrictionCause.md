

# RestrictionCause


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | [**NameEnum**](#NameEnum) | Type of return policy restrictions. Required if range of policy is set to RESTRICTED or DISABLED, otherwise must be empty. Selected restriction depends on the chosen range of policy. Values &#39;ALCOHOL&#39;, &#39;FULLY_IMPLEMENTED_SERVICE&#39; and &#39;BOOKED_SERVICE&#39; are deprecated and should no longer be used. Read more info [PL](https://developer.allegro.pl/tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-zarzadzac-warunkami-zwrotow) / [EN](https://developer.allegro.pl/tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-manage-return-policies). |  [optional] |
|**description** | **String** |  |  [optional] |



## Enum: NameEnum

| Name | Value |
|---- | -----|
| SEALED_MEDIA | &quot;SEALED_MEDIA&quot; |
| SEALED_ITEM_NO_RETURN_DUE_HEALTH_OR_HYGIENE | &quot;SEALED_ITEM_NO_RETURN_DUE_HEALTH_OR_HYGIENE&quot; |
| CUSTOM_ITEM | &quot;CUSTOM_ITEM&quot; |
| SHORT_SHELF_LIFE | &quot;SHORT_SHELF_LIFE&quot; |
| INSEPARABLY_LINKED | &quot;INSEPARABLY_LINKED&quot; |
| PRESS | &quot;PRESS&quot; |
| MEDICINAL_PRODUCT | &quot;MEDICINAL_PRODUCT&quot; |
| NOT_RECORDED_DIGITAL_CONTENT | &quot;NOT_RECORDED_DIGITAL_CONTENT&quot; |
| VALUE_DEPENDENT_ON_FINANCIAL_MARKET | &quot;VALUE_DEPENDENT_ON_FINANCIAL_MARKET&quot; |
| ALCOHOL | &quot;ALCOHOL&quot; |
| FULLY_IMPLEMENTED_SERVICE | &quot;FULLY_IMPLEMENTED_SERVICE&quot; |
| BOOKED_SERVICE | &quot;BOOKED_SERVICE&quot; |



