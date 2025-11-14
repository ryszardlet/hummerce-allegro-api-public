# PostPurchaseIssuesApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**addMessageToIssueUsingPOST**](PostPurchaseIssuesApi.md#addMessageToIssueUsingPOST) | **POST** /sale/issues/{issueId}/message | Add a message to an issue |
| [**changeStatusOfIssueUsingPOST**](PostPurchaseIssuesApi.md#changeStatusOfIssueUsingPOST) | **POST** /sale/issues/{issueId}/status | Change status of a claim |
| [**createAnIssueAttachmentUsingPOST**](PostPurchaseIssuesApi.md#createAnIssueAttachmentUsingPOST) | **POST** /sale/issues/attachments | Create an attachment declaration |
| [**getChatFromIssueUsingGET**](PostPurchaseIssuesApi.md#getChatFromIssueUsingGET) | **GET** /sale/issues/{issueId}/chat | Get the messages and state claim changes within a post purchase issue |
| [**getIssueAttachmentUsingGET**](PostPurchaseIssuesApi.md#getIssueAttachmentUsingGET) | **GET** /sale/issues/attachments/{attachmentId} | Get an attachment |
| [**getIssueUsingGET**](PostPurchaseIssuesApi.md#getIssueUsingGET) | **GET** /sale/issues/{issueId} | Get a single dispute or claim |
| [**getListOfIssuesUsingGET**](PostPurchaseIssuesApi.md#getListOfIssuesUsingGET) | **GET** /sale/issues | Get the user&#39;s post purchase issues |
| [**uploadIssueAttachmentUsingPUT**](PostPurchaseIssuesApi.md#uploadIssueAttachmentUsingPUT) | **PUT** /sale/issues/attachments/{attachmentId} | Upload an attachment |



## addMessageToIssueUsingPOST

> PostPurchaseIssueMessage addMessageToIssueUsingPOST(issueId, messageRequest)

Add a message to an issue

Use this resource to post a message in certain issue. At least one of fields: &#39;text&#39;, &#39;attachment&#39; has to be present. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#nowa-wiadomosc-w-dyskusji-lub-reklamacji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#new-message-in-dispute-or-claim\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.PostPurchaseIssuesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        PostPurchaseIssuesApi apiInstance = new PostPurchaseIssuesApi(defaultClient);
        UUID issueId = UUID.randomUUID(); // UUID | Dispute or claim identifier.
        MessageRequest messageRequest = new MessageRequest(); // MessageRequest | Message request
        try {
            PostPurchaseIssueMessage result = apiInstance.addMessageToIssueUsingPOST(issueId, messageRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PostPurchaseIssuesApi#addMessageToIssueUsingPOST");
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
| **issueId** | **UUID**| Dispute or claim identifier. | |
| **messageRequest** | [**MessageRequest**](MessageRequest.md)| Message request | |

### Return type

[**PostPurchaseIssueMessage**](PostPurchaseIssueMessage.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.beta.v1+json
- **Accept**: application/vnd.allegro.beta.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Created |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **409** | Dispute is in a state that forbids adding new messages |  -  |
| **422** | Unprocessable Entity |  -  |


## changeStatusOfIssueUsingPOST

> changeStatusOfIssueUsingPOST(issueId, claimStatusChangeRequest)

Change status of a claim

Change the formal status of a claim, for example accept or reject it. Not a valid operation for disputes. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#zmien-status-reklamacji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#change-claim-status\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.PostPurchaseIssuesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        PostPurchaseIssuesApi apiInstance = new PostPurchaseIssuesApi(defaultClient);
        UUID issueId = UUID.randomUUID(); // UUID | Dispute or claim identifier.
        ClaimStatusChangeRequest claimStatusChangeRequest = new ClaimStatusChangeRequest(); // ClaimStatusChangeRequest | Claim status change
        try {
            apiInstance.changeStatusOfIssueUsingPOST(issueId, claimStatusChangeRequest);
        } catch (ApiException e) {
            System.err.println("Exception when calling PostPurchaseIssuesApi#changeStatusOfIssueUsingPOST");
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
| **issueId** | **UUID**| Dispute or claim identifier. | |
| **claimStatusChangeRequest** | [**ClaimStatusChangeRequest**](ClaimStatusChangeRequest.md)| Claim status change | |

### Return type

null (empty response body)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.beta.v1+json
- **Accept**: Not defined


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Status changed correctly |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |


## createAnIssueAttachmentUsingPOST

> DisputeAttachmentId createAnIssueAttachmentUsingPOST(attachmentDeclaration)

Create an attachment declaration

Use this resource to post an attachment declaration. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#deklaracja-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#attachment-declaration\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.PostPurchaseIssuesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        PostPurchaseIssuesApi apiInstance = new PostPurchaseIssuesApi(defaultClient);
        AttachmentDeclaration attachmentDeclaration = new AttachmentDeclaration(); // AttachmentDeclaration | A detailed declaration of a file to be uploaded
        try {
            DisputeAttachmentId result = apiInstance.createAnIssueAttachmentUsingPOST(attachmentDeclaration);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PostPurchaseIssuesApi#createAnIssueAttachmentUsingPOST");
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

- **Content-Type**: application/vnd.allegro.beta.v1+json
- **Accept**: application/vnd.allegro.beta.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Created |  * Location - The location URI points to a resource that will display the status of the asynchronous processing. <br>  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **422** | Unprocessable Entity |  -  |


## getChatFromIssueUsingGET

> PostPurchaseIssueChatResponse getChatFromIssueUsingGET(issueId, limit, offset)

Get the messages and state claim changes within a post purchase issue

Use this resource to get the list of messages and state changes within a dispute or claim. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#wiadomosci-z-dyskusji-i-reklamacji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#disputes-and-claims-messages\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.PostPurchaseIssuesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        PostPurchaseIssuesApi apiInstance = new PostPurchaseIssuesApi(defaultClient);
        UUID issueId = UUID.randomUUID(); // UUID | Dispute or claim identifier.
        Integer limit = 10; // Integer | The maximum number of messages within issue returned in a response.
        Integer offset = 0; // Integer | Index of first returned message within issue.
        try {
            PostPurchaseIssueChatResponse result = apiInstance.getChatFromIssueUsingGET(issueId, limit, offset);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PostPurchaseIssuesApi#getChatFromIssueUsingGET");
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
| **issueId** | **UUID**| Dispute or claim identifier. | |
| **limit** | **Integer**| The maximum number of messages within issue returned in a response. | [optional] [default to 10] |
| **offset** | **Integer**| Index of first returned message within issue. | [optional] [default to 0] |

### Return type

[**PostPurchaseIssueChatResponse**](PostPurchaseIssueChatResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.beta.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |


## getIssueAttachmentUsingGET

> File getIssueAttachmentUsingGET(attachmentId)

Get an attachment

Use this resource to get an attachment. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#pobranie-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#attachment-related-to-dispute-claim\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.PostPurchaseIssuesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        PostPurchaseIssuesApi apiInstance = new PostPurchaseIssuesApi(defaultClient);
        UUID attachmentId = UUID.randomUUID(); // UUID | Attachment identifier.
        try {
            File result = apiInstance.getIssueAttachmentUsingGET(attachmentId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PostPurchaseIssuesApi#getIssueAttachmentUsingGET");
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


## getIssueUsingGET

> PostPurchaseIssue getIssueUsingGET(issueId)

Get a single dispute or claim

Use this resource to get a single dispute or claim. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#szczegolowe-informacje-o-dyskusji-reklamacji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#detailed-information-about-the-dispute-claim\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.PostPurchaseIssuesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        PostPurchaseIssuesApi apiInstance = new PostPurchaseIssuesApi(defaultClient);
        UUID issueId = UUID.randomUUID(); // UUID | Dispute or claim identifier.
        try {
            PostPurchaseIssue result = apiInstance.getIssueUsingGET(issueId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PostPurchaseIssuesApi#getIssueUsingGET");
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
| **issueId** | **UUID**| Dispute or claim identifier. | |

### Return type

[**PostPurchaseIssue**](PostPurchaseIssue.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.beta.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |


## getListOfIssuesUsingGET

> PostPurchaseIssueListResponse getListOfIssuesUsingGET(checkoutFormId, limit, offset, status)

Get the user&#39;s post purchase issues

Use this resource to get the list of your disputes and claims ordered by descending opened date. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#lista-dyskusji-i-reklamacji-na-koncie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#all-disputes-and-claims\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.PostPurchaseIssuesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        PostPurchaseIssuesApi apiInstance = new PostPurchaseIssuesApi(defaultClient);
        UUID checkoutFormId = UUID.fromString("29738e61-7f6a-11e8-ac45-09db60ede9d6"); // UUID | Checkout form identifier.
        Integer limit = 10; // Integer | The maximum number of issues in a response.
        Integer offset = 0; // Integer | Index of first returned issue.
        List<PostPurchaseIssueStatus> status = Arrays.asList(); // List<PostPurchaseIssueStatus> | Filter issues with given set of statuses.
        try {
            PostPurchaseIssueListResponse result = apiInstance.getListOfIssuesUsingGET(checkoutFormId, limit, offset, status);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PostPurchaseIssuesApi#getListOfIssuesUsingGET");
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
| **limit** | **Integer**| The maximum number of issues in a response. | [optional] [default to 10] |
| **offset** | **Integer**| Index of first returned issue. | [optional] [default to 0] |
| **status** | [**List&lt;PostPurchaseIssueStatus&gt;**](PostPurchaseIssueStatus.md)| Filter issues with given set of statuses. | [optional] |

### Return type

[**PostPurchaseIssueListResponse**](PostPurchaseIssueListResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.beta.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **401** | Unauthorized |  -  |
| **404** | Not Found |  -  |
| **422** | Unprocessable Entity |  -  |


## uploadIssueAttachmentUsingPUT

> DisputeAttachmentId uploadIssueAttachmentUsingPUT(attachmentId, body)

Upload an attachment

Upload a post purchase issue message attachment. This operation should be used after creating an attachment declaration with *POST /sale/issues/attachments* **Important!** You can find the URL address to upload the file to our server in the *Location* response header of *POST /sale/issues/attachments*. The URL is unique and one-time. As its format may change in time, you should always use the address from the header. Do not compose the address on your own. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#dodanie-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#adding-an-attachment\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.PostPurchaseIssuesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        PostPurchaseIssuesApi apiInstance = new PostPurchaseIssuesApi(defaultClient);
        UUID attachmentId = UUID.randomUUID(); // UUID | Attachment identifier.
        File body = new File("/path/to/file"); // File | 
        try {
            DisputeAttachmentId result = apiInstance.uploadIssueAttachmentUsingPUT(attachmentId, body);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PostPurchaseIssuesApi#uploadIssueAttachmentUsingPUT");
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

[**DisputeAttachmentId**](DisputeAttachmentId.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: image/png, image/gif, image/bmp, image/tiff, image/jpeg, application/pdf
- **Accept**: application/vnd.allegro.beta.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | File uploaded correctly |  -  |
| **400** | Syntactically incorrect request |  -  |
| **401** | Invalid or missing bearer token |  -  |
| **413** | File is too big |  -  |
| **415** | Unsupported media type |  -  |
| **422** | Unprocessable Entity |  -  |

