

# CheckoutFormDeliveryTimeGuaranteed

Guaranteed date when first delivery attempt takes place. This is always filled for Allegro One Courier delivery method. This field is deprecated in favor of `delivery.time.from` and `delivery.time.to`.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**from** | **OffsetDateTime** | ISO date when the earliest delivery attempt can take place. |  [optional] |
|**to** | **OffsetDateTime** | ISO date when the latest delivery attempt can take place. |  [optional] |



