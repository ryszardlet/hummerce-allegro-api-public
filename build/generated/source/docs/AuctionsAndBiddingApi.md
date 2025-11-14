# AuctionsAndBiddingApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getBid**](AuctionsAndBiddingApi.md#getBid) | **GET** /bidding/offers/{offerId}/bid | Get current user&#39;s bid information |
| [**placeBid**](AuctionsAndBiddingApi.md#placeBid) | **PUT** /bidding/offers/{offerId}/bid | Place a bid in an auction |



## getBid

> MyBidResponse getBid(offerId)

Get current user&#39;s bid information

Get current user&#39;s bid information. Read more: &lt;a href&#x3D;\&quot;../../news/nowe-zasoby-zloz-oferte-kupna-w-licytacji-q018m02vDT1\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resources-place-a-bid-in-an-auction-rjWwEj1e7sG\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AuctionsAndBiddingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AuctionsAndBiddingApi apiInstance = new AuctionsAndBiddingApi(defaultClient);
        String offerId = "offerId_example"; // String | The offer ID.
        try {
            MyBidResponse result = apiInstance.getBid(offerId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AuctionsAndBiddingApi#getBid");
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
| **offerId** | **String**| The offer ID. | |

### Return type

[**MyBidResponse**](MyBidResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Bid information succesfully found. |  -  |
| **404** | Auction not found or user did not bid in the auction. |  -  |


## placeBid

> MyBidResponse placeBid(offerId, bidRequest)

Place a bid in an auction

Place a bid in an auction. Read more: &lt;a href&#x3D;\&quot;../../news/nowe-zasoby-zloz-oferte-kupna-w-licytacji-q018m02vDT1\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resources-place-a-bid-in-an-auction-rjWwEj1e7sG\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AuctionsAndBiddingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AuctionsAndBiddingApi apiInstance = new AuctionsAndBiddingApi(defaultClient);
        String offerId = "offerId_example"; // String | The offer ID.
        BidRequest bidRequest = new BidRequest(); // BidRequest | 
        try {
            MyBidResponse result = apiInstance.placeBid(offerId, bidRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AuctionsAndBiddingApi#placeBid");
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
| **offerId** | **String**| The offer ID. | |
| **bidRequest** | [**BidRequest**](BidRequest.md)|  | [optional] |

### Return type

[**MyBidResponse**](MyBidResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Bid succesfully placed |  -  |
| **400** | Bad request. |  -  |
| **401** | Unauthorized |  -  |
| **404** | Auction not found. |  -  |
| **422** | If bidding was not allowed (see message for explanation). |  -  |

