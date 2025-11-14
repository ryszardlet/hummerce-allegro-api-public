# ClassifiedsApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**assignClassifiedPackagesUsingPUT**](ClassifiedsApi.md#assignClassifiedPackagesUsingPUT) | **PUT** /sale/offer-classifieds-packages/{offerId} | Assign packages to a classified |
| [**classifiedOffersStatsGET**](ClassifiedsApi.md#classifiedOffersStatsGET) | **GET** /sale/classified-offers-stats | Get the advertisements daily statistics |
| [**classifiedSellerOfferStatsGET**](ClassifiedsApi.md#classifiedSellerOfferStatsGET) | **GET** /sale/classified-seller-stats | Get the seller&#39;s advertisements daily statistics |
| [**getClassifiedPackageConfigurationUsingGET**](ClassifiedsApi.md#getClassifiedPackageConfigurationUsingGET) | **GET** /sale/classifieds-packages/{packageId} | Get the configuration of a package |
| [**getClassifiedPackageConfigurationsForCategoryUsingGET**](ClassifiedsApi.md#getClassifiedPackageConfigurationsForCategoryUsingGET) | **GET** /sale/classifieds-packages | Get configurations of packages |
| [**getClassifiedPackagesUsingGET**](ClassifiedsApi.md#getClassifiedPackagesUsingGET) | **GET** /sale/offer-classifieds-packages/{offerId} | Get classified packages assigned to an offer |



## assignClassifiedPackagesUsingPUT

> assignClassifiedPackagesUsingPUT(offerId, classifiedPackages)

Assign packages to a classified

Use this resource to assign classified packages to an offer. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-wystawic-i-zarzadzac-ogloszeniem-K6r3Z47dKcy#dodatkowe-opcje-promowania\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/listing-and-managing-classified-ads-5Ln0r6wkWs7#additional-promo-options\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ClassifiedsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ClassifiedsApi apiInstance = new ClassifiedsApi(defaultClient);
        String offerId = "offerId_example"; // String | The offer ID.
        ClassifiedPackages classifiedPackages = new ClassifiedPackages(); // ClassifiedPackages | Packages that should be assigned to the classified.
        try {
            apiInstance.assignClassifiedPackagesUsingPUT(offerId, classifiedPackages);
        } catch (ApiException e) {
            System.err.println("Exception when calling ClassifiedsApi#assignClassifiedPackagesUsingPUT");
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
| **classifiedPackages** | [**ClassifiedPackages**](ClassifiedPackages.md)| Packages that should be assigned to the classified. | |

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
| **200** | Packages have been successfully assigned to the classified. |  -  |
| **400** | Bad request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Classified not found |  -  |
| **422** | Validation error |  -  |


## classifiedOffersStatsGET

> OfferStatsResponseDto classifiedOffersStatsGET(offerId, dateGte, dateLte)

Get the advertisements daily statistics

This endpoint returns daily statistics collected for a list of advertisements in a given date range. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-wystawic-i-zarzadzac-ogloszeniem-K6r3Z47dKcy#statystyki-wybranych-ogloszen\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/listing-and-managing-classified-ads-5Ln0r6wkWs7#statistics-of-selected-classified-ads\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ClassifiedsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ClassifiedsApi apiInstance = new ClassifiedsApi(defaultClient);
        List<String> offerId = Arrays.asList(); // List<String> | List of offer Ids, maximum 50 values.
        OffsetDateTime dateGte = OffsetDateTime.parse("2020-11-13T12:45:20.818Z"); // OffsetDateTime | The maximum date and time from which the events will be fetched in ISO 8601 format. The value should be less than the current date time. The difference between date.gte and date.lte should be less than 3 months.
        OffsetDateTime dateLte = OffsetDateTime.parse("2020-11-13T12:45:20.818Z"); // OffsetDateTime | The minimum date and time from which the events will be fetched in ISO 8601 format. The value should be less than the current date time and greater than date.lte. The difference between date.gte and date.lte should be less than 3 months.
        try {
            OfferStatsResponseDto result = apiInstance.classifiedOffersStatsGET(offerId, dateGte, dateLte);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ClassifiedsApi#classifiedOffersStatsGET");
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
| **offerId** | [**List&lt;String&gt;**](String.md)| List of offer Ids, maximum 50 values. | |
| **dateGte** | **OffsetDateTime**| The maximum date and time from which the events will be fetched in ISO 8601 format. The value should be less than the current date time. The difference between date.gte and date.lte should be less than 3 months. | [optional] |
| **dateLte** | **OffsetDateTime**| The minimum date and time from which the events will be fetched in ISO 8601 format. The value should be less than the current date time and greater than date.lte. The difference between date.gte and date.lte should be less than 3 months. | [optional] |

### Return type

[**OfferStatsResponseDto**](OfferStatsResponseDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Returns offer&#39;s statistics list |  -  |
| **400** | Syntactically incorrect request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **422** | Unprocessable Entity |  -  |


## classifiedSellerOfferStatsGET

> SellerOfferStatsResponseDto classifiedSellerOfferStatsGET(dateGte, dateLte)

Get the seller&#39;s advertisements daily statistics

This endpoint returns daily statistics collected for a list of advertisements in a given date range for logged user. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-wystawic-i-zarzadzac-ogloszeniem-K6r3Z47dKcy#statystyki-wszystkich-ogloszen-sprzedawcy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/listing-and-managing-classified-ads-5Ln0r6wkWs7#statistics-of-seller-s-classified-ads\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ClassifiedsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ClassifiedsApi apiInstance = new ClassifiedsApi(defaultClient);
        OffsetDateTime dateGte = OffsetDateTime.parse("2020-11-13T12:45:20.818Z"); // OffsetDateTime | The maximum date and time from which the events will be fetched in ISO 8601 format. The value should be less than the current date time. The difference between date.gte and date.lte should be less than 3 months.
        OffsetDateTime dateLte = OffsetDateTime.parse("2020-11-13T12:45:20.818Z"); // OffsetDateTime | The minimum date and time from which the events will be fetched in ISO 8601 format. The value should be less than the current date time and greater than date.lte. The difference between date.gte and date.lte should be less than 3 months.
        try {
            SellerOfferStatsResponseDto result = apiInstance.classifiedSellerOfferStatsGET(dateGte, dateLte);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ClassifiedsApi#classifiedSellerOfferStatsGET");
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
| **dateGte** | **OffsetDateTime**| The maximum date and time from which the events will be fetched in ISO 8601 format. The value should be less than the current date time. The difference between date.gte and date.lte should be less than 3 months. | [optional] |
| **dateLte** | **OffsetDateTime**| The minimum date and time from which the events will be fetched in ISO 8601 format. The value should be less than the current date time and greater than date.lte. The difference between date.gte and date.lte should be less than 3 months. | [optional] |

### Return type

[**SellerOfferStatsResponseDto**](SellerOfferStatsResponseDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Returns offer&#39;s statistics list |  -  |
| **400** | Syntactically incorrect request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **422** | Unprocessable Entity |  -  |


## getClassifiedPackageConfigurationUsingGET

> ClassifiedPackageConfig getClassifiedPackageConfigurationUsingGET(packageId)

Get the configuration of a package

Use this resource to retrieve the configuration of a classifieds package. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-wystawic-i-zarzadzac-ogloszeniem-K6r3Z47dKcy#lista-pakietow-i-opcji-dodatkowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/listing-and-managing-classified-ads-5Ln0r6wkWs7#list-of-promo-options\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ClassifiedsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ClassifiedsApi apiInstance = new ClassifiedsApi(defaultClient);
        String packageId = "packageId_example"; // String | The classifieds package ID.
        try {
            ClassifiedPackageConfig result = apiInstance.getClassifiedPackageConfigurationUsingGET(packageId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ClassifiedsApi#getClassifiedPackageConfigurationUsingGET");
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
| **packageId** | **String**| The classifieds package ID. | |

### Return type

[**ClassifiedPackageConfig**](ClassifiedPackageConfig.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The package&#39;s configuration returned successfully. |  -  |
| **400** | Bad request |  -  |
| **401** | Unauthorized |  -  |
| **404** | The classifieds package not found. |  -  |


## getClassifiedPackageConfigurationsForCategoryUsingGET

> ClassifiedPackageConfigs getClassifiedPackageConfigurationsForCategoryUsingGET(categoryId)

Get configurations of packages

Use this resource to retrieve configurations of classifieds packages for a category. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-wystawic-i-zarzadzac-ogloszeniem-K6r3Z47dKcy#lista-pakietow-i-opcji-dodatkowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/listing-and-managing-classified-ads-5Ln0r6wkWs7#list-of-promo-options\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ClassifiedsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ClassifiedsApi apiInstance = new ClassifiedsApi(defaultClient);
        String categoryId = "23456"; // String | The category ID.
        try {
            ClassifiedPackageConfigs result = apiInstance.getClassifiedPackageConfigurationsForCategoryUsingGET(categoryId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ClassifiedsApi#getClassifiedPackageConfigurationsForCategoryUsingGET");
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
| **categoryId** | **String**| The category ID. | |

### Return type

[**ClassifiedPackageConfigs**](ClassifiedPackageConfigs.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Package configurations for the category returned successfully. |  -  |
| **400** | Bad request |  -  |
| **401** | Unauthorized |  -  |


## getClassifiedPackagesUsingGET

> ClassifiedResponse getClassifiedPackagesUsingGET(offerId)

Get classified packages assigned to an offer

Use this resource to retrieve classified packages currently assigned to an offer. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-wystawic-i-zarzadzac-ogloszeniem-K6r3Z47dKcy#dodatkowe-opcje-promowania\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/listing-and-managing-classified-ads-5Ln0r6wkWs7#additional-promo-options\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ClassifiedsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ClassifiedsApi apiInstance = new ClassifiedsApi(defaultClient);
        String offerId = "offerId_example"; // String | Offer ID.
        try {
            ClassifiedResponse result = apiInstance.getClassifiedPackagesUsingGET(offerId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ClassifiedsApi#getClassifiedPackagesUsingGET");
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
| **offerId** | **String**| Offer ID. | |

### Return type

[**ClassifiedResponse**](ClassifiedResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Packages returned successfully |  -  |
| **400** | Bad request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Classified not found |  -  |

