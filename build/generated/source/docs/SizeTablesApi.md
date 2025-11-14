# SizeTablesApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createTableUsingPOST**](SizeTablesApi.md#createTableUsingPOST) | **POST** /sale/size-tables | Create a size table |
| [**getTableUsingGET**](SizeTablesApi.md#getTableUsingGET) | **GET** /sale/size-tables/{tableId} | Get a size table |
| [**getTablesTemplatesUsingGET**](SizeTablesApi.md#getTablesTemplatesUsingGET) | **GET** /sale/size-tables-templates | Get the size tables templates |
| [**getTablesUsingGET**](SizeTablesApi.md#getTablesUsingGET) | **GET** /sale/size-tables | Get the user&#39;s size tables |
| [**modifyTableUsingPUT**](SizeTablesApi.md#modifyTableUsingPUT) | **PUT** /sale/size-tables/{tableId} | Update a size table |



## createTableUsingPOST

> PublicTableDto createTableUsingPOST(sizeTablePostRequest)

Create a size table

Use this resource to create size table. Read more: &lt;a href&#x3D;\&quot;../../news/tabele-rozmiarow-zmieniamy-istniejacy-zasob-i-dodajemy-nowe-zasoby-do-ich-obslugi-k1nyd21A4fP\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/size-tables-we-change-the-existing-resource-and-add-new-resources-to-handle-them-jn91bynlbC9\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.SizeTablesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        SizeTablesApi apiInstance = new SizeTablesApi(defaultClient);
        SizeTablePostRequest sizeTablePostRequest = new SizeTablePostRequest(); // SizeTablePostRequest | Size table details
        try {
            PublicTableDto result = apiInstance.createTableUsingPOST(sizeTablePostRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling SizeTablesApi#createTableUsingPOST");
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
| **sizeTablePostRequest** | [**SizeTablePostRequest**](SizeTablePostRequest.md)| Size table details | |

### Return type

[**PublicTableDto**](PublicTableDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Size table created successfully |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |


## getTableUsingGET

> PublicTableDto getTableUsingGET(tableId)

Get a size table

Use this resource to get selected size table. Read more: &lt;a href&#x3D;\&quot;../../news/tabele-rozmiarow-w-rest-api-LRV05q2dGtV\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/size-tables-in-rest-api-D7KP4DE1BH3\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.SizeTablesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        SizeTablesApi apiInstance = new SizeTablesApi(defaultClient);
        String tableId = "tableId_example"; // String | Table identifier.
        try {
            PublicTableDto result = apiInstance.getTableUsingGET(tableId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling SizeTablesApi#getTableUsingGET");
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
| **tableId** | **String**| Table identifier. | |

### Return type

[**PublicTableDto**](PublicTableDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Size table returned successfully |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |


## getTablesTemplatesUsingGET

> SizeTableTemplatesResponse getTablesTemplatesUsingGET()

Get the size tables templates

Use this resource to get all size tables templates. Read more: &lt;a href&#x3D;\&quot;../../news/tabele-rozmiarow-zmieniamy-istniejacy-zasob-i-dodajemy-nowe-zasoby-do-ich-obslugi-k1nyd21A4fP\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/size-tables-we-change-the-existing-resource-and-add-new-resources-to-handle-them-jn91bynlbC9\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.SizeTablesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        SizeTablesApi apiInstance = new SizeTablesApi(defaultClient);
        try {
            SizeTableTemplatesResponse result = apiInstance.getTablesTemplatesUsingGET();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling SizeTablesApi#getTablesTemplatesUsingGET");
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

[**SizeTableTemplatesResponse**](SizeTableTemplatesResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Size tables templates returned successfully |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |


## getTablesUsingGET

> PublicTablesDto getTablesUsingGET()

Get the user&#39;s size tables

Use this resource to get all size tables assigned to a seller account. Read more: &lt;a href&#x3D;\&quot;../../news/tabele-rozmiarow-w-rest-api-LRV05q2dGtV\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/size-tables-in-rest-api-D7KP4DE1BH3\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.SizeTablesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        SizeTablesApi apiInstance = new SizeTablesApi(defaultClient);
        try {
            PublicTablesDto result = apiInstance.getTablesUsingGET();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling SizeTablesApi#getTablesUsingGET");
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

[**PublicTablesDto**](PublicTablesDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Size tables returned successfully |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |


## modifyTableUsingPUT

> PublicTableDto modifyTableUsingPUT(tableId, sizeTablePutRequest)

Update a size table

Use this resource to update selected size table. Read more: &lt;a href&#x3D;\&quot;../../news/tabele-rozmiarow-zmieniamy-istniejacy-zasob-i-dodajemy-nowe-zasoby-do-ich-obslugi-k1nyd21A4fP\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/size-tables-we-change-the-existing-resource-and-add-new-resources-to-handle-them-jn91bynlbC9\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.SizeTablesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        SizeTablesApi apiInstance = new SizeTablesApi(defaultClient);
        String tableId = "tableId_example"; // String | Table identifier.
        SizeTablePutRequest sizeTablePutRequest = new SizeTablePutRequest(); // SizeTablePutRequest | Size table details
        try {
            PublicTableDto result = apiInstance.modifyTableUsingPUT(tableId, sizeTablePutRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling SizeTablesApi#modifyTableUsingPUT");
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
| **tableId** | **String**| Table identifier. | |
| **sizeTablePutRequest** | [**SizeTablePutRequest**](SizeTablePutRequest.md)| Size table details | |

### Return type

[**PublicTableDto**](PublicTableDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Size table updated successfully |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |

