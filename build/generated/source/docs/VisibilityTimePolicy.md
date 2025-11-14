

# VisibilityTimePolicy

Time period when the campaign is visible in <a href=\"https://allegro.pl/moje-allegro/sprzedaz/moje-oferty\" target=\"_blank\">My Allegro</a> and <a href=\"https://ms.allegro.pl/seller-offers/\" target=\"_blank\">Sales Manager (Menedżer sprzedaży)</a> (it is not equal to the time period when badges are displayed on the list of offers or on the offer page).

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**from** | **String** | Provided in [ISO 8601 format](https://en.wikipedia.org/wiki/ISO_8601). |  [optional] |
|**to** | **String** | Provided in [ISO 8601 format](https://en.wikipedia.org/wiki/ISO_8601). |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| ALWAYS | &quot;ALWAYS&quot; |
| SINCE | &quot;SINCE&quot; |
| WITHIN | &quot;WITHIN&quot; |
| UNTIL | &quot;UNTIL&quot; |
| NEVER | &quot;NEVER&quot; |



