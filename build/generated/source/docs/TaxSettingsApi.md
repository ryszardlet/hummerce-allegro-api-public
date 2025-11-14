# TaxSettingsApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getTaxSettingsForCategory**](TaxSettingsApi.md#getTaxSettingsForCategory) | **GET** /sale/tax-settings | Get all tax settings for category |



## getTaxSettingsForCategory

> CategoryTaxSettings getTaxSettingsForCategory(categoryId, countryCode)

Get all tax settings for category

Use this resource to receive tax settings for given category. Based on received settings you may set VAT tax settings for your offers. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#opcje-faktury-i-stawki-vat\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#invoice-and-vat-settings\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.TaxSettingsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        TaxSettingsApi apiInstance = new TaxSettingsApi(defaultClient);
        String categoryId = "316194"; // String | An identifier of a category for which all available tax settings will be returned.
        List<String> countryCode = Arrays.asList(); // List<String> | Country code for which tax settings will be returned. If not provided settings for all countries will be returned.
        try {
            CategoryTaxSettings result = apiInstance.getTaxSettingsForCategory(categoryId, countryCode);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling TaxSettingsApi#getTaxSettingsForCategory");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **categoryId** | **String**| An identifier of a category for which all available tax settings will be returned. | |
| **countryCode** | [**List&lt;String&gt;**](String.md)| Country code for which tax settings will be returned. If not provided settings for all countries will be returned. | [optional] [enum: PL, CZ, SK, HU] |

### Return type

[**CategoryTaxSettings**](CategoryTaxSettings.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json, application/vnd.allegro.beta.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Tax settings for given category returned successfully |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **406** | Not Acceptable |  -  |

