

# ShippingExtended

Represents information about package shipment. Constraints:   * for method OWN_TRANSPORT: truckLicencePlate, estimatedTimeOfArrival and countryCode are required.   * for method COURIER_BY_SELLER: courier, estimatedTimeOfArrival and countryCode are required.   * for method THIRD_PARTY_DELIVERY: thirdParty, estimatedTimeOfArrival and countryCode are required.   * for method ALREADY_IN_WAREHOUSE: estimatedTimeOfArrival and countryCode are required.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**method** | **String** | The delivery method of the Advance Ship Notice. Not required when Advance Ship Notice in DRAFT status |  |



