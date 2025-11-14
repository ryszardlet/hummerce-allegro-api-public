

# BillingEntryTax

Tax rate applied to the returned billing entry. Optional field percentage is present if the returned billing entry is subject to tax. In this case, annotation is not returned. Optional field annotation is present if the returned billing entry is exempt from tax or tax is not applicable; the possible value is \"OUT_OF_SCOPE\". In this case, percentage is not returned.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**percentage** | **String** | Optional tax rate shown as a number in the range 0-100. |  [optional] |
|**annotation** | **String** | Optional annotation explaining the tax rate. |  [optional] |



