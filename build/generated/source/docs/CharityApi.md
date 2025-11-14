# CharityApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**searchFundraisingCampaigns**](CharityApi.md#searchFundraisingCampaigns) | **GET** /charity/fundraising-campaigns | Search fundraising campaigns |



## searchFundraisingCampaigns

> FundraisingCampaigns searchFundraisingCampaigns(limit, phrase)

Search fundraising campaigns

Use this resource to search fundraising campaigns. Read more: &lt;a href&#x3D;\&quot;../../news/wystaw-oferte-charytatywna-na-allegro-MR87PBxZySY\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/list-a-charity-offer-on-allegro-LRV0572GOhr\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.CharityApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        CharityApi apiInstance = new CharityApi(defaultClient);
        Integer limit = 56; // Integer | Maximum number of returned results.
        String phrase = "phrase_example"; // String | Fundraising campaign name or it's Organization name prefix to search for.
        try {
            FundraisingCampaigns result = apiInstance.searchFundraisingCampaigns(limit, phrase);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CharityApi#searchFundraisingCampaigns");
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
| **limit** | **Integer**| Maximum number of returned results. | |
| **phrase** | **String**| Fundraising campaign name or it&#39;s Organization name prefix to search for. | |

### Return type

[**FundraisingCampaigns**](FundraisingCampaigns.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.beta.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The request successfully returns the search result. |  -  |
| **400** | Invalid or missing query parameters. |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |

