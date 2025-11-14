# OfferVariantsApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createVariantSet**](OfferVariantsApi.md#createVariantSet) | **POST** /sale/offer-variants | Create variant set |
| [**deleteVariantSet**](OfferVariantsApi.md#deleteVariantSet) | **DELETE** /sale/offer-variants/{setId} | Delete a variant set |
| [**getVariantSet**](OfferVariantsApi.md#getVariantSet) | **GET** /sale/offer-variants/{setId} | Get a variant set |
| [**getVariantSets**](OfferVariantsApi.md#getVariantSets) | **GET** /sale/offer-variants | Get the user&#39;s variant sets |
| [**updateVariantSet**](OfferVariantsApi.md#updateVariantSet) | **PUT** /sale/offer-variants/{setId} | Update variant set |



## createVariantSet

> VariantSetResponse createVariantSet(variantSet)

Create variant set

Use this resource to create variant set.   A valid variant set must consist of three required elements:  - name:    - it can&#39;t be blank and must not be longer than 75 characters  - parameters:    - it should contain parameter identifiers used for offer grouping    - parameter identifiers from the offers and special &#x60;color/pattern&#x60; value (for grouping via image) are permitted    - it must contain at least one element (up to 2)  - offers:    - it must contain at least 2 offers (500 at most)    - &#x60;colorPattern&#x60; value must be set for every offer if &#x60;color/pattern&#x60; parameter is used    - &#x60;colorPattern&#x60; value can&#39;t be blank and must not be longer than 50 characters    - &#x60;colorPattern&#x60; can take arbitrary string value like &#x60;red&#x60;, &#x60;b323592c-522f-4ec1-b9ea-3764538e0ac4&#x60; (UUID), etc.    - offers having the same image should have identical &#x60;colorPattern&#x60; value    - offers must have &#x60;publication.marketplaces.base&#x60; equal to &#x60;allegro-pl&#x60;    Let&#39;s assume we have 4 offers:    - offer with id 2 having an image of a red t-shirt and S as a value of parameter with id 21    - offer with id 3 having an image of a red t-shirt and M as a value of parameter with id 21    - offer with id 4 having an image of a blue t-shirt and S as a value of parameter with id 21    - offer with id 5 having an image of a blue t-shirt and M as a value of parameter with id 21    You can build a variant set by grouping offers using combination of available parameters - examples are available in &lt;i&gt;Request samples&lt;/i&gt;.    More general information about variant sets can be found [here](https://allegro.pl/pomoc/faq/wielowariantowosc-jak-polaczyc-oferty-xGgaOByGgTb#dodatkowe-informacje). Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-utworzyc-oferte-wielowariantowa-oA6ZYBg5XFo#utworz-oferte-wielowariantowa\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-create-a-multi-variant-offer-nn9DOL3nXs2#create-a-multi-variant-offer\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferVariantsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferVariantsApi apiInstance = new OfferVariantsApi(defaultClient);
        VariantSet variantSet = new VariantSet(); // VariantSet | 
        try {
            VariantSetResponse result = apiInstance.createVariantSet(variantSet);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferVariantsApi#createVariantSet");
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
| **variantSet** | [**VariantSet**](VariantSet.md)|  | |

### Return type

[**VariantSetResponse**](VariantSetResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Variant set created successfully |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **422** | Unprocessable Entity |  -  |


## deleteVariantSet

> deleteVariantSet(setId)

Delete a variant set

Use this resource to delete variant set by id. Offers included in variant set will not be stopped or modified by this operation. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-utworzyc-oferte-wielowariantowa-oA6ZYBg5XFo#usun-oferte-wielowariantowa\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-create-a-multi-variant-offer-nn9DOL3nXs2#remove-a-multi-variant-offer\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferVariantsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferVariantsApi apiInstance = new OfferVariantsApi(defaultClient);
        String setId = "setId_example"; // String | Variant set identifier.
        try {
            apiInstance.deleteVariantSet(setId);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferVariantsApi#deleteVariantSet");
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
| **setId** | **String**| Variant set identifier. | |

### Return type

null (empty response body)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: Not defined


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | Variant set deleted successfully |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Variant set not found |  -  |


## getVariantSet

> VariantSetResponse getVariantSet(setId)

Get a variant set

Use this resource to get variant set by set id. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-utworzyc-oferte-wielowariantowa-oA6ZYBg5XFo#edytuj-oferte-wielowariantowa\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-create-a-multi-variant-offer-nn9DOL3nXs2#update-a-multi-variant-offer\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferVariantsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferVariantsApi apiInstance = new OfferVariantsApi(defaultClient);
        String setId = "setId_example"; // String | Variant set identifier.
        try {
            VariantSetResponse result = apiInstance.getVariantSet(setId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferVariantsApi#getVariantSet");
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
| **setId** | **String**| Variant set identifier. | |

### Return type

[**VariantSetResponse**](VariantSetResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Variant set returned successfully |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |


## getVariantSets

> VariantSets getVariantSets(offset, limit, query)

Get the user&#39;s variant sets

Use this resource to get created variant sets. The returned variant sets are ordered by name. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-utworzyc-oferte-wielowariantowa-oA6ZYBg5XFo#pobierz-liste-ofert-wielowariantowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-create-a-multi-variant-offer-nn9DOL3nXs2#retrieve-a-multi-variant-offer\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferVariantsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferVariantsApi apiInstance = new OfferVariantsApi(defaultClient);
        Integer offset = 0; // Integer | Index of first returned variant set.
        Integer limit = 10; // Integer | Maximum number of returned variant sets.
        String query = "query_example"; // String | Filter variant sets by name or offer id.
        try {
            VariantSets result = apiInstance.getVariantSets(offset, limit, query);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferVariantsApi#getVariantSets");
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
| **offset** | **Integer**| Index of first returned variant set. | [optional] [default to 0] |
| **limit** | **Integer**| Maximum number of returned variant sets. | [optional] [default to 10] |
| **query** | **String**| Filter variant sets by name or offer id. | [optional] |

### Return type

[**VariantSets**](VariantSets.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Variant sets returned successfully |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |


## updateVariantSet

> VariantSetResponse updateVariantSet(setId, variantSet)

Update variant set

Use this resource to edit variant set.   A valid variant set must consist of three required elements:  - name:    - it can&#39;t be blank and must not be longer than 75 characters  - parameters:    - it should contain parameter identifiers used for offer grouping    - parameter identifiers from the offers and special &#x60;color/pattern&#x60; value (for grouping via image) are permitted    - it must contain at least one element (up to 2)  - offers:    - it must contain at least 2 offers (500 at most)    - &#x60;colorPattern&#x60; value must be set for every offer if &#x60;color/pattern&#x60; parameter is used    - &#x60;colorPattern&#x60; value can&#39;t be blank and must not be longer than 50 characters    - &#x60;colorPattern&#x60; can take arbitrary string value like &#x60;red&#x60;, &#x60;b323592c-522f-4ec1-b9ea-3764538e0ac4&#x60; (UUID), etc.    - offers having the same image should have identical &#x60;colorPattern&#x60; value    - offers must have &#x60;publication.marketplaces.base&#x60; equal to &#x60;allegro-pl&#x60;    Let&#39;s assume we have 4 offers:    - offer with id 2 having an image of a red t-shirt and S as a value of parameter with id 21    - offer with id 3 having an image of a red t-shirt and M as a value of parameter with id 21    - offer with id 4 having an image of a blue t-shirt and S as a value of parameter with id 21    - offer with id 5 having an image of a blue t-shirt and M as a value of parameter with id 21    You can build a variant set by grouping offers using combination of available parameters - examples are available in &lt;i&gt;Request samples&lt;/i&gt;.    More general information about variant sets can be found [here](https://allegro.pl/pomoc/faq/wielowariantowosc-jak-polaczyc-oferty-xGgaOByGgTb#dodatkowe-informacje). Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-utworzyc-oferte-wielowariantowa-oA6ZYBg5XFo#edytuj-oferte-wielowariantowa\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-create-a-multi-variant-offer-nn9DOL3nXs2#update-a-multi-variant-offer\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferVariantsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferVariantsApi apiInstance = new OfferVariantsApi(defaultClient);
        String setId = "setId_example"; // String | Variant set identifier.
        VariantSet variantSet = new VariantSet(); // VariantSet | 
        try {
            VariantSetResponse result = apiInstance.updateVariantSet(setId, variantSet);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferVariantsApi#updateVariantSet");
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
| **setId** | **String**| Variant set identifier. | |
| **variantSet** | [**VariantSet**](VariantSet.md)|  | |

### Return type

[**VariantSetResponse**](VariantSetResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Variant set updated successfully |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **422** | Unprocessable Entity |  -  |

