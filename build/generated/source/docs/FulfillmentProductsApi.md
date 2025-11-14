# FulfillmentProductsApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getAvailableProducts**](FulfillmentProductsApi.md#getAvailableProducts) | **GET** /fulfillment/available-products | Get list of available products |



## getAvailableProducts

> AvailableProductsList getAvailableProducts(acceptLanguage, offset, limit)

Get list of available products

Use this resource to get a list of products that can be added to Advance Ship Notice. The list contains products for which the seller has created offers and is ordered by product&#39;s name. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#sprawdz-dostepne-produkty-do-awizacji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#check-available-products-for-asn\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.FulfillmentProductsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        FulfillmentProductsApi apiInstance = new FulfillmentProductsApi(defaultClient);
        String acceptLanguage = "en-US"; // String | Expected language of product name translation.
        Integer offset = 0; // Integer | The offset of elements in the response.
        Integer limit = 50; // Integer | Maximum number of elements in response.
        try {
            AvailableProductsList result = apiInstance.getAvailableProducts(acceptLanguage, offset, limit);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling FulfillmentProductsApi#getAvailableProducts");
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
| **acceptLanguage** | **String**| Expected language of product name translation. | [optional] [default to en-US] [enum: en-US, pl-PL, uk-UA] |
| **offset** | **Integer**| The offset of elements in the response. | [optional] [default to 0] |
| **limit** | **Integer**| Maximum number of elements in response. | [optional] [default to 50] |

### Return type

[**AvailableProductsList**](AvailableProductsList.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json, application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Returns list of products that can be added to Advance Ship Notice. |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **422** | Invalid request parameters. |  -  |

