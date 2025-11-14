

# ShippingRateMaxPackageWeight

Maximum weight of a package for the given delivery method (allowed only for methods with shippingRatesConstraints.maxPackageWeight.supported set to true in the delivery-methods resource). If not set, only maxQuantityPerPackage will be used to calculate the number of packages. Please note that the weight value must be the same for both related delivery methods, i.e. with `IN_ADVANCE` and `CASH_ON_DELIVERY` payment policy if both methods are in the shipping rates set.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**value** | **String** | Weight value with an accuracy of three decimal places. |  [optional] |
|**unit** | **String** | Weight unit. Currently only &#x60;KILOGRAM&#x60; is supported. |  [optional] |



