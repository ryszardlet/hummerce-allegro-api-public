# OfferTagsApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**assignTagToOfferPOST**](OfferTagsApi.md#assignTagToOfferPOST) | **POST** /sale/offers/{offerId}/tags | Assign tags to an offer |
| [**createTagPOST1**](OfferTagsApi.md#createTagPOST1) | **POST** /sale/offer-tags | Create a tag |
| [**deleteTagUsingDELETE**](OfferTagsApi.md#deleteTagUsingDELETE) | **DELETE** /sale/offer-tags/{tagId} | Delete a tag |
| [**listAssignedOfferTagsGET**](OfferTagsApi.md#listAssignedOfferTagsGET) | **GET** /sale/offers/{offerId}/tags | Get tags assigned to an offer |
| [**listSellerTagsGET1**](OfferTagsApi.md#listSellerTagsGET1) | **GET** /sale/offer-tags | Get the user&#39;s tags |
| [**updateTagPUT**](OfferTagsApi.md#updateTagPUT) | **PUT** /sale/offer-tags/{tagId} | Modify a tag |



## assignTagToOfferPOST

> assignTagToOfferPOST(offerId, tagIdsRequest)

Assign tags to an offer

Use this resource to assign a tag to offer. Read more: &lt;a href&#x3D;\&quot;../../news/nowe-zasoby-zarzadzaj-tagami-i-zalacznikami-w-ofertach-1nzlmKLPyHl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resources-manage-tags-and-attachments-in-offers-WvGz12BXrHL\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferTagsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferTagsApi apiInstance = new OfferTagsApi(defaultClient);
        String offerId = "offerId_example"; // String | Offer identifier.
        TagIdsRequest tagIdsRequest = new TagIdsRequest(); // TagIdsRequest | request
        try {
            apiInstance.assignTagToOfferPOST(offerId, tagIdsRequest);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferTagsApi#assignTagToOfferPOST");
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
| **tagIdsRequest** | [**TagIdsRequest**](TagIdsRequest.md)| request | |

### Return type

null (empty response body)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully assigned tag to offer |  -  |
| **400** | Bad request |  -  |
| **403** | Forbidden - offer is created by someone else or user is not brandzone user or doesn&#39;t have tags subscription |  -  |
| **422** | Validation failed - your request was correct, but the tag could not be assigned. |  -  |
| **401** | Unauthorized action |  -  |
| **404** | Offer not found |  -  |


## createTagPOST1

> TagId createTagPOST1(tagRequest)

Create a tag

Use this resource to create a new tag. You can create up to 100 tags. Read more: &lt;a href&#x3D;\&quot;../../news/nowe-zasoby-zarzadzaj-tagami-i-zalacznikami-w-ofertach-1nzlmKLPyHl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resources-manage-tags-and-attachments-in-offers-WvGz12BXrHL\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferTagsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferTagsApi apiInstance = new OfferTagsApi(defaultClient);
        TagRequest tagRequest = new TagRequest(); // TagRequest | request
        try {
            TagId result = apiInstance.createTagPOST1(tagRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferTagsApi#createTagPOST1");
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
| **tagRequest** | [**TagRequest**](TagRequest.md)| request | |

### Return type

[**TagId**](TagId.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully created the requested tag |  -  |
| **400** | Bad request |  -  |
| **422** | Validation failed - your request was correct, but the tag could not be created. |  -  |
| **401** | Unauthorized action |  -  |
| **403** | User is not brandzone user and doesn&#39;t have tags subscription |  -  |


## deleteTagUsingDELETE

> deleteTagUsingDELETE(tagId)

Delete a tag

Use this resource to delete the tag. Read more: &lt;a href&#x3D;\&quot;../../news/nowe-zasoby-zarzadzaj-tagami-i-zalacznikami-w-ofertach-1nzlmKLPyHl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resources-manage-tags-and-attachments-in-offers-WvGz12BXrHL\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferTagsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferTagsApi apiInstance = new OfferTagsApi(defaultClient);
        String tagId = "tagId_example"; // String | Tag identifier.
        try {
            apiInstance.deleteTagUsingDELETE(tagId);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferTagsApi#deleteTagUsingDELETE");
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
| **tagId** | **String**| Tag identifier. | |

### Return type

null (empty response body)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: */*, application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | Successfully deleted tag |  -  |
| **404** | Tag not found |  -  |
| **401** | Unauthorized action |  -  |
| **403** | User is not brandzone user and doesn&#39;t have tags subscription |  -  |


## listAssignedOfferTagsGET

> TagListResponse listAssignedOfferTagsGET(offerId)

Get tags assigned to an offer

Use this resource to get a list of tags assigned to offer. Read more: &lt;a href&#x3D;\&quot;../../news/nowe-zasoby-zarzadzaj-tagami-i-zalacznikami-w-ofertach-1nzlmKLPyHl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resources-manage-tags-and-attachments-in-offers-WvGz12BXrHL\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferTagsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferTagsApi apiInstance = new OfferTagsApi(defaultClient);
        String offerId = "offerId_example"; // String | Offer identifier.
        try {
            TagListResponse result = apiInstance.listAssignedOfferTagsGET(offerId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferTagsApi#listAssignedOfferTagsGET");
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

[**TagListResponse**](TagListResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully returned list of assigned tags |  -  |
| **401** | Unauthorized action |  -  |
| **403** | User is not brandzone user and doesn&#39;t have tags subscription |  -  |
| **404** | Not found |  -  |


## listSellerTagsGET1

> TagListResponse listSellerTagsGET1(limit, offset)

Get the user&#39;s tags

Use this resource to get a list of tags defined by the specified user (Defaults: limit &#x3D; 1000, offset &#x3D; 0). Read more: &lt;a href&#x3D;\&quot;../../news/nowe-zasoby-zarzadzaj-tagami-i-zalacznikami-w-ofertach-1nzlmKLPyHl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resources-manage-tags-and-attachments-in-offers-WvGz12BXrHL\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferTagsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferTagsApi apiInstance = new OfferTagsApi(defaultClient);
        Integer limit = 1000; // Integer | The limit of elements in the response.
        Integer offset = 0; // Integer | The offset of elements in the response.
        try {
            TagListResponse result = apiInstance.listSellerTagsGET1(limit, offset);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferTagsApi#listSellerTagsGET1");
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
| **limit** | **Integer**| The limit of elements in the response. | [optional] [default to 1000] |
| **offset** | **Integer**| The offset of elements in the response. | [optional] [default to 0] |

### Return type

[**TagListResponse**](TagListResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully returned the requested list of tags |  -  |
| **401** | Unauthorized action |  -  |
| **403** | User is not brandzone user and doesn&#39;t have tags subscription |  -  |


## updateTagPUT

> updateTagPUT(tagId, tagRequest)

Modify a tag

Use this resource to update a tag. Read more: &lt;a href&#x3D;\&quot;../../news/nowe-zasoby-zarzadzaj-tagami-i-zalacznikami-w-ofertach-1nzlmKLPyHl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resources-manage-tags-and-attachments-in-offers-WvGz12BXrHL\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to 1 million changes per hour.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferTagsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferTagsApi apiInstance = new OfferTagsApi(defaultClient);
        String tagId = "tagId_example"; // String | Tag identifier.
        TagRequest tagRequest = new TagRequest(); // TagRequest | request
        try {
            apiInstance.updateTagPUT(tagId, tagRequest);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferTagsApi#updateTagPUT");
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
| **tagId** | **String**| Tag identifier. | |
| **tagRequest** | [**TagRequest**](TagRequest.md)| request | |

### Return type

null (empty response body)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully updated the requested tag |  -  |
| **422** | Validation failed - your request was correct, but the tag could not be updated. |  -  |
| **401** | Unauthorized action |  -  |
| **403** | User is not brandzone user and doesn&#39;t have tags subscription |  -  |
| **404** | Tag not found |  -  |

