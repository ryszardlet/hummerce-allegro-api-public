# BillingApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getBillingEntries**](BillingApi.md#getBillingEntries) | **GET** /billing/billing-entries | Get a list of billing entries |
| [**getBillingTypes**](BillingApi.md#getBillingTypes) | **GET** /billing/billing-types | Get a list of billing types |



## getBillingEntries

> BillingEntries getBillingEntries(marketplaceId, occurredAtGte, occurredAtLte, typeId, offerId, orderId, limit, offset)

Get a list of billing entries

The billing entries are sorted in a descending order (newest first) by date on which they occurred. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-sprawdzic-oplaty-nn9DOL5PASX#historia-operacji-billingowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-check-the-fees-3An6Wame3Um#billing-operations\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.BillingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        BillingApi apiInstance = new BillingApi(defaultClient);
        String marketplaceId = "allegro-pl"; // String | The marketplace ID where operation was made. By default the marketplace ID where the user is registered. **Note:** Business marketplace is not a separate user's billing and defaults back to the main marketplace for given country.
        OffsetDateTime occurredAtGte = OffsetDateTime.parse("2019-05-08T09:45:32.818Z"); // OffsetDateTime | Date from which billing entries are filtered. If occurredAt.lte is also set, occurredAt.gte cannot be later.
        OffsetDateTime occurredAtLte = OffsetDateTime.parse("2019-05-08T09:45:32.818Z"); // OffsetDateTime | Date to which billing entries are filtered. If occurredAt.gte is also set, occurredAt.lte cannot be earlier.
        List<String> typeId = Arrays.asList(); // List<String> | List of billing types by which billing entries are filtered.
        String offerId = "12345"; // String | Offer ID by which billing entries are filtered.
        UUID orderId = UUID.fromString("29738e61-7f6a-11e8-ac45-09db60ede9d6"); // UUID | Order UUID by which billing entries are filtered.
        Integer limit = 100; // Integer | Number of returned operations.
        Integer offset = 0; // Integer | Index of the first returned payment operation from all search results.
        try {
            BillingEntries result = apiInstance.getBillingEntries(marketplaceId, occurredAtGte, occurredAtLte, typeId, offerId, orderId, limit, offset);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BillingApi#getBillingEntries");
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
| **marketplaceId** | **String**| The marketplace ID where operation was made. By default the marketplace ID where the user is registered. **Note:** Business marketplace is not a separate user&#39;s billing and defaults back to the main marketplace for given country. | [optional] |
| **occurredAtGte** | **OffsetDateTime**| Date from which billing entries are filtered. If occurredAt.lte is also set, occurredAt.gte cannot be later. | [optional] |
| **occurredAtLte** | **OffsetDateTime**| Date to which billing entries are filtered. If occurredAt.gte is also set, occurredAt.lte cannot be earlier. | [optional] |
| **typeId** | [**List&lt;String&gt;**](String.md)| List of billing types by which billing entries are filtered. | [optional] |
| **offerId** | **String**| Offer ID by which billing entries are filtered. | [optional] |
| **orderId** | **UUID**| Order UUID by which billing entries are filtered. | [optional] |
| **limit** | **Integer**| Number of returned operations. | [optional] [default to 100] |
| **offset** | **Integer**| Index of the first returned payment operation from all search results. | [optional] [default to 0] |

### Return type

[**BillingEntries**](BillingEntries.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | List of billing entries returned successfully. |  -  |
| **401** | Unauthorized |  -  |
| **406** | Not Acceptable |  -  |
| **422** | Unprocessable Entity |  -  |


## getBillingTypes

> List&lt;BillingType&gt; getBillingTypes(acceptLanguage)

Get a list of billing types

List of all billing types. Type names are localized according to \&quot;Accept-Language\&quot; header. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-sprawdzic-oplaty-nn9DOL5PASX#historia-operacji-billingowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-check-the-fees-3An6Wame3Um#billing-operations\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.BillingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        // Configure OAuth2 access token for authorization: bearer-token-for-application
        OAuth bearer-token-for-application = (OAuth) defaultClient.getAuthentication("bearer-token-for-application");
        bearer-token-for-application.setAccessToken("YOUR ACCESS TOKEN");

        BillingApi apiInstance = new BillingApi(defaultClient);
        String acceptLanguage = "pl-PL"; // String | Expected language of name translations.
        try {
            List<BillingType> result = apiInstance.getBillingTypes(acceptLanguage);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BillingApi#getBillingTypes");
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
| **acceptLanguage** | **String**| Expected language of name translations. | [optional] |

### Return type

[**List&lt;BillingType&gt;**](BillingType.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user), [bearer-token-for-application](../README.md#bearer-token-for-application)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | List of billing types returned successfully. |  -  |
| **401** | Unauthorized |  -  |

