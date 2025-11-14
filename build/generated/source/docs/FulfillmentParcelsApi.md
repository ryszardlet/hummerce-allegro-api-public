# FulfillmentParcelsApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getFulfillmentOrderParcels**](FulfillmentParcelsApi.md#getFulfillmentOrderParcels) | **GET** /fulfillment/orders/{orderId}/parcels | Get list of shipped parcels |



## getFulfillmentOrderParcels

> FulfillmentOrder getFulfillmentOrderParcels(orderId)

Get list of shipped parcels

Use this resource to get list of parcels and included items for a given order. Items include detailed information such as expiration dates and serial numbers. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#jak-obslugiwac-zamowienia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#how-to-handle-orders\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.FulfillmentParcelsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        FulfillmentParcelsApi apiInstance = new FulfillmentParcelsApi(defaultClient);
        UUID orderId = UUID.randomUUID(); // UUID | The Allegro's platform order identifier.
        try {
            FulfillmentOrder result = apiInstance.getFulfillmentOrderParcels(orderId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling FulfillmentParcelsApi#getFulfillmentOrderParcels");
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
| **orderId** | **UUID**| The Allegro&#39;s platform order identifier. | |

### Return type

[**FulfillmentOrder**](FulfillmentOrder.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Returns list of parcels shipped by warehouse in a given order. |  -  |
| **404** | Not Found |  -  |
| **401** | User not authenticated or token is expired |  -  |

