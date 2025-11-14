# ResponsiblePersonsApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**responsiblePersonsGET**](ResponsiblePersonsApi.md#responsiblePersonsGET) | **GET** /sale/responsible-persons | Get the list of responsible persons |
| [**responsiblePersonsPOST**](ResponsiblePersonsApi.md#responsiblePersonsPOST) | **POST** /sale/responsible-persons | Create responsible person |
| [**responsiblePersonsPUT**](ResponsiblePersonsApi.md#responsiblePersonsPUT) | **PUT** /sale/responsible-persons/{id} | Update responsible person |



## responsiblePersonsGET

> ResponsiblePersonsGET200Response responsiblePersonsGET(accept, offset, limit)

Get the list of responsible persons

Use this resource to get a list of responsible persons for the compliance of the product with EU regulations. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#osoba-odpowiedzialna-za-zgodnosc-produktu-z-przepisami-unijnymi\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#responsible-persons-for-the-compliance-of-the-product-with-eu-regulations\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ResponsiblePersonsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ResponsiblePersonsApi apiInstance = new ResponsiblePersonsApi(defaultClient);
        String accept = "application/vnd.allegro.public.v1+json"; // String | Acceptable representation of the response.
        Integer offset = 0; // Integer | Index of first returned responsible persons data from all search results.
        Integer limit = 1000; // Integer | Number of returned responsible persons data.
        try {
            ResponsiblePersonsGET200Response result = apiInstance.responsiblePersonsGET(accept, offset, limit);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ResponsiblePersonsApi#responsiblePersonsGET");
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
| **offset** | **Integer**| Index of first returned responsible persons data from all search results. | [optional] [default to 0] |
| **limit** | **Integer**| Number of returned responsible persons data. | [optional] [default to 1000] |

### Return type

[**ResponsiblePersonsGET200Response**](ResponsiblePersonsGET200Response.md)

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


## responsiblePersonsPOST

> ResponsiblePersonResponse responsiblePersonsPOST(accept, contentType, createResponsiblePersonRequest)

Create responsible person

Use this resource to create a new responsible person for the compliance of the product with EU regulations. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#osoba-odpowiedzialna-za-zgodnosc-produktu-z-przepisami-unijnymi\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#responsible-persons-for-the-compliance-of-the-product-with-eu-regulations\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ResponsiblePersonsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ResponsiblePersonsApi apiInstance = new ResponsiblePersonsApi(defaultClient);
        String accept = "application/vnd.allegro.public.v1+json"; // String | Acceptable representation of the response.
        String contentType = "application/vnd.allegro.public.v1+json"; // String | Content type of the request body.
        CreateResponsiblePersonRequest createResponsiblePersonRequest = new CreateResponsiblePersonRequest(); // CreateResponsiblePersonRequest | 
        try {
            ResponsiblePersonResponse result = apiInstance.responsiblePersonsPOST(accept, contentType, createResponsiblePersonRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ResponsiblePersonsApi#responsiblePersonsPOST");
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
| **createResponsiblePersonRequest** | [**CreateResponsiblePersonRequest**](CreateResponsiblePersonRequest.md)|  | |

### Return type

[**ResponsiblePersonResponse**](ResponsiblePersonResponse.md)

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


## responsiblePersonsPUT

> ResponsiblePersonResponse responsiblePersonsPUT(id, accept, contentType, updateResponsiblePersonRequest)

Update responsible person

Use this resource to update the responsible person for the compliance of the product with EU regulations. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#osoba-odpowiedzialna-za-zgodnosc-produktu-z-przepisami-unijnymi\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#responsible-persons-for-the-compliance-of-the-product-with-eu-regulations\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ResponsiblePersonsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ResponsiblePersonsApi apiInstance = new ResponsiblePersonsApi(defaultClient);
        UUID id = UUID.randomUUID(); // UUID | Responsible person ID.
        String accept = "application/vnd.allegro.public.v1+json"; // String | Acceptable representation of the response.
        String contentType = "application/vnd.allegro.public.v1+json"; // String | Content type of the request body.
        UpdateResponsiblePersonRequest updateResponsiblePersonRequest = new UpdateResponsiblePersonRequest(); // UpdateResponsiblePersonRequest | 
        try {
            ResponsiblePersonResponse result = apiInstance.responsiblePersonsPUT(id, accept, contentType, updateResponsiblePersonRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ResponsiblePersonsApi#responsiblePersonsPUT");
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
| **id** | **UUID**| Responsible person ID. | |
| **accept** | **String**| Acceptable representation of the response. | |
| **contentType** | **String**| Content type of the request body. | |
| **updateResponsiblePersonRequest** | [**UpdateResponsiblePersonRequest**](UpdateResponsiblePersonRequest.md)|  | |

### Return type

[**ResponsiblePersonResponse**](ResponsiblePersonResponse.md)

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

