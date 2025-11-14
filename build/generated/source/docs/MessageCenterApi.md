# MessageCenterApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**changeReadFlagOnThreadPUT**](MessageCenterApi.md#changeReadFlagOnThreadPUT) | **PUT** /messaging/threads/{threadId}/read | Mark a particular thread as read |
| [**deleteMessageDELETE**](MessageCenterApi.md#deleteMessageDELETE) | **DELETE** /messaging/messages/{messageId} | Delete single message |
| [**downloadAttachmentGET**](MessageCenterApi.md#downloadAttachmentGET) | **GET** /messaging/message-attachments/{attachmentId} | Download attachment |
| [**getMessageGET**](MessageCenterApi.md#getMessageGET) | **GET** /messaging/messages/{messageId} | Get single message |
| [**getThreadGET**](MessageCenterApi.md#getThreadGET) | **GET** /messaging/threads/{threadId} | Get user thread |
| [**listMessagesGET**](MessageCenterApi.md#listMessagesGET) | **GET** /messaging/threads/{threadId}/messages | List messages in thread |
| [**listThreadsGET**](MessageCenterApi.md#listThreadsGET) | **GET** /messaging/threads | List user threads |
| [**newAttachmentDeclarationPOST**](MessageCenterApi.md#newAttachmentDeclarationPOST) | **POST** /messaging/message-attachments | Add attachment declaration |
| [**newMessageInThreadPOST**](MessageCenterApi.md#newMessageInThreadPOST) | **POST** /messaging/threads/{threadId}/messages | Write a new message in thread |
| [**newMessagePOST**](MessageCenterApi.md#newMessagePOST) | **POST** /messaging/messages | Write a new message |
| [**uploadAttachmentPUT**](MessageCenterApi.md#uploadAttachmentPUT) | **PUT** /messaging/message-attachments/{attachmentId} | Upload attachment binary data |



## changeReadFlagOnThreadPUT

> Thread changeReadFlagOnThreadPUT(threadId, threadReadFlag)

Mark a particular thread as read

Use this resource to mark thread with provided identifier as read. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#szczegolowe-informacje-o-wiadomosci\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#information-about-a-particular-message\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.MessageCenterApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        MessageCenterApi apiInstance = new MessageCenterApi(defaultClient);
        String threadId = "threadId_example"; // String | Identifier of thread to be marked.
        ThreadReadFlag threadReadFlag = new ThreadReadFlag(); // ThreadReadFlag | Updated read flag
        try {
            Thread result = apiInstance.changeReadFlagOnThreadPUT(threadId, threadReadFlag);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling MessageCenterApi#changeReadFlagOnThreadPUT");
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
| **threadId** | **String**| Identifier of thread to be marked. | |
| **threadReadFlag** | [**ThreadReadFlag**](ThreadReadFlag.md)| Updated read flag | |

### Return type

[**Thread**](Thread.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Thread marked as read successfully |  -  |
| **401** | User not authorized |  -  |
| **403** | User not allowed to update thread read flag |  -  |
| **404** | Thread not found |  -  |
| **422** | Validation errors - missing flag in the request body |  -  |


## deleteMessageDELETE

> deleteMessageDELETE(messageId)

Delete single message

Use this resource to delete message with provided identifier. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#usuniecie-wiadomosci\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#delete-a-message\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.MessageCenterApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        MessageCenterApi apiInstance = new MessageCenterApi(defaultClient);
        String messageId = "messageId_example"; // String | Identifier of the message to delete.
        try {
            apiInstance.deleteMessageDELETE(messageId);
        } catch (ApiException e) {
            System.err.println("Exception when calling MessageCenterApi#deleteMessageDELETE");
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
| **messageId** | **String**| Identifier of the message to delete. | |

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
| **204** | Message successfully deleted |  -  |
| **401** | User not authorized |  -  |
| **403** | User not allowed to delete particular message |  -  |
| **404** | Message not found |  -  |


## downloadAttachmentGET

> File downloadAttachmentGET(attachmentId)

Download attachment

Use this resource to download attachment with provided identifier. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#pobranie-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#attachment-related-to-the-message\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.MessageCenterApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        MessageCenterApi apiInstance = new MessageCenterApi(defaultClient);
        String attachmentId = "attachmentId_example"; // String | Identifier of the attachment that will be downloaded.
        try {
            File result = apiInstance.downloadAttachmentGET(attachmentId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling MessageCenterApi#downloadAttachmentGET");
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
| **attachmentId** | **String**| Identifier of the attachment that will be downloaded. | |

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
| **200** | Attachment file returned successfully |  * Content-Disposition -  <br>  * Content-Type -  <br>  |
| **401** | User not authorized |  -  |
| **404** | Attachment not found |  -  |


## getMessageGET

> Message getMessageGET(messageId)

Get single message

Use this resource to get message with provided identifier. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#szczegolowe-informacje-o-wiadomosci\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#information-about-a-particular-message\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.MessageCenterApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        MessageCenterApi apiInstance = new MessageCenterApi(defaultClient);
        String messageId = "messageId_example"; // String | Identifier of message to be returned.
        try {
            Message result = apiInstance.getMessageGET(messageId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling MessageCenterApi#getMessageGET");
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
| **messageId** | **String**| Identifier of message to be returned. | |

### Return type

[**Message**](Message.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Message returned successfully |  -  |
| **401** | User not authorized |  -  |
| **404** | Message not found |  -  |


## getThreadGET

> Thread getThreadGET(threadId)

Get user thread

Use this resource to get thread with provided identifier. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#szczegolowe-informacje-o-danym-watku\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#information-about-a-particular-thread\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.MessageCenterApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        MessageCenterApi apiInstance = new MessageCenterApi(defaultClient);
        String threadId = "threadId_example"; // String | Identifier of thread to get.
        try {
            Thread result = apiInstance.getThreadGET(threadId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling MessageCenterApi#getThreadGET");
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
| **threadId** | **String**| Identifier of thread to get. | |

### Return type

[**Thread**](Thread.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Thread returned successfully |  -  |
| **401** | User not authorized |  -  |
| **404** | Thread not found |  -  |


## listMessagesGET

> MessagesList listMessagesGET(threadId, limit, offset, before, after)

List messages in thread

Use this resource to list messages in thread with provided identifier. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#lista-wiadomosci-dla-wybranego-watku\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#list-of-the-messages-for-the-particular-thread\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.MessageCenterApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        MessageCenterApi apiInstance = new MessageCenterApi(defaultClient);
        String threadId = "threadId_example"; // String | Identifier of thread to get messages from.
        Integer limit = 20; // Integer | The maximum number of messages returned in the response.
        Long offset = 0L; // Long | Index of the first returned message from all results.
        OffsetDateTime before = OffsetDateTime.parse("2020-11-13T12:45:20.818Z"); // OffsetDateTime | Message creation date before filter parameter (exclusive) - cannot be used with offset.
        OffsetDateTime after = OffsetDateTime.parse("2020-11-13T12:45:20.818Z"); // OffsetDateTime | Message creation date after filter parameter (exclusive).
        try {
            MessagesList result = apiInstance.listMessagesGET(threadId, limit, offset, before, after);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling MessageCenterApi#listMessagesGET");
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
| **threadId** | **String**| Identifier of thread to get messages from. | |
| **limit** | **Integer**| The maximum number of messages returned in the response. | [optional] [default to 20] |
| **offset** | **Long**| Index of the first returned message from all results. | [optional] [default to 0] |
| **before** | **OffsetDateTime**| Message creation date before filter parameter (exclusive) - cannot be used with offset. | [optional] |
| **after** | **OffsetDateTime**| Message creation date after filter parameter (exclusive). | [optional] |

### Return type

[**MessagesList**](MessagesList.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Thread message list returned successfully |  -  |
| **401** | User not authorized |  -  |
| **403** | User not allowed to list messages in selected thread |  -  |
| **404** | Thread not found |  -  |
| **422** | Incorrect limit, offset, after or before |  -  |


## listThreadsGET

> ThreadsList listThreadsGET(limit, offset)

List user threads

Use this resource to get the list of user threads sorted by last message date, starting from newest. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#lista-watkow-na-koncie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#list-of-threads\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.MessageCenterApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        MessageCenterApi apiInstance = new MessageCenterApi(defaultClient);
        Integer limit = 20; // Integer | The maximum number of threads returned in the response.
        Long offset = 0L; // Long | Index of the first returned thread from all results.
        try {
            ThreadsList result = apiInstance.listThreadsGET(limit, offset);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling MessageCenterApi#listThreadsGET");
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
| **limit** | **Integer**| The maximum number of threads returned in the response. | [optional] [default to 20] |
| **offset** | **Long**| Index of the first returned thread from all results. | [optional] [default to 0] |

### Return type

[**ThreadsList**](ThreadsList.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **401** | User not authorized |  -  |
| **422** | Incorrect limit or offset |  -  |


## newAttachmentDeclarationPOST

> MessageAttachmentId newAttachmentDeclarationPOST(newAttachmentDeclaration)

Add attachment declaration

Use this resource to add attachment declaration before uploading. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#deklaracja-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#attachment-declaration\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.MessageCenterApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        MessageCenterApi apiInstance = new MessageCenterApi(defaultClient);
        NewAttachmentDeclaration newAttachmentDeclaration = new NewAttachmentDeclaration(); // NewAttachmentDeclaration | 
        try {
            MessageAttachmentId result = apiInstance.newAttachmentDeclarationPOST(newAttachmentDeclaration);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling MessageCenterApi#newAttachmentDeclarationPOST");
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
| **newAttachmentDeclaration** | [**NewAttachmentDeclaration**](NewAttachmentDeclaration.md)|  | |

### Return type

[**MessageAttachmentId**](MessageAttachmentId.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Attachment declaration successfully added |  -  |
| **401** | User not authorized |  -  |
| **415** | Unsupported mime type |  -  |
| **422** | Validation errors |  -  |


## newMessageInThreadPOST

> Message newMessageInThreadPOST(threadId, newMessageInThread)

Write a new message in thread

Use this resource to write new message in existing thread. This resource is rate limited to 1 request per second for a user. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#nowa-wiadomosc\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#add-a-new-message\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.MessageCenterApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        MessageCenterApi apiInstance = new MessageCenterApi(defaultClient);
        String threadId = "threadId_example"; // String | Identifier of thread to write message to.
        NewMessageInThread newMessageInThread = new NewMessageInThread(); // NewMessageInThread | 
        try {
            Message result = apiInstance.newMessageInThreadPOST(threadId, newMessageInThread);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling MessageCenterApi#newMessageInThreadPOST");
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
| **threadId** | **String**| Identifier of thread to write message to. | |
| **newMessageInThread** | [**NewMessageInThread**](NewMessageInThread.md)|  | |

### Return type

[**Message**](Message.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Message in thread successfully written |  -  |
| **401** | User not authorized |  -  |
| **403** | User not allowed to list messages in selected thread |  -  |
| **404** | Thread not found |  -  |
| **422** | Validation errors |  -  |


## newMessagePOST

> Message newMessagePOST(newMessage)

Write a new message

Use this resource to write new message to recipient. This resource is rate limited to 1 request per second for a user. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#nowa-wiadomosc\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#add-a-new-message\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.MessageCenterApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        MessageCenterApi apiInstance = new MessageCenterApi(defaultClient);
        NewMessage newMessage = new NewMessage(); // NewMessage | Object representing new message.
        try {
            Message result = apiInstance.newMessagePOST(newMessage);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling MessageCenterApi#newMessagePOST");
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
| **newMessage** | [**NewMessage**](NewMessage.md)| Object representing new message. | |

### Return type

[**Message**](Message.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Message successfully written |  -  |
| **401** | Authentication required |  -  |
| **422** | Validation errors |  -  |


## uploadAttachmentPUT

> MessageAttachmentId uploadAttachmentPUT(attachmentId, body)

Upload attachment binary data

Use this resource to upload attachment using identifier that was declared. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#dodanie-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#add-an-attachment\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.MessageCenterApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        MessageCenterApi apiInstance = new MessageCenterApi(defaultClient);
        String attachmentId = "attachmentId_example"; // String | The identifier of attachment that will be uploaded.
        File body = new File("/path/to/file"); // File | 
        try {
            MessageAttachmentId result = apiInstance.uploadAttachmentPUT(attachmentId, body);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling MessageCenterApi#uploadAttachmentPUT");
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
| **attachmentId** | **String**| The identifier of attachment that will be uploaded. | |
| **body** | **File**|  | |

### Return type

[**MessageAttachmentId**](MessageAttachmentId.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: image/png, image/gif, image/bmp, image/tiff, image/jpeg, application/pdf
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Attachment succesfully uploaded. |  -  |
| **401** | User not authorized |  -  |
| **403** | User does not have |  -  |
| **404** | Attachment declaration not found |  -  |
| **413** | Exceeded size limit |  -  |
| **415** | Unsupported mime type |  -  |

