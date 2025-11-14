

# AllegroPickupDropOffPoint

Allegro pickup drop off point.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Point id. You can use it in Ship with Allegro. |  |
|**name** | **String** | Point name. |  |
|**type** | [**TypeEnum**](#TypeEnum) | Point type. |  |
|**services** | [**List&lt;AllegroPickupDropOffPointServicesInner&gt;**](AllegroPickupDropOffPointServicesInner.md) | Point services. |  |
|**restrictions** | [**List&lt;AllegroPickupDropOffPointRestrictionsInner&gt;**](AllegroPickupDropOffPointRestrictionsInner.md) | Point restrictions. |  |
|**description** | **String** | Point description |  [optional] |
|**payments** | [**List&lt;AllegroPickupDropOffPointPaymentsInner&gt;**](AllegroPickupDropOffPointPaymentsInner.md) | Point payment type. |  |
|**address** | [**AllegroPickupDropOffPointAddress**](AllegroPickupDropOffPointAddress.md) |  |  |
|**opening** | [**List&lt;AllegroPickupDropOffPointOpeningInner&gt;**](AllegroPickupDropOffPointOpeningInner.md) | Point working hours information. |  |
|**carriers** | **List&lt;AllegroCarrier&gt;** | List of carriers that can drop off/pick up packages from point. |  |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| PUDO | &quot;PUDO&quot; |
| APM | &quot;APM&quot; |



