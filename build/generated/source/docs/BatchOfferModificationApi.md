# BatchOfferModificationApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getGeneralReportUsingGET**](BatchOfferModificationApi.md#getGeneralReportUsingGET) | **GET** /sale/offer-modification-commands/{commandId} | Modification command summary |
| [**getPriceModificationCommandStatusUsingGET**](BatchOfferModificationApi.md#getPriceModificationCommandStatusUsingGET) | **GET** /sale/offer-price-change-commands/{commandId} | Change price command summary |
| [**getPriceModificationCommandTasksStatusesUsingGET**](BatchOfferModificationApi.md#getPriceModificationCommandTasksStatusesUsingGET) | **GET** /sale/offer-price-change-commands/{commandId}/tasks | Change price command detailed report |
| [**getQuantityModificationCommandStatusUsingGET**](BatchOfferModificationApi.md#getQuantityModificationCommandStatusUsingGET) | **GET** /sale/offer-quantity-change-commands/{commandId} | Change quantity command summary |
| [**getQuantityModificationCommandTasksStatusesUsingGET**](BatchOfferModificationApi.md#getQuantityModificationCommandTasksStatusesUsingGET) | **GET** /sale/offer-quantity-change-commands/{commandId}/tasks | Change quantity command detailed report |
| [**getTasksUsingGET**](BatchOfferModificationApi.md#getTasksUsingGET) | **GET** /sale/offer-modification-commands/{commandId}/tasks | Modification command detailed report |
| [**getofferAutomaticPricingModificationCommandStatusUsingGET**](BatchOfferModificationApi.md#getofferAutomaticPricingModificationCommandStatusUsingGET) | **GET** /sale/offer-price-automation-commands/{commandId} | Automatic pricing command summary |
| [**getofferAutomaticPricingModificationCommandTasksStatusesUsingGET**](BatchOfferModificationApi.md#getofferAutomaticPricingModificationCommandTasksStatusesUsingGET) | **GET** /sale/offer-price-automation-commands/{commandId}/tasks | Automatic pricing command detailed report |
| [**modificationCommandUsingPUT**](BatchOfferModificationApi.md#modificationCommandUsingPUT) | **PUT** /sale/offer-modification-commands/{commandId} | Batch offer modification |
| [**offerAutomaticPricingModificationCommandUsingPOST**](BatchOfferModificationApi.md#offerAutomaticPricingModificationCommandUsingPOST) | **POST** /sale/offer-price-automation-commands | Batch offer automatic pricing rules modification |
| [**priceModificationCommandUsingPUT**](BatchOfferModificationApi.md#priceModificationCommandUsingPUT) | **PUT** /sale/offer-price-change-commands/{commandId} | Batch offer price modification |
| [**quantityModificationCommandUsingPUT**](BatchOfferModificationApi.md#quantityModificationCommandUsingPUT) | **PUT** /sale/offer-quantity-change-commands/{commandId} | Batch offer quantity modification |



## getGeneralReportUsingGET

> GeneralReport getGeneralReportUsingGET(commandId)

Modification command summary

Use this resource to find out how many offers were edited within one {commandId}. You will receive a summary with a number of successfully edited offers. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#edycja-wielu-ofert-jednoczesnie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#editing-many-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.BatchOfferModificationApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        BatchOfferModificationApi apiInstance = new BatchOfferModificationApi(defaultClient);
        String commandId = "commandId_example"; // String | Command identifier.
        try {
            GeneralReport result = apiInstance.getGeneralReportUsingGET(commandId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BatchOfferModificationApi#getGeneralReportUsingGET");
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
| **commandId** | **String**| Command identifier. | |

### Return type

[**GeneralReport**](GeneralReport.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | report was generated and successfully returned |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Command not found |  -  |


## getPriceModificationCommandStatusUsingGET

> GeneralReport getPriceModificationCommandStatusUsingGET(commandId)

Change price command summary

Returns status and summary of particular command execution. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#cena\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#price\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.BatchOfferModificationApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        BatchOfferModificationApi apiInstance = new BatchOfferModificationApi(defaultClient);
        String commandId = "commandId_example"; // String | Command identifier.
        try {
            GeneralReport result = apiInstance.getPriceModificationCommandStatusUsingGET(commandId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BatchOfferModificationApi#getPriceModificationCommandStatusUsingGET");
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
| **commandId** | **String**| Command identifier. | |

### Return type

[**GeneralReport**](GeneralReport.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | report was generated and successfully returned |  -  |
| **401** | Unauthorized |  -  |
| **404** | Command not found |  -  |


## getPriceModificationCommandTasksStatusesUsingGET

> TaskReport getPriceModificationCommandTasksStatusesUsingGET(commandId, limit, offset)

Change price command detailed report

Defaults: limit &#x3D; 100, offset &#x3D; 0. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#cena\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#price\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.BatchOfferModificationApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        BatchOfferModificationApi apiInstance = new BatchOfferModificationApi(defaultClient);
        String commandId = "commandId_example"; // String | Command identifier.
        Integer limit = 100; // Integer | The limit of elements in the response.
        Integer offset = 0; // Integer | The offset of elements in the response.
        try {
            TaskReport result = apiInstance.getPriceModificationCommandTasksStatusesUsingGET(commandId, limit, offset);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BatchOfferModificationApi#getPriceModificationCommandTasksStatusesUsingGET");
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
| **commandId** | **String**| Command identifier. | |
| **limit** | **Integer**| The limit of elements in the response. | [optional] [default to 100] |
| **offset** | **Integer**| The offset of elements in the response. | [optional] [default to 0] |

### Return type

[**TaskReport**](TaskReport.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Task status successfully returned |  -  |
| **401** | Unauthorized |  -  |
| **404** | Command not found |  -  |
| **422** | Unprocessable Entity |  -  |


## getQuantityModificationCommandStatusUsingGET

> GeneralReport getQuantityModificationCommandStatusUsingGET(commandId)

Change quantity command summary

Returns status and summary of the command. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#liczba-przedmiotow\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#quantity\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.BatchOfferModificationApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        BatchOfferModificationApi apiInstance = new BatchOfferModificationApi(defaultClient);
        String commandId = "commandId_example"; // String | Command identifier.
        try {
            GeneralReport result = apiInstance.getQuantityModificationCommandStatusUsingGET(commandId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BatchOfferModificationApi#getQuantityModificationCommandStatusUsingGET");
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
| **commandId** | **String**| Command identifier. | |

### Return type

[**GeneralReport**](GeneralReport.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Report was generated and successfully returned |  -  |
| **401** | Unauthorized |  -  |
| **404** | Command not found |  -  |


## getQuantityModificationCommandTasksStatusesUsingGET

> TaskReport getQuantityModificationCommandTasksStatusesUsingGET(commandId, limit, offset)

Change quantity command detailed report

Defaults: limit &#x3D; 100, offset &#x3D; 0. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#liczba-przedmiotow\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#quantity\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.BatchOfferModificationApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        BatchOfferModificationApi apiInstance = new BatchOfferModificationApi(defaultClient);
        String commandId = "commandId_example"; // String | Command identifier.
        Integer limit = 100; // Integer | The limit of elements in the response.
        Integer offset = 0; // Integer | The offset of elements in the response.
        try {
            TaskReport result = apiInstance.getQuantityModificationCommandTasksStatusesUsingGET(commandId, limit, offset);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BatchOfferModificationApi#getQuantityModificationCommandTasksStatusesUsingGET");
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
| **commandId** | **String**| Command identifier. | |
| **limit** | **Integer**| The limit of elements in the response. | [optional] [default to 100] |
| **offset** | **Integer**| The offset of elements in the response. | [optional] [default to 0] |

### Return type

[**TaskReport**](TaskReport.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Task status successfully returned |  -  |
| **401** | Unauthorized |  -  |
| **404** | Command not found |  -  |
| **422** | Unprocessable Entity |  -  |


## getTasksUsingGET

> TaskReport getTasksUsingGET(commandId, limit, offset)

Modification command detailed report

Use this resource to retrieve a detailed summary of changes introduced within one {commandId} (defaults: limit &#x3D; 100, offset &#x3D; 0). Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#edycja-wielu-ofert-jednoczesnie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#editing-many-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.BatchOfferModificationApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        BatchOfferModificationApi apiInstance = new BatchOfferModificationApi(defaultClient);
        String commandId = "commandId_example"; // String | Command identifier.
        Integer limit = 100; // Integer | The limit of elements in the response.
        Integer offset = 0; // Integer | The offset of elements in the response.
        try {
            TaskReport result = apiInstance.getTasksUsingGET(commandId, limit, offset);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BatchOfferModificationApi#getTasksUsingGET");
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
| **commandId** | **String**| Command identifier. | |
| **limit** | **Integer**| The limit of elements in the response. | [optional] [default to 100] |
| **offset** | **Integer**| The offset of elements in the response. | [optional] [default to 0] |

### Return type

[**TaskReport**](TaskReport.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Task status successfully returned |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Command not found |  -  |
| **422** | Unprocessable Entity |  -  |


## getofferAutomaticPricingModificationCommandStatusUsingGET

> GeneralReport getofferAutomaticPricingModificationCommandStatusUsingGET(commandId)

Automatic pricing command summary

Returns status and summary of the offer-price-automation-command. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#reguly-cenowe\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#pricing-rules\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.BatchOfferModificationApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        BatchOfferModificationApi apiInstance = new BatchOfferModificationApi(defaultClient);
        String commandId = "commandId_example"; // String | Command identifier.
        try {
            GeneralReport result = apiInstance.getofferAutomaticPricingModificationCommandStatusUsingGET(commandId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BatchOfferModificationApi#getofferAutomaticPricingModificationCommandStatusUsingGET");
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
| **commandId** | **String**| Command identifier. | |

### Return type

[**GeneralReport**](GeneralReport.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | report was generated and successfully returned |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Command not found |  -  |


## getofferAutomaticPricingModificationCommandTasksStatusesUsingGET

> TaskReport getofferAutomaticPricingModificationCommandTasksStatusesUsingGET(commandId, limit, offset)

Automatic pricing command detailed report

Defaults: limit &#x3D; 100, offset &#x3D; 0. Returns status and report of the offer-price-automation-command. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#reguly-cenowe\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#pricing-rules\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.BatchOfferModificationApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        BatchOfferModificationApi apiInstance = new BatchOfferModificationApi(defaultClient);
        String commandId = "commandId_example"; // String | Command identifier.
        Integer limit = 100; // Integer | The limit of elements in the response.
        Integer offset = 0; // Integer | The offset of elements in the response.
        try {
            TaskReport result = apiInstance.getofferAutomaticPricingModificationCommandTasksStatusesUsingGET(commandId, limit, offset);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BatchOfferModificationApi#getofferAutomaticPricingModificationCommandTasksStatusesUsingGET");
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
| **commandId** | **String**| Command identifier. | |
| **limit** | **Integer**| The limit of elements in the response. | [optional] [default to 100] |
| **offset** | **Integer**| The offset of elements in the response. | [optional] [default to 0] |

### Return type

[**TaskReport**](TaskReport.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Task status successfully returned |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Command not found |  -  |
| **422** | Unprocessable Entity |  -  |


## modificationCommandUsingPUT

> GeneralReport modificationCommandUsingPUT(commandId, offerChangeCommand)

Batch offer modification

Use this resource to modify multiple offers at once. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#edycja-wielu-ofert-jednoczesnie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#editing-many-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to 250 000 offer changes per hour or 9000 offer changes per minute - limit applies to a single user of the application.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.BatchOfferModificationApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        BatchOfferModificationApi apiInstance = new BatchOfferModificationApi(defaultClient);
        String commandId = "commandId_example"; // String | Command identifier.
        OfferChangeCommand offerChangeCommand = new OfferChangeCommand(); // OfferChangeCommand | offerChangeCommandDto
        try {
            GeneralReport result = apiInstance.modificationCommandUsingPUT(commandId, offerChangeCommand);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BatchOfferModificationApi#modificationCommandUsingPUT");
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
| **commandId** | **String**| Command identifier. | |
| **offerChangeCommand** | [**OfferChangeCommand**](OfferChangeCommand.md)| offerChangeCommandDto | |

### Return type

[**GeneralReport**](GeneralReport.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Command was registered |  -  |
| **400** | Semantically incorrect request or provided conditions not correct |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **409** | Command id was already used |  -  |
| **422** | Unprocessable Entity |  -  |


## offerAutomaticPricingModificationCommandUsingPOST

> GeneralReport offerAutomaticPricingModificationCommandUsingPOST(offerAutomaticPricingCommand)

Batch offer automatic pricing rules modification

Use this resource to modify the automatic pricing rules of multiple offers at the same time. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#reguly-cenowe\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#pricing-rules\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to 150 000 offer changes per hour or 9000 offer changes per minute - limit applies to a single user of the application.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.BatchOfferModificationApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        BatchOfferModificationApi apiInstance = new BatchOfferModificationApi(defaultClient);
        OfferAutomaticPricingCommand offerAutomaticPricingCommand = new OfferAutomaticPricingCommand(); // OfferAutomaticPricingCommand | OfferAutomaticPricingCommand
        try {
            GeneralReport result = apiInstance.offerAutomaticPricingModificationCommandUsingPOST(offerAutomaticPricingCommand);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BatchOfferModificationApi#offerAutomaticPricingModificationCommandUsingPOST");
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
| **offerAutomaticPricingCommand** | [**OfferAutomaticPricingCommand**](OfferAutomaticPricingCommand.md)| OfferAutomaticPricingCommand | |

### Return type

[**GeneralReport**](GeneralReport.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Command was registered |  -  |
| **400** | Semantically incorrect request or provided conditions not correct |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **409** | Command id was already used |  -  |
| **422** | Unprocessable Entity |  -  |


## priceModificationCommandUsingPUT

> GeneralReport priceModificationCommandUsingPUT(commandId, offerPriceChangeCommand)

Batch offer price modification

Change price of offers. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#cena\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#price\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to 150 000 offer changes per hour or 9000 offer changes per minute - limit applies to a single user of the application.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.BatchOfferModificationApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        BatchOfferModificationApi apiInstance = new BatchOfferModificationApi(defaultClient);
        String commandId = "commandId_example"; // String | Command identifier.
        OfferPriceChangeCommand offerPriceChangeCommand = new OfferPriceChangeCommand(); // OfferPriceChangeCommand | offerPriceChangeCommandDto
        try {
            GeneralReport result = apiInstance.priceModificationCommandUsingPUT(commandId, offerPriceChangeCommand);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BatchOfferModificationApi#priceModificationCommandUsingPUT");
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
| **commandId** | **String**| Command identifier. | |
| **offerPriceChangeCommand** | [**OfferPriceChangeCommand**](OfferPriceChangeCommand.md)| offerPriceChangeCommandDto | |

### Return type

[**GeneralReport**](GeneralReport.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Command was registered |  -  |
| **400** | Semantically incorrect request or provided conditions not correct |  -  |
| **401** | Unauthorized |  -  |
| **409** | Command id was already used |  -  |
| **422** | Unprocessable Entity |  -  |


## quantityModificationCommandUsingPUT

> GeneralReport quantityModificationCommandUsingPUT(commandId, offerQuantityChangeCommand)

Batch offer quantity modification

Change quantity of multiple offers. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#liczba-przedmiotow\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#quantity\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to 250 000 offer changes per hour or 9000 offer changes per minute - limit applies to a single user of the application.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.BatchOfferModificationApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        BatchOfferModificationApi apiInstance = new BatchOfferModificationApi(defaultClient);
        String commandId = "commandId_example"; // String | Command identifier.
        OfferQuantityChangeCommand offerQuantityChangeCommand = new OfferQuantityChangeCommand(); // OfferQuantityChangeCommand | offerQuantityChangeCommandDto
        try {
            GeneralReport result = apiInstance.quantityModificationCommandUsingPUT(commandId, offerQuantityChangeCommand);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BatchOfferModificationApi#quantityModificationCommandUsingPUT");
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
| **commandId** | **String**| Command identifier. | |
| **offerQuantityChangeCommand** | [**OfferQuantityChangeCommand**](OfferQuantityChangeCommand.md)| offerQuantityChangeCommandDto | |

### Return type

[**GeneralReport**](GeneralReport.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Command was registered |  -  |
| **400** | Semantically incorrect request or provided conditions not correct |  -  |
| **401** | Unauthorized |  -  |
| **409** | Command id was already used |  -  |
| **422** | Unprocessable Entity |  -  |

