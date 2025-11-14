# ResponsibleProducersApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**responsibleProducerGET**](ResponsibleProducersApi.md#responsibleProducerGET) | **GET** /sale/responsible-producers/{id} | Get responsible producer |
| [**responsibleProducersGET**](ResponsibleProducersApi.md#responsibleProducersGET) | **GET** /sale/responsible-producers | Get the list of responsible producers |
| [**responsibleProducersPOST**](ResponsibleProducersApi.md#responsibleProducersPOST) | **POST** /sale/responsible-producers | Create responsible producer |
| [**responsibleProducersPUT**](ResponsibleProducersApi.md#responsibleProducersPUT) | **PUT** /sale/responsible-producers/{id} | Update responsible producer |



## responsibleProducerGET

> ResponsibleProducerResponse responsibleProducerGET(id, accept)

Get responsible producer

Use this resource to get a responsible producer for the compliance of the product with EU regulations. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#dane-teleadresowe-producenta\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#responsible-producers-contact-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ResponsibleProducersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ResponsibleProducersApi apiInstance = new ResponsibleProducersApi(defaultClient);
        UUID id = UUID.randomUUID(); // UUID | Responsible producer ID.
        String accept = "application/vnd.allegro.public.v1+json"; // String | Acceptable representation of the response.
        try {
            ResponsibleProducerResponse result = apiInstance.responsibleProducerGET(id, accept);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ResponsibleProducersApi#responsibleProducerGET");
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
| **id** | **UUID**| Responsible producer ID. | |
| **accept** | **String**| Acceptable representation of the response. | |

### Return type

[**ResponsibleProducerResponse**](ResponsibleProducerResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json, application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **422** | Unprocessable Entity |  -  |


## responsibleProducersGET

> ResponsibleProducersGET200Response responsibleProducersGET(accept, offset, limit)

Get the list of responsible producers

Use this resource to get a list of responsible producers for the compliance of the product with EU regulations. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#dane-teleadresowe-producenta\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#responsible-producers-contact-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ResponsibleProducersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ResponsibleProducersApi apiInstance = new ResponsibleProducersApi(defaultClient);
        String accept = "application/vnd.allegro.public.v1+json"; // String | Acceptable representation of the response.
        Integer offset = 0; // Integer | Index of first returned responsible producers data from all search results.
        Integer limit = 1000; // Integer | Number of returned responsible producers data.
        try {
            ResponsibleProducersGET200Response result = apiInstance.responsibleProducersGET(accept, offset, limit);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ResponsibleProducersApi#responsibleProducersGET");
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
| **accept** | **String**| Acceptable representation of the response. | |
| **offset** | **Integer**| Index of first returned responsible producers data from all search results. | [optional] [default to 0] |
| **limit** | **Integer**| Number of returned responsible producers data. | [optional] [default to 1000] |

### Return type

[**ResponsibleProducersGET200Response**](ResponsibleProducersGET200Response.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json, application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **422** | Unprocessable Entity |  -  |


## responsibleProducersPOST

> ResponsibleProducerResponse responsibleProducersPOST(accept, contentType, createResponsibleProducerRequest)

Create responsible producer

Use this resource to create a new responsible producer for the compliance of the product with EU regulations. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#dane-teleadresowe-producenta\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#responsible-producers-contact-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ResponsibleProducersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ResponsibleProducersApi apiInstance = new ResponsibleProducersApi(defaultClient);
        String accept = "application/vnd.allegro.public.v1+json"; // String | Acceptable representation of the response.
        String contentType = "application/vnd.allegro.public.v1+json"; // String | Content type of the request body.
        CreateResponsibleProducerRequest createResponsibleProducerRequest = new CreateResponsibleProducerRequest(); // CreateResponsibleProducerRequest | 
        try {
            ResponsibleProducerResponse result = apiInstance.responsibleProducersPOST(accept, contentType, createResponsibleProducerRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ResponsibleProducersApi#responsibleProducersPOST");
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
| **accept** | **String**| Acceptable representation of the response. | |
| **contentType** | **String**| Content type of the request body. | |
| **createResponsibleProducerRequest** | [**CreateResponsibleProducerRequest**](CreateResponsibleProducerRequest.md)|  | |

### Return type

[**ResponsibleProducerResponse**](ResponsibleProducerResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json, application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Created |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **422** | Unprocessable Entity |  -  |


## responsibleProducersPUT

> ResponsibleProducerResponse responsibleProducersPUT(id, accept, contentType, updateResponsibleProducerRequest)

Update responsible producer

Use this resource to update the responsible producer for the compliance of the product with EU regulations. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#dane-teleadresowe-producenta\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#responsible-producers-contact-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ResponsibleProducersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ResponsibleProducersApi apiInstance = new ResponsibleProducersApi(defaultClient);
        UUID id = UUID.randomUUID(); // UUID | Responsible producer ID.
        String accept = "application/vnd.allegro.public.v1+json"; // String | Acceptable representation of the response.
        String contentType = "application/vnd.allegro.public.v1+json"; // String | Content type of the request body.
        UpdateResponsibleProducerRequest updateResponsibleProducerRequest = new UpdateResponsibleProducerRequest(); // UpdateResponsibleProducerRequest | 
        try {
            ResponsibleProducerResponse result = apiInstance.responsibleProducersPUT(id, accept, contentType, updateResponsibleProducerRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ResponsibleProducersApi#responsibleProducersPUT");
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
| **id** | **UUID**| Responsible producer ID. | |
| **accept** | **String**| Acceptable representation of the response. | |
| **contentType** | **String**| Content type of the request body. | |
| **updateResponsibleProducerRequest** | [**UpdateResponsibleProducerRequest**](UpdateResponsibleProducerRequest.md)|  | |

### Return type

[**ResponsibleProducerResponse**](ResponsibleProducerResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json, application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **422** | Unprocessable Entity |  -  |

