

# HandlingUnit

Represents information about handling unit.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**unitType** | **String** | The unit type of Advance Ship Notice. Available values - BOX, PALLET, CONTAINER. |  [optional] |
|**amount** | **BigDecimal** | Amount of unit type. Not required when ASN status is DRAFT. When unit type is BOX or PALLET then it means how many handling units will be sent. When unit type is CONTAINER then it means how many handling units inside a container will be sent. |  [optional] |
|**labelsType** | **String** | Not required when ASN status is DRAFT. Available values - ONE_FULFILMENT, NONE. When unit type is CONTAINER labelsType can not be set to ONE_FULFILMENT. |  [optional] |



