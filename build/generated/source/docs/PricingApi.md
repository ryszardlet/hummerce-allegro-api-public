# PricingApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**calculateFeePreviewUsingPOST**](PricingApi.md#calculateFeePreviewUsingPOST) | **POST** /pricing/offer-fee-preview | Calculate fee and commission for an offer |
| [**offerQuotesPublicUsingGET**](PricingApi.md#offerQuotesPublicUsingGET) | **GET** /pricing/offer-quotes | Get the user&#39;s current offer quotes |



## calculateFeePreviewUsingPOST

> FeePreviewResponse calculateFeePreviewUsingPOST(publicOfferPreviewRequest)

Calculate fee and commission for an offer

Provides information about fee and commission for an offer. This resource is limited to 25 requests per second for a single user. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-sprawdzic-oplaty-nn9DOL5PASX#kalkulator-oplat\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-check-the-fees-3An6Wame3Um#fee-calculator\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.PricingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        PricingApi apiInstance = new PricingApi(defaultClient);
        PublicOfferPreviewRequest publicOfferPreviewRequest = new PublicOfferPreviewRequest(); // PublicOfferPreviewRequest | 
        try {
            FeePreviewResponse result = apiInstance.calculateFeePreviewUsingPOST(publicOfferPreviewRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PricingApi#calculateFeePreviewUsingPOST");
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
| **publicOfferPreviewRequest** | [**PublicOfferPreviewRequest**](PublicOfferPreviewRequest.md)|  | |

### Return type

[**FeePreviewResponse**](FeePreviewResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Fee calculated successfully. |  -  |
| **400** | Bad request |  -  |
| **401** | Unauthorized |  -  |
| **422** | Unprocessable Entity |  -  |


## offerQuotesPublicUsingGET

> OfferQuotesDto offerQuotesPublicUsingGET(offerId)

Get the user&#39;s current offer quotes

This endpoint returns current offer quotes (listing and promo fees) cycles for authenticated user and list of offers. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-sprawdzic-oplaty-nn9DOL5PASX#data-naliczenia-kolejnej-oplaty\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-check-the-fees-3An6Wame3Um#check-when-a-fee-is-charged\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.PricingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        PricingApi apiInstance = new PricingApi(defaultClient);
        List<String> offerId = Arrays.asList(); // List<String> | List of offer Ids, maximum 20 values.
        try {
            OfferQuotesDto result = apiInstance.offerQuotesPublicUsingGET(offerId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PricingApi#offerQuotesPublicUsingGET");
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
| **offerId** | [**List&lt;String&gt;**](String.md)| List of offer Ids, maximum 20 values. | |

### Return type

[**OfferQuotesDto**](OfferQuotesDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Returns current offer quotes |  -  |
| **400** | Invalid request. |  -  |
| **401** | Full authentication is required to access this resource |  -  |
| **403** | Forbidden |  -  |
| **503** | Service is currently unavailable. Please try again later. |  -  |

