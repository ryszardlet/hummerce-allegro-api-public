# FulfillmentStockApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getFulfillmentStock**](FulfillmentStockApi.md#getFulfillmentStock) | **GET** /fulfillment/stock | Get available stock |



## getFulfillmentStock

> StockProductList getFulfillmentStock(acceptLanguage, offset, limit, phrase, sort, productId, productAvailability, productStatus, asnStatus, outOfStockInFrom, outOfStockInTo)

Get available stock

Use this resource to get a list of the products belonging to the seller, which are in Allegro Warehouse. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#jak-pobrac-aktualne-stany-magazynowe\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#get-available-stock\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.FulfillmentStockApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        FulfillmentStockApi apiInstance = new FulfillmentStockApi(defaultClient);
        String acceptLanguage = "en-US"; // String | Expected language of product name translation.
        Integer offset = 0; // Integer | The offset of elements in the response. Ignored for text/csv content type.
        Integer limit = 50; // Integer | Maximum number of elements in response. Ignored for text/csv content type.
        String phrase = "phrase_example"; // String | Filtering search results by product name.
        String sort = "available"; // String | Defines how elements are sorted in response. Minus sign can be added to imply descending sort order. Ignored for text/csv content type. Possible values for the \"sort\" parameter:   * -available - sorting by quantity of available products (descending)   * available - sorting by quantity of available products (ascending)   * -unfulfillable - sorting by quantity of unfulfillable products (descending)   * unfulfillable - sorting by quantity of unfulfillable products (ascending)   * -name - sorting by product’s name (descending)   * name - sorting by product’s name (ascending)   * lastWeekSalesAverage - sorting by product last week average sales (ascending)   * -lastWeekSalesAverage - sorting by product last week average sales (descending)   * reserve - sorting by reserve.outOfStockIn field (ascending)   * -reserve - sorting by reserve.outOfStockIn field (descending)   * lastThirtyDaysSalesSum - sorting by product last month sum sales (ascending)   * -lastThirtyDaysSalesSum - sorting by product last month sum sales (descending)   * storageFee - sorting by storage fee (ascending). The order by fee status is: NOT_APPLICABLE, then CHARGED ordered by amountGross ascending.   * -storageFee - sorting by storage fee (descending). The order by fee status is: CHARGED ordered by amountGross descending, then NOT_APPLICABLE.
        UUID productId = UUID.randomUUID(); // UUID | Filtering search results by fulfillment product identifier. Ignored for text/csv content type.
        List<String> productAvailability = Arrays.asList(); // List<String> | Filtering search results by availability.
        String productStatus = "UNFULFILLABLE"; // String | Filtering search results by status.
        String asnStatus = "SUBMITTED"; // String | Filtering search results by ASN status. Following values are allowed: SUBMITTED - Advanced Ship Notice document has been submitted and it contains a particular product. Only the products that have ASN with products on it are returned. NOT_FOUND - Advanced Ship Notice that contains a particular product was not found. It has not been submitted, may be expired, or products have already been delivered to the warehouse. Only the products that don't have related ASN with products on it are returned.
        Integer outOfStockInFrom = 56; // Integer | Filter by products with outOfStockIn greater than or equal.
        Integer outOfStockInTo = 56; // Integer | Filter by products with outOfStockIn less than or equal.
        try {
            StockProductList result = apiInstance.getFulfillmentStock(acceptLanguage, offset, limit, phrase, sort, productId, productAvailability, productStatus, asnStatus, outOfStockInFrom, outOfStockInTo);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling FulfillmentStockApi#getFulfillmentStock");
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
| **offset** | **Integer**| The offset of elements in the response. Ignored for text/csv content type. | [optional] [default to 0] |
| **limit** | **Integer**| Maximum number of elements in response. Ignored for text/csv content type. | [optional] [default to 50] |
| **phrase** | **String**| Filtering search results by product name. | [optional] |
| **sort** | **String**| Defines how elements are sorted in response. Minus sign can be added to imply descending sort order. Ignored for text/csv content type. Possible values for the \&quot;sort\&quot; parameter:   * -available - sorting by quantity of available products (descending)   * available - sorting by quantity of available products (ascending)   * -unfulfillable - sorting by quantity of unfulfillable products (descending)   * unfulfillable - sorting by quantity of unfulfillable products (ascending)   * -name - sorting by product’s name (descending)   * name - sorting by product’s name (ascending)   * lastWeekSalesAverage - sorting by product last week average sales (ascending)   * -lastWeekSalesAverage - sorting by product last week average sales (descending)   * reserve - sorting by reserve.outOfStockIn field (ascending)   * -reserve - sorting by reserve.outOfStockIn field (descending)   * lastThirtyDaysSalesSum - sorting by product last month sum sales (ascending)   * -lastThirtyDaysSalesSum - sorting by product last month sum sales (descending)   * storageFee - sorting by storage fee (ascending). The order by fee status is: NOT_APPLICABLE, then CHARGED ordered by amountGross ascending.   * -storageFee - sorting by storage fee (descending). The order by fee status is: CHARGED ordered by amountGross descending, then NOT_APPLICABLE. | [optional] [default to name] [enum: available, -available, unfulfillable, -unfulfillable, name, -name, lastWeekSalesAverage, -lastWeekSalesAverage, reserve, -reserve, lastThirtyDaysSalesSum, -lastThirtyDaysSalesSum, storageFee, -storageFee] |
| **productId** | **UUID**| Filtering search results by fulfillment product identifier. Ignored for text/csv content type. | [optional] |
| **productAvailability** | [**List&lt;String&gt;**](String.md)| Filtering search results by availability. | [optional] [enum: SUFFICIENT, UNAVAILABLE, LOW] |
| **productStatus** | **String**| Filtering search results by status. | [optional] [enum: UNFULFILLABLE] |
| **asnStatus** | **String**| Filtering search results by ASN status. Following values are allowed: SUBMITTED - Advanced Ship Notice document has been submitted and it contains a particular product. Only the products that have ASN with products on it are returned. NOT_FOUND - Advanced Ship Notice that contains a particular product was not found. It has not been submitted, may be expired, or products have already been delivered to the warehouse. Only the products that don&#39;t have related ASN with products on it are returned. | [optional] [enum: SUBMITTED, NOT_FOUND] |
| **outOfStockInFrom** | **Integer**| Filter by products with outOfStockIn greater than or equal. | [optional] |
| **outOfStockInTo** | **Integer**| Filter by products with outOfStockIn less than or equal. | [optional] |

### Return type

[**StockProductList**](StockProductList.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json, text/csv, application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Returns available stock for the seller. |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **422** | Invalid request parameters. |  -  |

