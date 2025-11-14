

# Location

for offer with a delivery method it is a parcel dispatch location. For offers with personal pick-up it is a pick-up location, additionally we recommend to use points of service (<a href=\"../../documentation/#tag/Points-of-service\" target=\"_blank\">https://developer.allegro.pl/documentation/#tag/Points-of-service</a>)

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**city** | **String** |  |  [optional] |
|**countryCode** | **String** | The 2-letter country code as defined in ISO 3166. |  [optional] |
|**postCode** | **String** | The format of post code depends on &#39;countryCode&#39;. For countryCode equal to &#39;PL&#39;, the expected format is &#39;XX-XXX&#39;, for other countries format is less restrictive - 12 characters or less are expected. |  [optional] |
|**province** | **String** | This field is mandatory if countryCode is set to \&quot;PL\&quot;, for other values, currently, it is ignored. For countryCode equalling \&quot;PL\&quot;, this field must be set to one of the following: DOLNOSLASKIE, KUJAWSKO_POMORSKIE, LUBELSKIE, LUBUSKIE, LODZKIE, MALOPOLSKIE, MAZOWIECKIE, OPOLSKIE, PODKARPACKIE, PODLASKIE, POMORSKIE, SLASKIE, SWIETOKRZYSKIE, WARMINSKO_MAZURSKIE, WIELKOPOLSKIE, ZACHODNIOPOMORSKIE. |  [optional] |



