

# ReturnPolicyAddress

The return address of the policy. Can be null if availability range is 'DISABLED'.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | **String** | Company or person name. Length is dependent on specified &#39;countryCode&#39; - for CZ and SK length is equal to 50 characters, for other countries - 200. |  |
|**street** | **String** | Street name. Length is dependent on specified &#39;countryCode&#39; - for PL, CZ and SK length is equal to 35 characters, for other countries - 200. |  |
|**postCode** | **String** | Post code format is dependent on &#39;countryCode&#39; - PL&#x3D;&#39;XX-XXX&#39;, CZ&#x3D;&#39;XXX XX&#39;, SK&#x3D;&#39;XXX XX&#39; for other countries format is less restrictive - 16 characters alphanumeric with &#39; &#39;(space) and &#39;-&#39; allowed. |  |
|**city** | **String** | City name. Length is dependent on specified &#39;countryCode&#39; - for PL, CZ and SK length is equal to 30 characters, for other countries - 200. |  |
|**countryCode** | **String** | Country code. |  |



