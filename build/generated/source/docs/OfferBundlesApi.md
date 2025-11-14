# OfferBundlesApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createOfferBundleUsingPOST**](OfferBundlesApi.md#createOfferBundleUsingPOST) | **POST** /sale/bundles | Create a new offer bundle |
| [**deleteOfferBundleUsingGET**](OfferBundlesApi.md#deleteOfferBundleUsingGET) | **DELETE** /sale/bundles/{bundleId} | Delete bundle by ID |
| [**getOfferBundleUsingGET**](OfferBundlesApi.md#getOfferBundleUsingGET) | **GET** /sale/bundles/{bundleId} | Get bundle by ID |
| [**listSellersOfferBundlesUsingGET**](OfferBundlesApi.md#listSellersOfferBundlesUsingGET) | **GET** /sale/bundles | List seller&#39;s bundles |
| [**updateOfferBundleDiscountUsingPUT**](OfferBundlesApi.md#updateOfferBundleDiscountUsingPUT) | **PUT** /sale/bundles/{bundleId}/discount | Update discount associated with bundle |



## createOfferBundleUsingPOST

> OfferBundleDTO createOfferBundleUsingPOST(createOfferBundleDTO)

Create a new offer bundle

You can create &lt;a href&#x3D;\&quot;https://help.allegro.com/sell/en/a/how-to-create-offer-bundles-rj9eAL2XnhK?marketplaceId&#x3D;allegro-pl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;offer bundle&lt;/a&gt; using this endpoint. Bundle has to contain at least two offers and at least one of them has to be set as an entry point. Bundle will be shown on offers&#39; pages which are marked as entry points. You can also specify how many units of each offer will be in bundle using &#x60;requiredQuantity&#x60; property. &lt;br&gt; Additionally, discount can be specified for each marketplace separately. If you do not want to set discount, set &#x60;discounts&#x60; property to &#x60;null&#x60; or empty array. Also, you do not have to specify discount on all marketplaces. Fill marketplaces in &#39;discounts&#39; array accordingly to your needs. &lt;br&gt; Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#utworz-zestaw-ofert\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#create-an-offer-bundle\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferBundlesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferBundlesApi apiInstance = new OfferBundlesApi(defaultClient);
        CreateOfferBundleDTO createOfferBundleDTO = new CreateOfferBundleDTO(); // CreateOfferBundleDTO | 
        try {
            OfferBundleDTO result = apiInstance.createOfferBundleUsingPOST(createOfferBundleDTO);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferBundlesApi#createOfferBundleUsingPOST");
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
| **createOfferBundleDTO** | [**CreateOfferBundleDTO**](CreateOfferBundleDTO.md)|  | |

### Return type

[**OfferBundleDTO**](OfferBundleDTO.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Successfully created the requested offer bundle. Once bundle is created it can be in one of two statuses on each marketplace separately: &lt;ul&gt; &lt;li&gt; &#x60;ACTIVE&#x60; means that bundle will be displayed on offer page; &lt;li&gt; &#x60;SUSPENDED&#x60; means that bundle will NOT be displayed on offer page. &lt;/ul&gt; Bundle is SUSPENDED on all marketplaces when at least one of offers is ended or out of stock. Bundle is SUSPENDED on specific marketplace when at least one of offers: &lt;ul&gt; &lt;li&gt; is not visible on that marketplace;&lt;/li&gt; &lt;li&gt; is in campaign which lowers its price on that marketplace;&lt;/li&gt; &lt;/ul&gt; or when discount cannot be spread across offers considering their current prices on that marketplace. |  -  |
| **400** | Bad request |  -  |
| **401** | Unauthenticated action |  -  |
| **403** | Forbidden action |  -  |
| **422** | Validation failed – request had correct syntax, but violated validation rules |  -  |


## deleteOfferBundleUsingGET

> deleteOfferBundleUsingGET(bundleId)

Delete bundle by ID

Use this resource to delete offer bundle by its unique identifier. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#usun-wybrany-zestaw\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#remove-the-selected-offer-bundle\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferBundlesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferBundlesApi apiInstance = new OfferBundlesApi(defaultClient);
        String bundleId = "bundleId_example"; // String | Bundle ID.
        try {
            apiInstance.deleteOfferBundleUsingGET(bundleId);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferBundlesApi#deleteOfferBundleUsingGET");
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
| **bundleId** | **String**| Bundle ID. | |

### Return type

null (empty response body)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | Bundle successfully deleted. |  -  |
| **401** | Unauthenticated action |  -  |
| **404** | Bundle not found |  -  |


## getOfferBundleUsingGET

> OfferBundleDTO getOfferBundleUsingGET(bundleId)

Get bundle by ID

Use this resource to retrieve offer bundle by its unique identifier. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-szczegoly-wybranego-zestawu\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#retrieve-details-of-the-selected-offer-bundle\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferBundlesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferBundlesApi apiInstance = new OfferBundlesApi(defaultClient);
        String bundleId = "bundleId_example"; // String | Bundle ID.
        try {
            OfferBundleDTO result = apiInstance.getOfferBundleUsingGET(bundleId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferBundlesApi#getOfferBundleUsingGET");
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
| **bundleId** | **String**| Bundle ID. | |

### Return type

[**OfferBundleDTO**](OfferBundleDTO.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully returned the requested offer bundle |  -  |
| **401** | Unauthenticated action |  -  |
| **404** | Bundle not found |  -  |


## listSellersOfferBundlesUsingGET

> OfferBundlesDTO listSellersOfferBundlesUsingGET(limit, offerId, pageId)

List seller&#39;s bundles

You can fetch page of seller&#39;s offer bundles using this endpoint. &lt;br&gt; Paging: &lt;br&gt; To move to next page, specify &#x60;page.id&#x60; parameter with value obtained in response from previous request. Number of offer bundles on single page can be specified using &#x60;limit&#x60; parameter. &lt;br&gt; Filtering: &lt;br&gt; Offer bundles can be filtered to bundles which contain offer specified in &#x60;offer.id&#x60; parameter. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-liste-zestawow-ofert\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#retrieve-offer-bundles-list\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferBundlesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferBundlesApi apiInstance = new OfferBundlesApi(defaultClient);
        Integer limit = 50; // Integer | Limit of bundles per page.
        String offerId = "123456789"; // String | Filter bundles which contains offer.
        String pageId = "MjAyNC0wOS0xMFQwNjo0OTowMi40NTBa"; // String | ID of page which will be retrieved.
        try {
            OfferBundlesDTO result = apiInstance.listSellersOfferBundlesUsingGET(limit, offerId, pageId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferBundlesApi#listSellersOfferBundlesUsingGET");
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
| **limit** | **Integer**| Limit of bundles per page. | [optional] [default to 50] |
| **offerId** | **String**| Filter bundles which contains offer. | [optional] |
| **pageId** | **String**| ID of page which will be retrieved. | [optional] |

### Return type

[**OfferBundlesDTO**](OfferBundlesDTO.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Page of seller&#39;s bundles. |  -  |
| **400** | Bad request |  -  |
| **401** | Unauthenticated action |  -  |
| **403** | Forbidden action |  -  |
| **422** | Validation failed – request had correct syntax, but violated validation rules |  -  |


## updateOfferBundleDiscountUsingPUT

> OfferBundleDTO updateOfferBundleDiscountUsingPUT(bundleId, updateOfferBundleDiscountDTO)

Update discount associated with bundle

Use this resource to update discount per marketplaces associated with bundle specified by its unique identifier. This will override currently set discounts for all marketplaces, so the unchanged discounts also must be specified in request. In case discount for marketplace is not specified in request it will be deleted. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#zmien-rabat-przypisany-do-wybranego-zestawu\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#change-the-discount-for-the-selected-offer-bundle\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferBundlesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferBundlesApi apiInstance = new OfferBundlesApi(defaultClient);
        String bundleId = "bundleId_example"; // String | Bundle ID.
        UpdateOfferBundleDiscountDTO updateOfferBundleDiscountDTO = new UpdateOfferBundleDiscountDTO(); // UpdateOfferBundleDiscountDTO | 
        try {
            OfferBundleDTO result = apiInstance.updateOfferBundleDiscountUsingPUT(bundleId, updateOfferBundleDiscountDTO);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferBundlesApi#updateOfferBundleDiscountUsingPUT");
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
| **bundleId** | **String**| Bundle ID. | |
| **updateOfferBundleDiscountDTO** | [**UpdateOfferBundleDiscountDTO**](UpdateOfferBundleDiscountDTO.md)|  | |

### Return type

[**OfferBundleDTO**](OfferBundleDTO.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Bundle discount successfully changed. |  -  |
| **400** | Bad request |  -  |
| **401** | Unauthenticated action |  -  |
| **403** | Forbidden action |  -  |
| **422** | Validation failed – request had correct syntax, but violated validation rules |  -  |

