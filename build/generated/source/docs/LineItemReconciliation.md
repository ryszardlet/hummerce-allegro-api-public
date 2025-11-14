

# LineItemReconciliation


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**value** | [**Price**](Price.md) |  |  [optional] |
|**type** | [**TypeEnum**](#TypeEnum) | Reconciliation type used in the Allegro Prices program, in which the offer is included. The following values are possible: * &#x60;BILLING&#x60; - a reconciliation value is counted as a new entry in the billing * &#x60;WALLET&#x60; - a reconciliation value is added to the checkout form payment  |  [optional] |
|**quantity** | **Integer** | Quantity of reconciled items |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| BILLING | &quot;BILLING&quot; |
| WALLET | &quot;WALLET&quot; |



