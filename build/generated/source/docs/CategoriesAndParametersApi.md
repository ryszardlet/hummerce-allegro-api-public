# CategoriesAndParametersApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**categorySuggestionUsingGET**](CategoriesAndParametersApi.md#categorySuggestionUsingGET) | **GET** /sale/matching-categories | Get categories suggestions |
| [**getCategoriesUsingGET**](CategoriesAndParametersApi.md#getCategoriesUsingGET) | **GET** /sale/categories | Get IDs of Allegro categories |
| [**getCategoryEventsUsingGET1**](CategoriesAndParametersApi.md#getCategoryEventsUsingGET1) | **GET** /sale/category-events | Get changes in categories |
| [**getCategoryParametersScheduledChangesUsingGET1**](CategoriesAndParametersApi.md#getCategoryParametersScheduledChangesUsingGET1) | **GET** /sale/category-parameters-scheduled-changes | Get planned changes in category parameters |
| [**getCategoryUsingGET1**](CategoriesAndParametersApi.md#getCategoryUsingGET1) | **GET** /sale/categories/{categoryId} | Get a category by ID |
| [**getFlatParametersUsingGET2**](CategoriesAndParametersApi.md#getFlatParametersUsingGET2) | **GET** /sale/categories/{categoryId}/parameters | Get parameters supported by a category |



## categorySuggestionUsingGET

> CategorySuggestionResponse categorySuggestionUsingGET(name)

Get categories suggestions

Use this resource to receive suggested categories for given phrase. This resource is rate limited to 5 requests per second. Read more: &lt;a href&#x3D;\&quot;../../news/udostepnilismy-nowy-zasob-dzieki-ktoremu-sprawdzisz-sugerowane-kategorie-dla-podanej-frazy-4RAl9jwX1FW\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/we-have-introduced-a-new-resource-that-allows-you-to-retrieve-the-suggested-categories-for-the-given-phrase-v8Wdy1EOyF0\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.CategoriesAndParametersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        CategoriesAndParametersApi apiInstance = new CategoriesAndParametersApi(defaultClient);
        String name = "bmw x3"; // String | Product name for which you want to get suggested categories.
        try {
            CategorySuggestionResponse result = apiInstance.categorySuggestionUsingGET(name);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CategoriesAndParametersApi#categorySuggestionUsingGET");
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
| **name** | **String**| Product name for which you want to get suggested categories. | |

### Return type

[**CategorySuggestionResponse**](CategorySuggestionResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Category suggestion returned successfully. |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **406** | Not Acceptable |  -  |
| **422** | Unprocessable Entity |  -  |


## getCategoriesUsingGET

> CategoriesDto getCategoriesUsingGET(parentId)

Get IDs of Allegro categories

Use this resource to traverse the Allegro categories tree. It returns the list of the given category&#39;s children or a list of the main Allegro categories. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#uzupelnij-kategorie-i-parametry\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#provide-category-and-parameters\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.CategoriesAndParametersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        // Configure OAuth2 access token for authorization: bearer-token-for-application
        OAuth bearer-token-for-application = (OAuth) defaultClient.getAuthentication("bearer-token-for-application");
        bearer-token-for-application.setAccessToken("YOUR ACCESS TOKEN");

        CategoriesAndParametersApi apiInstance = new CategoriesAndParametersApi(defaultClient);
        String parentId = "954b95b6-43cf-4104-8354-dea4d9b10ddf"; // String | The ID of the category which children should be returned. If omitted, the list of main Allegro categories will be returned.
        try {
            CategoriesDto result = apiInstance.getCategoriesUsingGET(parentId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CategoriesAndParametersApi#getCategoriesUsingGET");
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
| **parentId** | **String**| The ID of the category which children should be returned. If omitted, the list of main Allegro categories will be returned. | [optional] [default to 954b95b6-43cf-4104-8354-dea4d9b10ddf] |

### Return type

[**CategoriesDto**](CategoriesDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user), [bearer-token-for-application](../README.md#bearer-token-for-application)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The list of categories returned successfully. |  -  |
| **404** | The category with the given ID does not exist. |  -  |


## getCategoryEventsUsingGET1

> CategoryEventsResponse getCategoryEventsUsingGET1(from, limit, type)

Get changes in categories

Use this resource to get information about changes in categories. It returns changes that occurred in the last 3 months. At present we support the following changes:   - CATEGORY_CREATED - new category was created.   - CATEGORY_RENAMED - category name has been changed.   - CATEGORY_MOVED - category has been moved to a different place in category tree, category parent id field is changed.   - CATEGORY_DELETED - category is no longer available, category from redirectCategory field should be used instead.    Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#dziennik-zmian-w-kategoriach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#event-journal-in-categories\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.CategoriesAndParametersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        // Configure OAuth2 access token for authorization: bearer-token-for-application
        OAuth bearer-token-for-application = (OAuth) defaultClient.getAuthentication("bearer-token-for-application");
        bearer-token-for-application.setAccessToken("YOUR ACCESS TOKEN");

        CategoriesAndParametersApi apiInstance = new CategoriesAndParametersApi(defaultClient);
        String from = "MTEzMjQzODU3NA"; // String | The ID of the last seen event. Changes that occurred after the given event will be returned.
        Integer limit = 100; // Integer | The number of events that will be returned in the response.
        List<String> type = Arrays.asList(); // List<String> | The types of events that will be returned in the response. All types of events are returned by default.
        try {
            CategoryEventsResponse result = apiInstance.getCategoryEventsUsingGET1(from, limit, type);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CategoriesAndParametersApi#getCategoryEventsUsingGET1");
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
| **from** | **String**| The ID of the last seen event. Changes that occurred after the given event will be returned. | [optional] |
| **limit** | **Integer**| The number of events that will be returned in the response. | [optional] [default to 100] |
| **type** | [**List&lt;String&gt;**](String.md)| The types of events that will be returned in the response. All types of events are returned by default. | [optional] [enum: CATEGORY_CREATED, CATEGORY_RENAMED, CATEGORY_MOVED, CATEGORY_DELETED] |

### Return type

[**CategoryEventsResponse**](CategoryEventsResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user), [bearer-token-for-application](../README.md#bearer-token-for-application)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json, application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The list of category changes returned successfully |  -  |
| **400** | Invalid parameters supplied in the request. |  -  |
| **401** | Unauthorized |  -  |


## getCategoryParametersScheduledChangesUsingGET1

> CategoryParametersScheduledChangesResponse getCategoryParametersScheduledChangesUsingGET1(scheduledForGte, scheduledForLte, scheduledAtGte, scheduledAtLte, type, offset, limit)

Get planned changes in category parameters

Use this resource to get information about planned changes in category parameters. Please note that in some cases, the returned events may finally not happen in the future. At present we support the following changes: - REQUIREMENT_CHANGE - the parameter will be required in the category. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-sprawdzic-przyszle-zmiany-w-parametrach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-check-future-changes-in-parameters\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.CategoriesAndParametersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        // Configure OAuth2 access token for authorization: bearer-token-for-application
        OAuth bearer-token-for-application = (OAuth) defaultClient.getAuthentication("bearer-token-for-application");
        bearer-token-for-application.setAccessToken("YOUR ACCESS TOKEN");

        CategoriesAndParametersApi apiInstance = new CategoriesAndParametersApi(defaultClient);
        OffsetDateTime scheduledForGte = OffsetDateTime.parse("2020-11-13T12:45:20.818Z"); // OffsetDateTime | The minimum date and time from which the change will be effective from in ISO 8601 format. Should be greater than the current date time and less than 3 months from the current date.
        OffsetDateTime scheduledForLte = OffsetDateTime.parse("2020-11-13T12:45:20.818Z"); // OffsetDateTime | The maximum date and time from which the change will be effective from in ISO 8601 format. Should be greater than the current date time and less than 3 months from the current date.
        OffsetDateTime scheduledAtGte = OffsetDateTime.parse("2020-11-13T12:45:20.818Z"); // OffsetDateTime | The minimum date and time at which the change was scheduled in ISO 8601 format.
        OffsetDateTime scheduledAtLte = OffsetDateTime.parse("2020-11-13T12:45:20.818Z"); // OffsetDateTime | The maximum date and time at which the change was scheduled in ISO 8601 format.
        List<String> type = Arrays.asList(); // List<String> | The types of changes that will be returned in the response. All types of changes are returned by default.
        Integer offset = 0; // Integer | The offset of elements in the response.
        Integer limit = 100; // Integer | The limit of elements in the response.
        try {
            CategoryParametersScheduledChangesResponse result = apiInstance.getCategoryParametersScheduledChangesUsingGET1(scheduledForGte, scheduledForLte, scheduledAtGte, scheduledAtLte, type, offset, limit);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CategoriesAndParametersApi#getCategoryParametersScheduledChangesUsingGET1");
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
| **scheduledForGte** | **OffsetDateTime**| The minimum date and time from which the change will be effective from in ISO 8601 format. Should be greater than the current date time and less than 3 months from the current date. | [optional] |
| **scheduledForLte** | **OffsetDateTime**| The maximum date and time from which the change will be effective from in ISO 8601 format. Should be greater than the current date time and less than 3 months from the current date. | [optional] |
| **scheduledAtGte** | **OffsetDateTime**| The minimum date and time at which the change was scheduled in ISO 8601 format. | [optional] |
| **scheduledAtLte** | **OffsetDateTime**| The maximum date and time at which the change was scheduled in ISO 8601 format. | [optional] |
| **type** | [**List&lt;String&gt;**](String.md)| The types of changes that will be returned in the response. All types of changes are returned by default. | [optional] [enum: REQUIREMENT_CHANGE] |
| **offset** | **Integer**| The offset of elements in the response. | [optional] [default to 0] |
| **limit** | **Integer**| The limit of elements in the response. | [optional] [default to 100] |

### Return type

[**CategoryParametersScheduledChangesResponse**](CategoryParametersScheduledChangesResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user), [bearer-token-for-application](../README.md#bearer-token-for-application)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json, application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Category parameters changes returned successfully. |  -  |
| **400** | Invalid parameters supplied in the request. |  -  |
| **401** | Unauthorized |  -  |


## getCategoryUsingGET1

> CategoryDto getCategoryUsingGET1(categoryId)

Get a category by ID

Use this resource to get the details of a specific category. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#jak-utworzyc-nowy-produkt\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#how-to-create-a-product\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.CategoriesAndParametersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        // Configure OAuth2 access token for authorization: bearer-token-for-application
        OAuth bearer-token-for-application = (OAuth) defaultClient.getAuthentication("bearer-token-for-application");
        bearer-token-for-application.setAccessToken("YOUR ACCESS TOKEN");

        CategoriesAndParametersApi apiInstance = new CategoriesAndParametersApi(defaultClient);
        String categoryId = "6061"; // String | The category ID.
        try {
            CategoryDto result = apiInstance.getCategoryUsingGET1(categoryId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CategoriesAndParametersApi#getCategoryUsingGET1");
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

[**CategoryDto**](CategoryDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user), [bearer-token-for-application](../README.md#bearer-token-for-application)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The details of a category returned successfully. |  -  |
| **404** | The category with the given ID does not exist. |  -  |


## getFlatParametersUsingGET2

> CategoryParameterList getFlatParametersUsingGET2(categoryId)

Get parameters supported by a category

Use this resource to get the list of parameters that are supported by the given category. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#parametry-ofertowe\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#offer-parameters\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.CategoriesAndParametersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        // Configure OAuth2 access token for authorization: bearer-token-for-application
        OAuth bearer-token-for-application = (OAuth) defaultClient.getAuthentication("bearer-token-for-application");
        bearer-token-for-application.setAccessToken("YOUR ACCESS TOKEN");

        CategoriesAndParametersApi apiInstance = new CategoriesAndParametersApi(defaultClient);
        String categoryId = "709"; // String | The category ID.
        try {
            CategoryParameterList result = apiInstance.getFlatParametersUsingGET2(categoryId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CategoriesAndParametersApi#getFlatParametersUsingGET2");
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

[**CategoryParameterList**](CategoryParameterList.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user), [bearer-token-for-application](../README.md#bearer-token-for-application)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The list of parameters for the category returned successfully. |  -  |
| **404** | The category with the given ID does not exist. |  -  |

