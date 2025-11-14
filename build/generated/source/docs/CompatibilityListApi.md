# CompatibilityListApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getCategoriesThatSupportCompatibilityList**](CompatibilityListApi.md#getCategoriesThatSupportCompatibilityList) | **GET** /sale/compatibility-list/supported-categories | Get list of categories where compatibility list is supported |
| [**getCompatibilityListSuggestion**](CompatibilityListApi.md#getCompatibilityListSuggestion) | **GET** /sale/compatibility-list-suggestions | Get suggested compatibility list. |
| [**getCompatibleProducts**](CompatibilityListApi.md#getCompatibleProducts) | **GET** /sale/compatible-products | Get list of compatible products |
| [**getCompatibleProductsGroups**](CompatibilityListApi.md#getCompatibleProductsGroups) | **GET** /sale/compatible-products/groups | Get list of compatible product groups |



## getCategoriesThatSupportCompatibilityList

> CompatibilityListSupportedCategoriesDto getCategoriesThatSupportCompatibilityList()

Get list of categories where compatibility list is supported

Compatibility list is available in particular categories, this resource allows to get the list of these categories with additional details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-sekcja-pasuje-do-E7Zj6gAEGil#jak-sprawdzic-czy-w-danej-kategorii-moge-dodac-sekcje-pasuje-do-do-oferty\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-compatibility-section-v8WbL1wV0Hz#which-categories-support-compatibility-section\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.CompatibilityListApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        CompatibilityListApi apiInstance = new CompatibilityListApi(defaultClient);
        try {
            CompatibilityListSupportedCategoriesDto result = apiInstance.getCategoriesThatSupportCompatibilityList();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CompatibilityListApi#getCategoriesThatSupportCompatibilityList");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters

This endpoint does not need any parameter.

### Return type

[**CompatibilityListSupportedCategoriesDto**](CompatibilityListSupportedCategoriesDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Configuration of supported categories. |  -  |
| **401** | Unauthorized |  -  |


## getCompatibilityListSuggestion

> CompatibilityList getCompatibilityListSuggestion(offerId, productId, language)

Get suggested compatibility list.

Resource allows to fetch compatibility list suggestion for given offer or product. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-sekcja-pasuje-do-E7Zj6gAEGil#jak-wyszukac-sugerowana-sekcje-compatibilitylist\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-compatibility-section-v8WbL1wV0Hz#how-to-search-for-the-suggested-compatibility-section\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.CompatibilityListApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        CompatibilityListApi apiInstance = new CompatibilityListApi(defaultClient);
        String offerId = "offerId_example"; // String | Offer id on the basis of which we will return the suggested compatibility list.
        String productId = "productId_example"; // String | Product id on the basis of which we will return the suggested compatibility list.
        String language = "pl-PL"; // String | Locale on the basis of which we will return the suggested compatibility list. For product-based suggestions if missing pl-PL will be used. For offer-based suggestions if missing offer language will be used.
        try {
            CompatibilityList result = apiInstance.getCompatibilityListSuggestion(offerId, productId, language);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CompatibilityListApi#getCompatibilityListSuggestion");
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
| **offerId** | **String**| Offer id on the basis of which we will return the suggested compatibility list. | [optional] |
| **productId** | **String**| Product id on the basis of which we will return the suggested compatibility list. | [optional] |
| **language** | **String**| Locale on the basis of which we will return the suggested compatibility list. For product-based suggestions if missing pl-PL will be used. For offer-based suggestions if missing offer language will be used. | [optional] |

### Return type

[**CompatibilityList**](CompatibilityList.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json, application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Compatibility list suggestion returned successfully. |  -  |
| **400** | Bad request. |  -  |
| **401** | Unauthorized. |  -  |
| **404** | Suggestion was not found. |  -  |


## getCompatibleProducts

> CompatibleProductsListDto getCompatibleProducts(type, ifModifiedSince, groupId, tecdocKTypNr, tecdocNTypNr, phrase, limit, offset)

Get list of compatible products

Resource allows to fetch compatible products of given type. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-sekcja-pasuje-do-E7Zj6gAEGil#jak-zarzadzac-sekcja-pasuje-do-zintegrowana-z-baza-pojazdow\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-compatibility-section-v8WbL1wV0Hz#managing-the-compatibility-section-compatibilitylist-integrated-vehicle-database\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.CompatibilityListApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        CompatibilityListApi apiInstance = new CompatibilityListApi(defaultClient);
        String type = "CAR"; // String | Type of compatible products. You can find available types in the response for the GET <a href=\"/documentation/#tag/Compatibility-List/paths/~1sale~1compatibility-list~1supported-categories/get\">supported-categories</a> resource. You can use value provided in `itemsType`, for categories where `inputType=ID`.
        String ifModifiedSince = "Sat, 01 Dec 2018 10:00:00 GMT"; // String | Date of last data modification. If data has been modified after specified date, full set of data is returned. If header is not specified, full set of data is returned. Date has to be provided in HTTP-date format. Header is ignored if `phrase` parameter is used.
        String groupId = "groupId_example"; // String | Group identifier from `/sale/compatible-products/groups` resource. Parameter is required when parameter `tecdoc.kTypNr` or `tecdoc.nTypNr` or `phrase` is not specified.
        String tecdocKTypNr = "tecdocKTypNr_example"; // String | Identifier of passenger vehicle (kTypNr) from TecDoc database. When used, `group.id` parameter is ignored.
        String tecdocNTypNr = "tecdocNTypNr_example"; // String | Identifier of commercial vehicle (nTypNr) from TecDoc database. When used, `group.id` parameter is ignored.
        String phrase = "phrase_example"; // String | Query for compatible products. When used, parameters: `group.id`, `limit`, `offset` and header `If-Modified-Since` are ignored.
        Integer limit = 200; // Integer | The limit of returned items. If `phrase` parameter is present, parameter is ignored and maximum value is set to `200`.
        Integer offset = 0; // Integer | The offset of returned items. If `phrase` parameter is present, parameter is ignored.
        try {
            CompatibleProductsListDto result = apiInstance.getCompatibleProducts(type, ifModifiedSince, groupId, tecdocKTypNr, tecdocNTypNr, phrase, limit, offset);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CompatibilityListApi#getCompatibleProducts");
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
| **type** | **String**| Type of compatible products. You can find available types in the response for the GET &lt;a href&#x3D;\&quot;/documentation/#tag/Compatibility-List/paths/~1sale~1compatibility-list~1supported-categories/get\&quot;&gt;supported-categories&lt;/a&gt; resource. You can use value provided in &#x60;itemsType&#x60;, for categories where &#x60;inputType&#x3D;ID&#x60;. | |
| **ifModifiedSince** | **String**| Date of last data modification. If data has been modified after specified date, full set of data is returned. If header is not specified, full set of data is returned. Date has to be provided in HTTP-date format. Header is ignored if &#x60;phrase&#x60; parameter is used. | [optional] |
| **groupId** | **String**| Group identifier from &#x60;/sale/compatible-products/groups&#x60; resource. Parameter is required when parameter &#x60;tecdoc.kTypNr&#x60; or &#x60;tecdoc.nTypNr&#x60; or &#x60;phrase&#x60; is not specified. | [optional] |
| **tecdocKTypNr** | **String**| Identifier of passenger vehicle (kTypNr) from TecDoc database. When used, &#x60;group.id&#x60; parameter is ignored. | [optional] |
| **tecdocNTypNr** | **String**| Identifier of commercial vehicle (nTypNr) from TecDoc database. When used, &#x60;group.id&#x60; parameter is ignored. | [optional] |
| **phrase** | **String**| Query for compatible products. When used, parameters: &#x60;group.id&#x60;, &#x60;limit&#x60;, &#x60;offset&#x60; and header &#x60;If-Modified-Since&#x60; are ignored. | [optional] |
| **limit** | **Integer**| The limit of returned items. If &#x60;phrase&#x60; parameter is present, parameter is ignored and maximum value is set to &#x60;200&#x60;. | [optional] [default to 200] |
| **offset** | **Integer**| The offset of returned items. If &#x60;phrase&#x60; parameter is present, parameter is ignored. | [optional] [default to 0] |

### Return type

[**CompatibleProductsListDto**](CompatibleProductsListDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json, application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Compatible products returned successfully. |  -  |
| **304** | Data has not been modified after the date provided in If-Modified-Since header. |  -  |
| **400** | Bad request |  -  |
| **401** | Unauthorized |  -  |
| **422** | Validation failed - for example invalid format of If-Modified-Since header was passed |  -  |


## getCompatibleProductsGroups

> CompatibleProductsGroupsDto getCompatibleProductsGroups(type, ifModifiedSince, limit, offset)

Get list of compatible product groups

Compatible products are organized in groups, this resource allows to browse these groups. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-sekcja-pasuje-do-E7Zj6gAEGil#jak-zarzadzac-sekcja-pasuje-do-zintegrowana-z-baza-pojazdow\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-compatibility-section-v8WbL1wV0Hz#managing-the-compatibility-section-compatibilitylist-integrated-vehicle-database\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.CompatibilityListApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        CompatibilityListApi apiInstance = new CompatibilityListApi(defaultClient);
        String type = "CAR"; // String | Type of compatible products. You can find available types in the response for the GET <a href=\"/documentation/#tag/Compatibility-List/paths/~1sale~1compatibility-list~1supported-categories/get\">supported-categories</a> resource. You can use value provided in `itemsType`, for categories where `inputType=ID`.
        String ifModifiedSince = "Sat, 01 Dec 2018 10:00:00 GMT"; // String | Date of last data modification. If data has been modified after specified date, full set of data is returned. If header is not specified, full set of data is returned. Date has to be provided in HTTP-date format.
        Integer limit = 200; // Integer | The limit of returned items.
        Integer offset = 0; // Integer | The offset of returned items.
        try {
            CompatibleProductsGroupsDto result = apiInstance.getCompatibleProductsGroups(type, ifModifiedSince, limit, offset);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CompatibilityListApi#getCompatibleProductsGroups");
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
| **type** | **String**| Type of compatible products. You can find available types in the response for the GET &lt;a href&#x3D;\&quot;/documentation/#tag/Compatibility-List/paths/~1sale~1compatibility-list~1supported-categories/get\&quot;&gt;supported-categories&lt;/a&gt; resource. You can use value provided in &#x60;itemsType&#x60;, for categories where &#x60;inputType&#x3D;ID&#x60;. | |
| **ifModifiedSince** | **String**| Date of last data modification. If data has been modified after specified date, full set of data is returned. If header is not specified, full set of data is returned. Date has to be provided in HTTP-date format. | [optional] |
| **limit** | **Integer**| The limit of returned items. | [optional] [default to 200] |
| **offset** | **Integer**| The offset of returned items. | [optional] [default to 0] |

### Return type

[**CompatibleProductsGroupsDto**](CompatibleProductsGroupsDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json, application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Groups of compatible products returned successfully. |  -  |
| **304** | Data has not been modified after the date provided in If-Modified-Since header. |  -  |
| **400** | Bad request |  -  |
| **401** | Unauthorized |  -  |
| **422** | Validation failed - for example type that was used is not supported |  -  |

