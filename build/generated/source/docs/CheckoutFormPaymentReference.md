

# CheckoutFormPaymentReference


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **UUID** | Payment id |  |
|**type** | **CheckoutFormPaymentType** |  |  |
|**provider** | **CheckoutFormPaymentProvider** |  |  [optional] |
|**finishedAt** | **OffsetDateTime** | Date when the event occurred |  [optional] |
|**paidAmount** | [**Price**](Price.md) |  |  [optional] |
|**reconciliation** | [**Price**](Price.md) |  |  [optional] |
|**features** | **List&lt;String&gt;** | Payment additional features:  - &#x60;ALLEGRO_PAY&#x60; - The payment was made using Allegro Pay. |  [optional] |



