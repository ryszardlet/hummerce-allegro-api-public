# ConversionsApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getCpsConversions**](ConversionsApi.md#getCpsConversions) | **GET** /affiliate/conversions/cps | [BETA] List CPS conversions |



## getCpsConversions

> CpsConversionResponse getCpsConversions(orderCreatedAtGte, orderCreatedAtLte, lastModifiedAtGte, lastModifiedAtLte, status, offset, limit, includePublisherUrlParameters)

[BETA] List CPS conversions

Use this resource to find your CPS (Cost Per Sale) conversions for specific filters. The response contains a list of CPS conversions that correspond with the specified parameters. Read more: &lt;a href&#x3D;\&quot;../../tutorials/afiliacja-0A1bPnwVwUq#jak-pobrac-informacje-o-konwersji-cps\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/affiliation-8do60yLKPIq#how-to-retrieve-cps-conversion-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ConversionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ConversionsApi apiInstance = new ConversionsApi(defaultClient);
        String orderCreatedAtGte = "orderCreatedAtGte_example"; // String | The minimum date and time of order creation in ISO 8601 format.
        String orderCreatedAtLte = "orderCreatedAtLte_example"; // String | The maximum date and time of order creation in ISO 8601 format.
        String lastModifiedAtGte = "lastModifiedAtGte_example"; // String | The minimum date and time of the latest conversion modification in ISO 8601 format.
        String lastModifiedAtLte = "lastModifiedAtLte_example"; // String | The maximum date and time of the latest conversion modification in ISO 8601 format.
        String status = "status_example"; // String | Conversion status. The allowed values are:   * CREATED   * REJECTED   * CONFIRMED.
        Integer offset = 0; // Integer | The offset of elements in the response.
        Integer limit = 1000; // Integer | Maximum number of elements in response.
        Map<String, String> includePublisherUrlParameters = new HashMap(); // Map<String, String> | Comma-separated keys of the ‘publisherUrlParameters’ map which will be included in the response. By default the map is empty.
        try {
            CpsConversionResponse result = apiInstance.getCpsConversions(orderCreatedAtGte, orderCreatedAtLte, lastModifiedAtGte, lastModifiedAtLte, status, offset, limit, includePublisherUrlParameters);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ConversionsApi#getCpsConversions");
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
| **orderCreatedAtGte** | **String**| The minimum date and time of order creation in ISO 8601 format. | [optional] |
| **orderCreatedAtLte** | **String**| The maximum date and time of order creation in ISO 8601 format. | [optional] |
| **lastModifiedAtGte** | **String**| The minimum date and time of the latest conversion modification in ISO 8601 format. | [optional] |
| **lastModifiedAtLte** | **String**| The maximum date and time of the latest conversion modification in ISO 8601 format. | [optional] |
| **status** | **String**| Conversion status. The allowed values are:   * CREATED   * REJECTED   * CONFIRMED. | [optional] |
| **offset** | **Integer**| The offset of elements in the response. | [optional] [default to 0] |
| **limit** | **Integer**| Maximum number of elements in response. | [optional] [default to 1000] |
| **includePublisherUrlParameters** | [**Map&lt;String, String&gt;**](String.md)| Comma-separated keys of the ‘publisherUrlParameters’ map which will be included in the response. By default the map is empty. | [optional] |

### Return type

[**CpsConversionResponse**](CpsConversionResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.beta.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Returns the list of CPS conversions associated with a logged-in user and matched with query parameters. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **422** | Invalid request parameters. |  -  |

