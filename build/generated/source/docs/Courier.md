

# Courier

Represents courier details of shipping.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Supported courier ids are ALLEGRO, DB_SCHENKER, DHL, DPD, DPD_SK, INPOST, ORLEN, POCZTA_POLSKA, SUUS, UPS. If requested courier is not supported then use OTHER value and provide courier name in name field. |  [optional] |
|**name** | **String** | Courier name to be provided only if id is OTHER, otherwise it&#39;s ignored. |  [optional] |
|**trackingNumbers** | **List&lt;String&gt;** | List of tracking numbers. |  [optional] |



