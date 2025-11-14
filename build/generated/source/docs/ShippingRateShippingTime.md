

# ShippingRateShippingTime

Custom shipping time for the given delivery method (allowed only for methods with shippingRatesConstraints.shippingTime.customizable set to true in the delivery-methods resource). If not set the default shipping time specified in the delivery-methods resource is used.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**from** | **String** | ISO 8601 duration format, e.g. P3D for 3 days |  [optional] |
|**to** | **String** | ISO 8601 duration format, e.g. P3D for 3 days |  [optional] |



