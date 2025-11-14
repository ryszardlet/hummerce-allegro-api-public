# AdvanceShipNoticesApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**cancelAdvanceShipNotice**](AdvanceShipNoticesApi.md#cancelAdvanceShipNotice) | **PUT** /fulfillment/advance-ship-notices/{id}/cancel | Cancel Advance Ship Notice |
| [**createAdvanceShipNotice**](AdvanceShipNoticesApi.md#createAdvanceShipNotice) | **POST** /fulfillment/advance-ship-notices | Create an Advance Ship Notice |
| [**deleteAdvanceShipNotice**](AdvanceShipNoticesApi.md#deleteAdvanceShipNotice) | **DELETE** /fulfillment/advance-ship-notices/{id} | Delete Advance Ship Notice |
| [**getAdvanceShipNotice**](AdvanceShipNoticesApi.md#getAdvanceShipNotice) | **GET** /fulfillment/advance-ship-notices/{id} | Get single Advance Ship Notice |
| [**getAdvanceShipNoticeLabels**](AdvanceShipNoticesApi.md#getAdvanceShipNoticeLabels) | **GET** /fulfillment/advance-ship-notices/{id}/labels | Get labels for Advance Ship Notice |
| [**getAdvanceShipNoticeReceivingState**](AdvanceShipNoticesApi.md#getAdvanceShipNoticeReceivingState) | **GET** /fulfillment/advance-ship-notices/{id}/receiving-state | Check current state and details of Advance Ship Notice receiving |
| [**getAdvanceShipNotices**](AdvanceShipNoticesApi.md#getAdvanceShipNotices) | **GET** /fulfillment/advance-ship-notices | Get list of Advance Ship Notices |
| [**getSubmitCommand**](AdvanceShipNoticesApi.md#getSubmitCommand) | **GET** /fulfillment/submit-commands/{command-id} | Get submit status |
| [**submitCommand**](AdvanceShipNoticesApi.md#submitCommand) | **PUT** /fulfillment/submit-commands/{command-id} | Submit the Advance Ship Notice |
| [**updateAdvanceShipNotice**](AdvanceShipNoticesApi.md#updateAdvanceShipNotice) | **PUT** /fulfillment/advance-ship-notices/{id} | Update Advance Ship Notice |
| [**updateSubmittedAdvanceShipNotice**](AdvanceShipNoticesApi.md#updateSubmittedAdvanceShipNotice) | **PUT** /fulfillment/advance-ship-notices/{id}/submitted | Update submitted Advance Ship Notice |



## cancelAdvanceShipNotice

> cancelAdvanceShipNotice(id)

Cancel Advance Ship Notice

Use this resource to cancel an Advance Ship Notice in IN_TRANSIT status. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#anuluj-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#cancel-advance-ship-notice\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AdvanceShipNoticesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AdvanceShipNoticesApi apiInstance = new AdvanceShipNoticesApi(defaultClient);
        UUID id = UUID.fromString("0b488a23-bc99-470d-8842-0c585adf2479"); // UUID | An identifier of the Advance Ship Notice to cancel.
        try {
            apiInstance.cancelAdvanceShipNotice(id);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdvanceShipNoticesApi#cancelAdvanceShipNotice");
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
| **id** | **UUID**| An identifier of the Advance Ship Notice to cancel. | [default to 0b488a23-bc99-470d-8842-0c585adf2479] |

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
| **200** | Advance Ship Notice was cancelled. |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **422** | ASN cannot be cancelled - it is not in IN_TRANSIT status. |  -  |


## createAdvanceShipNotice

> CreateAdvanceShipNoticeResponse createAdvanceShipNotice(createAdvanceShipNoticeRequest)

Create an Advance Ship Notice

Use this resource to create an Advance Ship Notice. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#utworz-draft-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#create-a-draft-of-the-advance-ship-notice\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AdvanceShipNoticesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AdvanceShipNoticesApi apiInstance = new AdvanceShipNoticesApi(defaultClient);
        CreateAdvanceShipNoticeRequest createAdvanceShipNoticeRequest = new CreateAdvanceShipNoticeRequest(); // CreateAdvanceShipNoticeRequest | 
        try {
            CreateAdvanceShipNoticeResponse result = apiInstance.createAdvanceShipNotice(createAdvanceShipNoticeRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdvanceShipNoticesApi#createAdvanceShipNotice");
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
| **createAdvanceShipNoticeRequest** | [**CreateAdvanceShipNoticeRequest**](CreateAdvanceShipNoticeRequest.md)|  | |

### Return type

[**CreateAdvanceShipNoticeResponse**](CreateAdvanceShipNoticeResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json, application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Advance Ship Notice created. |  * location - A location to created command (URI). <br>  * etag - A current version of ASN. Use this value in combination with If-Match header to update ASN. <br>  |
| **400** | Invalid request body. |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **422** | Advance Ship Notice cannot be created due to improper input data. |  -  |


## deleteAdvanceShipNotice

> deleteAdvanceShipNotice(id)

Delete Advance Ship Notice

Use this resource to delete an Advance Ship Notice. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#jak-usunac-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#how-to-delete-advance-ship-notice\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AdvanceShipNoticesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AdvanceShipNoticesApi apiInstance = new AdvanceShipNoticesApi(defaultClient);
        UUID id = UUID.fromString("0b488a23-bc99-470d-8842-0c585adf2479"); // UUID | An identifier of the Advance Ship Notice to delete.
        try {
            apiInstance.deleteAdvanceShipNotice(id);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdvanceShipNoticesApi#deleteAdvanceShipNotice");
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
| **id** | **UUID**| An identifier of the Advance Ship Notice to delete. | [default to 0b488a23-bc99-470d-8842-0c585adf2479] |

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
| **204** | Advance Ship Notice was deleted. |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **422** | ASN cannot be deleted - it is not in DRAFT status. |  -  |


## getAdvanceShipNotice

> AdvanceShipNoticeResponse getAdvanceShipNotice(id)

Get single Advance Ship Notice

Use this resource to get an Advance Ship Notice. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#jak-przegladac-utworzone-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#how-to-get-created-advance-ship-notices\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AdvanceShipNoticesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AdvanceShipNoticesApi apiInstance = new AdvanceShipNoticesApi(defaultClient);
        UUID id = UUID.fromString("84529ad2-2265-4e15-b76b-c17025d848f6"); // UUID | The identifier of returned Advance Ship Notice.
        try {
            AdvanceShipNoticeResponse result = apiInstance.getAdvanceShipNotice(id);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdvanceShipNoticesApi#getAdvanceShipNotice");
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
| **id** | **UUID**| The identifier of returned Advance Ship Notice. | |

### Return type

[**AdvanceShipNoticeResponse**](AdvanceShipNoticeResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Returns single Advance Ship Notice. |  * etag - A current version of ASN. Use this value in combination with If-Match header to update ASN. <br>  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |


## getAdvanceShipNoticeLabels

> File getAdvanceShipNoticeLabels(id, accept)

Get labels for Advance Ship Notice

Use this resource to get labels for Advance Ship Notice after being created with \&quot;create labels command\&quot;. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#wygeneruj-oznaczenia-na-kartony\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#create-labels-for-boxes\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AdvanceShipNoticesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AdvanceShipNoticesApi apiInstance = new AdvanceShipNoticesApi(defaultClient);
        UUID id = UUID.fromString("84529ad2-2265-4e15-b76b-c17025d848f6"); // UUID | An identifier of the Advance Ship Notice.
        String accept = "application/pdf"; // String | Content-type of generated labels.
        try {
            File result = apiInstance.getAdvanceShipNoticeLabels(id, accept);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdvanceShipNoticesApi#getAdvanceShipNoticeLabels");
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
| **id** | **UUID**| An identifier of the Advance Ship Notice. | |
| **accept** | **String**| Content-type of generated labels. | [enum: application/pdf, x-application/zpl] |

### Return type

[**File**](File.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/pdf, x-application/zpl


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Returns PDF or ZPL file with labels. |  * content-disposition - The header contains filename directive with indicative file name. <br>  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |


## getAdvanceShipNoticeReceivingState

> ReceivingState getAdvanceShipNoticeReceivingState(id)

Check current state and details of Advance Ship Notice receiving

Use this resource to check the state of Advance Ship Notice receiving in Fulfillment Center in real time. The response contains a receiving progress and information about particular items - their quantities and conditions. While the Advance Ship Notice is in UNPACKING state, report is updated dynamically, which might result in different responses even at short time intervals. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#sprawdz-postep-odbioru-awizo-przez-magazyn\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#check-current-state-and-details-of-advance-ship-notice-receiving\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AdvanceShipNoticesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AdvanceShipNoticesApi apiInstance = new AdvanceShipNoticesApi(defaultClient);
        UUID id = UUID.fromString("712fa46c-7d4a-4ba0-b094-b5d1d4f6155d"); // UUID | An identifier of advance ship notice.
        try {
            ReceivingState result = apiInstance.getAdvanceShipNoticeReceivingState(id);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdvanceShipNoticesApi#getAdvanceShipNoticeReceivingState");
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
| **id** | **UUID**| An identifier of advance ship notice. | [default to 712fa46c-7d4a-4ba0-b094-b5d1d4f6155d] |

### Return type

[**ReceivingState**](ReceivingState.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Returns the state of Advance Ship Notice receiving in Fulfillment Center |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found (ASN doesn&#39;t exist or is in state DRAFT or IN_TRANSIT) |  -  |


## getAdvanceShipNotices

> AdvanceShipNoticeList getAdvanceShipNotices(offset, limit, status)

Get list of Advance Ship Notices

Use this resource to get a list of Advance Ship Notices. The list is ordered by **createdAt** property. Default **offset** is 0, default **limit** is 50. A list can be filtered by statuses. Multiple status query parameters are allowed. In such cases, filters are joined with **OR** logical operator. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#jak-przegladac-utworzone-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#how-to-get-created-advance-ship-notices\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AdvanceShipNoticesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AdvanceShipNoticesApi apiInstance = new AdvanceShipNoticesApi(defaultClient);
        Integer offset = 0; // Integer | The offset of elements in the response.
        Integer limit = 50; // Integer | Maximum number of elements in response.
        List<AdvanceShipNoticeStatus> status = Arrays.asList(); // List<AdvanceShipNoticeStatus> | A status of the Advance Ship Notices in the response.
        try {
            AdvanceShipNoticeList result = apiInstance.getAdvanceShipNotices(offset, limit, status);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdvanceShipNoticesApi#getAdvanceShipNotices");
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
| **offset** | **Integer**| The offset of elements in the response. | [optional] [default to 0] |
| **limit** | **Integer**| Maximum number of elements in response. | [optional] [default to 50] |
| **status** | [**List&lt;AdvanceShipNoticeStatus&gt;**](AdvanceShipNoticeStatus.md)| A status of the Advance Ship Notices in the response. | [optional] |

### Return type

[**AdvanceShipNoticeList**](AdvanceShipNoticeList.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json, application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Returns list of Advance Ship Notices that belong to a seller. |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **422** | Invalid request parameters. |  -  |


## getSubmitCommand

> SubmitCommand getSubmitCommand(commandId)

Get submit status

Use this resource to get submit status of the Advance Ship Notice. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#zakoncz-edycje-i-wyslij-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#finish-editing-and-submit-the-advance-ship-notice\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AdvanceShipNoticesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AdvanceShipNoticesApi apiInstance = new AdvanceShipNoticesApi(defaultClient);
        UUID commandId = UUID.fromString("882202c8-15ab-4a83-aeef-29ea505bf0d0"); // UUID | An identifier of the command.
        try {
            SubmitCommand result = apiInstance.getSubmitCommand(commandId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdvanceShipNoticesApi#getSubmitCommand");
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
| **commandId** | **UUID**| An identifier of the command. | [default to 882202c8-15ab-4a83-aeef-29ea505bf0d0] |

### Return type

[**SubmitCommand**](SubmitCommand.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json, application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Returns command output with status and possible errors. |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **422** | Invalid request parameters. |  -  |


## submitCommand

> SubmitCommand submitCommand(commandId, submitCommand)

Submit the Advance Ship Notice

Use this resource to submit the Advance Ship Notice. After this operation, updates of the Advance Ship Notice are limited to selected properties only. See &lt;a href&#x3D;\&quot;../../documentation#operation/updateSubmittedAdvanceShipNotice\&quot;&gt;PUT /fulfillment/advance-ship-notices/{id}/submitted&lt;/a&gt;. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#zakoncz-edycje-i-wyslij-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#finish-editing-and-submit-the-advance-ship-notice\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AdvanceShipNoticesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AdvanceShipNoticesApi apiInstance = new AdvanceShipNoticesApi(defaultClient);
        UUID commandId = UUID.fromString("725432a9-ae9e-43de-b8c5-7430606a81a4"); // UUID | The identifier of the command.
        SubmitCommand submitCommand = new SubmitCommand(); // SubmitCommand | 
        try {
            SubmitCommand result = apiInstance.submitCommand(commandId, submitCommand);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdvanceShipNoticesApi#submitCommand");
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
| **commandId** | **UUID**| The identifier of the command. | [default to 725432a9-ae9e-43de-b8c5-7430606a81a4] |
| **submitCommand** | [**SubmitCommand**](SubmitCommand.md)|  | |

### Return type

[**SubmitCommand**](SubmitCommand.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json, application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Returns command output with status and possible errors. The command could fail with following error codes:   * ASN_NOT_FOUND - Cannot find ASN with id given in command input.   * COMMAND_FORBIDDEN - Requester has no access to run commands on given ASN.   * INVALID_ASN_STATE - Such command cannot be run on current ASN state e.g. ASN has no shipping information.   * COMMAND_FAILED - Any other error. |  * location - A location to created command (URI). <br>  |
| **401** | Unauthorized |  -  |
| **422** | Invalid request parameters. |  -  |


## updateAdvanceShipNotice

> AdvanceShipNoticeResponse updateAdvanceShipNotice(id, ifMatch, advanceShipNotice)

Update Advance Ship Notice

Use this resource to update an Advance Ship Notice. Any content property update will clear labels property. Use Create labels command to create new labels for provided content. If a client wants to update read-only property, an error is returned (only in cases when sent value will be different than actual on the server). Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#uzupelnij-dane-o-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../one-fulfillment-by-allegro-4R9dXyMPlc9#complete-the-data-of-advance-ship-notice\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AdvanceShipNoticesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AdvanceShipNoticesApi apiInstance = new AdvanceShipNoticesApi(defaultClient);
        UUID id = UUID.fromString("84529ad2-2265-4e15-b76b-c17025d848f6"); // UUID | An identifier of Advance Ship Notice.
        String ifMatch = "123456"; // String | A current version of Advance Ship Notice (e.g. from etag header obtained via get).
        AdvanceShipNotice advanceShipNotice = new AdvanceShipNotice(); // AdvanceShipNotice | 
        try {
            AdvanceShipNoticeResponse result = apiInstance.updateAdvanceShipNotice(id, ifMatch, advanceShipNotice);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdvanceShipNoticesApi#updateAdvanceShipNotice");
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
| **id** | **UUID**| An identifier of Advance Ship Notice. | |
| **ifMatch** | **String**| A current version of Advance Ship Notice (e.g. from etag header obtained via get). | |
| **advanceShipNotice** | [**AdvanceShipNotice**](AdvanceShipNotice.md)|  | |

### Return type

[**AdvanceShipNoticeResponse**](AdvanceShipNoticeResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json, application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Advance Ship Notice updated |  * etag - A current version of ASN. Use this value in combination with If-Match header to update ASN. <br>  |
| **400** | If-match header missing |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **412** | Concurrent modification of ASN |  -  |
| **422** | ASN is invalid or attempting to update read-only property |  -  |


## updateSubmittedAdvanceShipNotice

> AdvanceShipNoticeResponse updateSubmittedAdvanceShipNotice(id, ifMatch, updateSubmittedAdvanceShipNoticeRequest)

Update submitted Advance Ship Notice

Use this resource to update already submitted Advance Ship Notice. Update is allowed only when Advance Ship Notice is in \&quot;IN_TRANSIT\&quot; status. Handling unit&#39;s amount property update clears labels property. Use Create labels command to create new labels for provided content. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#edytuj-zakonczone-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#edit-advance-ship-notice\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AdvanceShipNoticesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AdvanceShipNoticesApi apiInstance = new AdvanceShipNoticesApi(defaultClient);
        UUID id = UUID.fromString("84529ad2-2265-4e15-b76b-c17025d848f6"); // UUID | An identifier of Advance Ship Notice.
        String ifMatch = "123456"; // String | A current version of Advance Ship Notice (e.g. from etag header obtained via get).
        UpdateSubmittedAdvanceShipNoticeRequest updateSubmittedAdvanceShipNoticeRequest = new UpdateSubmittedAdvanceShipNoticeRequest(); // UpdateSubmittedAdvanceShipNoticeRequest | 
        try {
            AdvanceShipNoticeResponse result = apiInstance.updateSubmittedAdvanceShipNotice(id, ifMatch, updateSubmittedAdvanceShipNoticeRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdvanceShipNoticesApi#updateSubmittedAdvanceShipNotice");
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
| **id** | **UUID**| An identifier of Advance Ship Notice. | |
| **ifMatch** | **String**| A current version of Advance Ship Notice (e.g. from etag header obtained via get). | |
| **updateSubmittedAdvanceShipNoticeRequest** | [**UpdateSubmittedAdvanceShipNoticeRequest**](UpdateSubmittedAdvanceShipNoticeRequest.md)|  | |

### Return type

[**AdvanceShipNoticeResponse**](AdvanceShipNoticeResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json, application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Advance Ship Notice updated |  * etag - A current version of ASN. Use this value in combination with If-Match header to update ASN. <br>  |
| **400** | If-match header missing |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **412** | Concurrent modification of ASN |  -  |
| **422** | Validation error |  -  |

