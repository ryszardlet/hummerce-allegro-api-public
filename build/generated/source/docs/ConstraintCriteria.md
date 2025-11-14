

# ConstraintCriteria


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**country** | **String** |  |  [optional] |
|**type** | [**TypeEnum**](#TypeEnum) | Constraint type. COUNTRY_SAME_QUANTITY is used by additional services that are realised before shipping (e.g. GIFT_WRAP), while COUNTRY_DELIVERY_SAME_QUANTITY is for additional services that are realised in delivery (e.g. CARRY_IN). |  [optional] |
|**deliveryMethods** | [**List&lt;JustId&gt;**](JustId.md) | This is used by additional services that are realised in transport (e.g. CARRY_IN), and this field exists together with COUNTRY_DELIVERY_SAME_QUANTITY constraint type. It describes which delivery methods can realise particular service. |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| SAME_QUANTITY | &quot;COUNTRY_SAME_QUANTITY&quot; |
| DELIVERY_SAME_QUANTITY | &quot;COUNTRY_DELIVERY_SAME_QUANTITY&quot; |



