# DisputesApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**addMessageToDisputeUsingPOST**](DisputesApi.md#addMessageToDisputeUsingPOST) | **POST** /sale/disputes/{disputeId}/messages | Add a message to a dispute |
| [**createAnAttachmentUsingPOST**](DisputesApi.md#createAnAttachmentUsingPOST) | **POST** /sale/dispute-attachments | Create an attachment declaration. Use the Post Purchase Issues API instead |
| [**getAttachmentUsingGET**](DisputesApi.md#getAttachmentUsingGET) | **GET** /sale/dispute-attachments/{attachmentId} | Get an attachment |
| [**getDisputeUsingGET**](DisputesApi.md#getDisputeUsingGET) | **GET** /sale/disputes/{disputeId} | Get a single dispute. Use the Post Purchase Issues API instead |
| [**getListOfDisputesUsingGET**](DisputesApi.md#getListOfDisputesUsingGET) | **GET** /sale/disputes | Get the user&#39;s disputes. Use the Post Purchase Issues API instead |
| [**getMessagesFromDisputeUsingGET**](DisputesApi.md#getMessagesFromDisputeUsingGET) | **GET** /sale/disputes/{disputeId}/messages | Get the messages within a dispute. Use the Post Purchase Issues API instead |
| [**uploadDisputeAttachmentUsingPUT**](DisputesApi.md#uploadDisputeAttachmentUsingPUT) | **PUT** /sale/dispute-attachments/{attachmentId} | Upload a dispute message attachment. Use the Post Purchase Issues API instead |



## addMessageToDisputeUsingPOST

> DisputeMessage addMessageToDisputeUsingPOST(disputeId, messageRequest)

Add a message to a dispute

Use this resource to post a message in certain dispute. At least one of fields: &#39;text&#39;, &#39;attachment&#39; has to be present. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#nowa-wiadomosc-w-dyskusji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#add-a-new-message-in-the-discussion\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.DisputesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        DisputesApi apiInstance = new DisputesApi(defaultClient);
        UUID disputeId = UUID.randomUUID(); // UUID | Dispute identifier.
        MessageRequest messageRequest = new MessageRequest(); // MessageRequest | Message request
        try {
            DisputeMessage result = apiInstance.addMessageToDisputeUsingPOST(disputeId, messageRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DisputesApi#addMessageToDisputeUsingPOST");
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
| **disputeId** | **UUID**| Dispute identifier. | |
| **messageRequest** | [**MessageRequest**](MessageRequest.md)| Message request | |

### Return type

[**DisputeMessage**](DisputeMessage.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | CREATED |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **409** | Dispute is in a state that forbids adding new messages |  -  |
| **422** | Unprocessable Entity |  -  |


## createAnAttachmentUsingPOST

> DisputeAttachmentId createAnAttachmentUsingPOST(attachmentDeclaration)

Create an attachment declaration. Use the Post Purchase Issues API instead

Use this resource to post an attachment declaration. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#deklaracja-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#attachment-declaration\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.DisputesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        DisputesApi apiInstance = new DisputesApi(defaultClient);
        AttachmentDeclaration attachmentDeclaration = new AttachmentDeclaration(); // AttachmentDeclaration | A detailed declaration of a file to be uploaded
        try {
            DisputeAttachmentId result = apiInstance.createAnAttachmentUsingPOST(attachmentDeclaration);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DisputesApi#createAnAttachmentUsingPOST");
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
| **attachmentDeclaration** | [**AttachmentDeclaration**](AttachmentDeclaration.md)| A detailed declaration of a file to be uploaded | |

### Return type

[**DisputeAttachmentId**](DisputeAttachmentId.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | CREATED |  * Location - The location URI points to a resource that will display the status of the asynchronous processing. <br>  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **422** | Unprocessable Entity |  -  |


## getAttachmentUsingGET

> File getAttachmentUsingGET(attachmentId)

Get an attachment

Use this resource to get an attachment. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#pobranie-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#attachment-related-to-the-discussion\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.DisputesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        DisputesApi apiInstance = new DisputesApi(defaultClient);
        UUID attachmentId = UUID.randomUUID(); // UUID | Attachment identifier.
        try {
            File result = apiInstance.getAttachmentUsingGET(attachmentId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DisputesApi#getAttachmentUsingGET");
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
| **attachmentId** | **UUID**| Attachment identifier. | |

### Return type

[**File**](File.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: */*


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |


## getDisputeUsingGET

> Dispute getDisputeUsingGET(disputeId)

Get a single dispute. Use the Post Purchase Issues API instead

Use this resource to get a single dispute. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#szczegolowe-informacje-o-dyskusji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#information-about-a-particular-discussion\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.DisputesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        DisputesApi apiInstance = new DisputesApi(defaultClient);
        UUID disputeId = UUID.randomUUID(); // UUID | Dispute identifier.
        try {
            Dispute result = apiInstance.getDisputeUsingGET(disputeId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DisputesApi#getDisputeUsingGET");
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
| **disputeId** | **UUID**| Dispute identifier. | |

### Return type

[**Dispute**](Dispute.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |


## getListOfDisputesUsingGET

> DisputeListResponse getListOfDisputesUsingGET(checkoutFormId, limit, offset, status)

Get the user&#39;s disputes. Use the Post Purchase Issues API instead

Use this resource to get the list of your disputes ordered by descending opened date. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#dyskusje-na-koncie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#all-discussions\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.DisputesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        DisputesApi apiInstance = new DisputesApi(defaultClient);
        UUID checkoutFormId = UUID.fromString("29738e61-7f6a-11e8-ac45-09db60ede9d6"); // UUID | Checkout form identifier.
        Integer limit = 10; // Integer | The maximum number of disputes in a response.
        Integer offset = 0; // Integer | Index of first returned dispute.
        List<String> status = Arrays.asList(); // List<String> | Filter disputes with given set of statuses.
        try {
            DisputeListResponse result = apiInstance.getListOfDisputesUsingGET(checkoutFormId, limit, offset, status);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DisputesApi#getListOfDisputesUsingGET");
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
| **checkoutFormId** | **UUID**| Checkout form identifier. | [optional] |
| **limit** | **Integer**| The maximum number of disputes in a response. | [optional] [default to 10] |
| **offset** | **Integer**| Index of first returned dispute. | [optional] [default to 0] |
| **status** | [**List&lt;String&gt;**](String.md)| Filter disputes with given set of statuses. | [optional] [enum: CLOSED, ONGOING, UNRESOLVED] |

### Return type

[**DisputeListResponse**](DisputeListResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **401** | Unauthorized |  -  |
| **404** | Not Found |  -  |
| **422** | Unprocessable Entity |  -  |


## getMessagesFromDisputeUsingGET

> DisputeMessageList getMessagesFromDisputeUsingGET(disputeId, limit, offset)

Get the messages within a dispute. Use the Post Purchase Issues API instead

Use this resource to get the list of messages within dispute. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#wiadomosci-z-dyskusji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#all-messages-within-a-discussion\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.DisputesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        DisputesApi apiInstance = new DisputesApi(defaultClient);
        UUID disputeId = UUID.randomUUID(); // UUID | Dispute identifier.
        Integer limit = 10; // Integer | The maximum number of messages within dispute returned in a response.
        Integer offset = 0; // Integer | Index of first returned message within dispute.
        try {
            DisputeMessageList result = apiInstance.getMessagesFromDisputeUsingGET(disputeId, limit, offset);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DisputesApi#getMessagesFromDisputeUsingGET");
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
| **disputeId** | **UUID**| Dispute identifier. | |
| **limit** | **Integer**| The maximum number of messages within dispute returned in a response. | [optional] [default to 10] |
| **offset** | **Integer**| Index of first returned message within dispute. | [optional] [default to 0] |

### Return type

[**DisputeMessageList**](DisputeMessageList.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |


## uploadDisputeAttachmentUsingPUT

> uploadDisputeAttachmentUsingPUT(attachmentId, body)

Upload a dispute message attachment. Use the Post Purchase Issues API instead

Upload a dispute message attachment. This operation should be used after creating an attachment declaration with *POST /sale/dispute-attachments* **Important!** You can find the URL address to upload the file to our server in the *Location* response header of *POST /sale/dispute-attachments*. The URL is unique and one-time. As its format may change in time, you should always use the address from the header. Do not compose the address on your own. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#dodanie-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#adding-an-attachment\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.DisputesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        DisputesApi apiInstance = new DisputesApi(defaultClient);
        UUID attachmentId = UUID.randomUUID(); // UUID | Attachment identifier.
        File body = new File("/path/to/file"); // File | 
        try {
            apiInstance.uploadDisputeAttachmentUsingPUT(attachmentId, body);
        } catch (ApiException e) {
            System.err.println("Exception when calling DisputesApi#uploadDisputeAttachmentUsingPUT");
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
| **attachmentId** | **UUID**| Attachment identifier. | |
| **body** | **File**|  | |

### Return type

null (empty response body)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: image/png, image/gif, image/bmp, image/tiff, image/jpeg, application/pdf
- **Accept**: Not defined


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | File uploaded correctly |  -  |
| **400** | Syntactically incorrect request |  -  |
| **401** | Invalid or missing bearer token |  -  |
| **413** | File is too big |  -  |
| **415** | Unsupported media type |  -  |
| **422** | Unprocessable Entity |  -  |

