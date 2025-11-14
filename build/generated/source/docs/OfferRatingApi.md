# OfferRatingApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**offerRatingGET**](OfferRatingApi.md#offerRatingGET) | **GET** /sale/offers/{offerId}/rating | Get offer rating |



## offerRatingGET

> OfferRating offerRatingGET(offerId)

Get offer rating

Use this resource to get offer rating. Read more: &lt;a href&#x3D;\&quot;../../news/nowy-zasob-do-pobrania-oceny-produktu-q018mmPe0H7\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resource-to-retrieve-product-rating-q018mmPrWUX\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferRatingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferRatingApi apiInstance = new OfferRatingApi(defaultClient);
        String offerId = "9991337999"; // String | Offer identifier.
        try {
            OfferRating result = apiInstance.offerRatingGET(offerId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferRatingApi#offerRatingGET");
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
| **offerId** | **String**| Offer identifier. | |

### Return type

[**OfferRating**](OfferRating.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK. |  -  |
| **403** | Offer access denied. |  -  |
| **404** | Offer not found. |  -  |
| **401** | Unauthorized action. |  -  |

