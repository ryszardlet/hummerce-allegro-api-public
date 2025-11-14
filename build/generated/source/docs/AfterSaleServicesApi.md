# AfterSaleServicesApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createAfterSalesServiceConditionsAttachmentUsingPOST**](AfterSaleServicesApi.md#createAfterSalesServiceConditionsAttachmentUsingPOST) | **POST** /after-sales-service-conditions/attachments | Create a warranty attachment metadata |
| [**createAfterSalesServiceImpliedWarrantyUsingPOST**](AfterSaleServicesApi.md#createAfterSalesServiceImpliedWarrantyUsingPOST) | **POST** /after-sales-service-conditions/implied-warranties | Create new user&#39;s implied warranty |
| [**createAfterSalesServiceReturnPolicyUsingPOST**](AfterSaleServicesApi.md#createAfterSalesServiceReturnPolicyUsingPOST) | **POST** /after-sales-service-conditions/return-policies | Create new user&#39;s return policy |
| [**createAfterSalesServiceWarrantyUsingPOST**](AfterSaleServicesApi.md#createAfterSalesServiceWarrantyUsingPOST) | **POST** /after-sales-service-conditions/warranties | Create new user&#39;s warranty |
| [**deleteAfterSalesServiceReturnPolicyUsingDELETE**](AfterSaleServicesApi.md#deleteAfterSalesServiceReturnPolicyUsingDELETE) | **DELETE** /after-sales-service-conditions/return-policies/{returnPolicyId} | Delete the user&#39;s return policy |
| [**getAfterSalesServiceImpliedWarrantyUsingGET**](AfterSaleServicesApi.md#getAfterSalesServiceImpliedWarrantyUsingGET) | **GET** /after-sales-service-conditions/implied-warranties/{impliedWarrantyId} | Get the user&#39;s implied warranty |
| [**getAfterSalesServiceReturnPolicyUsingGET**](AfterSaleServicesApi.md#getAfterSalesServiceReturnPolicyUsingGET) | **GET** /after-sales-service-conditions/return-policies/{returnPolicyId} | Get the user&#39;s return policy |
| [**getAfterSalesServiceWarrantyUsingGET**](AfterSaleServicesApi.md#getAfterSalesServiceWarrantyUsingGET) | **GET** /after-sales-service-conditions/warranties/{warrantyId} | Get the user&#39;s warranty |
| [**getPublicSellerListingUsingGET**](AfterSaleServicesApi.md#getPublicSellerListingUsingGET) | **GET** /after-sales-service-conditions/implied-warranties | Get the user&#39;s implied warranties |
| [**getPublicSellerListingUsingGET1**](AfterSaleServicesApi.md#getPublicSellerListingUsingGET1) | **GET** /after-sales-service-conditions/return-policies | Get the user&#39;s return policies |
| [**getPublicSellerListingUsingGET2**](AfterSaleServicesApi.md#getPublicSellerListingUsingGET2) | **GET** /after-sales-service-conditions/warranties | Get the user&#39;s warranties |
| [**updateAfterSalesServiceImpliedWarrantyUsingPUT**](AfterSaleServicesApi.md#updateAfterSalesServiceImpliedWarrantyUsingPUT) | **PUT** /after-sales-service-conditions/implied-warranties/{impliedWarrantyId} | Change the user&#39;s implied warranty |
| [**updateAfterSalesServiceReturnPolicyUsingPUT**](AfterSaleServicesApi.md#updateAfterSalesServiceReturnPolicyUsingPUT) | **PUT** /after-sales-service-conditions/return-policies/{returnPolicyId} | Change the user&#39;s return policy |
| [**updateAfterSalesServiceWarrantyUsingPUT**](AfterSaleServicesApi.md#updateAfterSalesServiceWarrantyUsingPUT) | **PUT** /after-sales-service-conditions/warranties/{warrantyId} | Change the user&#39;s warranty |
| [**uploadAfterSalesServiceConditionsAttachmentUsingPUT**](AfterSaleServicesApi.md#uploadAfterSalesServiceConditionsAttachmentUsingPUT) | **PUT** /after-sales-service-conditions/attachments/{attachmentId} | Upload an warranty attachment |



## createAfterSalesServiceConditionsAttachmentUsingPOST

> AfterSalesServicesAttachment createAfterSalesServiceConditionsAttachmentUsingPOST(createAfterSalesServiceConditionsAttachmentUsingPOSTRequest)

Create a warranty attachment metadata

You can attach PDF files to warranties. Uploading attachments flow:   1. Create an attachment object to receive an upload URL (*POST /after-sales-service-conditions/attachments*),   2. Use the upload URL to submit the PDF file (*PUT /after-sales-service-conditions/attachments/{attachmentId}*),   3. Create (or update) warranty with attachment (*POST /after-sales-service-conditions/warranties*).    Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-dodac-zalacznik-do-informacji-o-gwarancjach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-add-attachment-to-warranty-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AfterSaleServicesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AfterSaleServicesApi apiInstance = new AfterSaleServicesApi(defaultClient);
        CreateAfterSalesServiceConditionsAttachmentUsingPOSTRequest createAfterSalesServiceConditionsAttachmentUsingPOSTRequest = new CreateAfterSalesServiceConditionsAttachmentUsingPOSTRequest(); // CreateAfterSalesServiceConditionsAttachmentUsingPOSTRequest | After sale services attachment
        try {
            AfterSalesServicesAttachment result = apiInstance.createAfterSalesServiceConditionsAttachmentUsingPOST(createAfterSalesServiceConditionsAttachmentUsingPOSTRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AfterSaleServicesApi#createAfterSalesServiceConditionsAttachmentUsingPOST");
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
| **createAfterSalesServiceConditionsAttachmentUsingPOSTRequest** | [**CreateAfterSalesServiceConditionsAttachmentUsingPOSTRequest**](CreateAfterSalesServiceConditionsAttachmentUsingPOSTRequest.md)| After sale services attachment | |

### Return type

[**AfterSalesServicesAttachment**](AfterSalesServicesAttachment.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Attachment created successfully. |  -  |
| **400** | Syntactically incorrect request. |  -  |
| **401** | Invalid or missing bearer token. |  -  |
| **403** | Forbidden |  -  |
| **415** | Unsupported media type. |  -  |
| **422** | Unprocessable Entity. |  -  |


## createAfterSalesServiceImpliedWarrantyUsingPOST

> ImpliedWarrantyResponse createAfterSalesServiceImpliedWarrantyUsingPOST(impliedWarrantyRequest)

Create new user&#39;s implied warranty

Use this resource to create an implied warranty definition. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-dodac-informacje-o-warunkach-reklamacji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-add-implied-warranty-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AfterSaleServicesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AfterSaleServicesApi apiInstance = new AfterSaleServicesApi(defaultClient);
        ImpliedWarrantyRequest impliedWarrantyRequest = new ImpliedWarrantyRequest(); // ImpliedWarrantyRequest | Implied warranty
        try {
            ImpliedWarrantyResponse result = apiInstance.createAfterSalesServiceImpliedWarrantyUsingPOST(impliedWarrantyRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AfterSaleServicesApi#createAfterSalesServiceImpliedWarrantyUsingPOST");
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
| **impliedWarrantyRequest** | [**ImpliedWarrantyRequest**](ImpliedWarrantyRequest.md)| Implied warranty | |

### Return type

[**ImpliedWarrantyResponse**](ImpliedWarrantyResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Created |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **422** | Unprocessable Entity |  -  |


## createAfterSalesServiceReturnPolicyUsingPOST

> ReturnPolicyResponse createAfterSalesServiceReturnPolicyUsingPOST(returnPolicyRequest)

Create new user&#39;s return policy

Use this resource to create a return policy definition. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-dodac-informacje-o-warunkach-zwrotow\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-add-return-policy-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AfterSaleServicesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AfterSaleServicesApi apiInstance = new AfterSaleServicesApi(defaultClient);
        ReturnPolicyRequest returnPolicyRequest = new ReturnPolicyRequest(); // ReturnPolicyRequest | Return Policy
        try {
            ReturnPolicyResponse result = apiInstance.createAfterSalesServiceReturnPolicyUsingPOST(returnPolicyRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AfterSaleServicesApi#createAfterSalesServiceReturnPolicyUsingPOST");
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
| **returnPolicyRequest** | [**ReturnPolicyRequest**](ReturnPolicyRequest.md)| Return Policy | |

### Return type

[**ReturnPolicyResponse**](ReturnPolicyResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Created |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **422** | Unprocessable Entity |  -  |


## createAfterSalesServiceWarrantyUsingPOST

> WarrantyResponse createAfterSalesServiceWarrantyUsingPOST(warrantyRequest)

Create new user&#39;s warranty

Use this resource to create a warranty definition. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-dodac-informacje-o-gwarancjach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-add-warranty-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AfterSaleServicesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AfterSaleServicesApi apiInstance = new AfterSaleServicesApi(defaultClient);
        WarrantyRequest warrantyRequest = new WarrantyRequest(); // WarrantyRequest | Warranty
        try {
            WarrantyResponse result = apiInstance.createAfterSalesServiceWarrantyUsingPOST(warrantyRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AfterSaleServicesApi#createAfterSalesServiceWarrantyUsingPOST");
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
| **warrantyRequest** | [**WarrantyRequest**](WarrantyRequest.md)| Warranty | |

### Return type

[**WarrantyResponse**](WarrantyResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Created |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **422** | Unprocessable Entity |  -  |


## deleteAfterSalesServiceReturnPolicyUsingDELETE

> deleteAfterSalesServiceReturnPolicyUsingDELETE(returnPolicyId)

Delete the user&#39;s return policy

Use this resource to delete a return policy definition.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AfterSaleServicesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AfterSaleServicesApi apiInstance = new AfterSaleServicesApi(defaultClient);
        String returnPolicyId = "returnPolicyId_example"; // String | The ID of the return policy.
        try {
            apiInstance.deleteAfterSalesServiceReturnPolicyUsingDELETE(returnPolicyId);
        } catch (ApiException e) {
            System.err.println("Exception when calling AfterSaleServicesApi#deleteAfterSalesServiceReturnPolicyUsingDELETE");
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
| **returnPolicyId** | **String**| The ID of the return policy. | |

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
| **204** | No content |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |


## getAfterSalesServiceImpliedWarrantyUsingGET

> ImpliedWarrantyResponse getAfterSalesServiceImpliedWarrantyUsingGET(impliedWarrantyId)

Get the user&#39;s implied warranty

Use this resource to get an implied warranty details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-warunki-reklamacji-przypisane-do-konta\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-implied-warranties-assigned-to-the-account\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AfterSaleServicesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AfterSaleServicesApi apiInstance = new AfterSaleServicesApi(defaultClient);
        String impliedWarrantyId = "impliedWarrantyId_example"; // String | The ID of the implied warranty.
        try {
            ImpliedWarrantyResponse result = apiInstance.getAfterSalesServiceImpliedWarrantyUsingGET(impliedWarrantyId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AfterSaleServicesApi#getAfterSalesServiceImpliedWarrantyUsingGET");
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
| **impliedWarrantyId** | **String**| The ID of the implied warranty. | |

### Return type

[**ImpliedWarrantyResponse**](ImpliedWarrantyResponse.md)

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


## getAfterSalesServiceReturnPolicyUsingGET

> ReturnPolicyResponse getAfterSalesServiceReturnPolicyUsingGET(returnPolicyId)

Get the user&#39;s return policy

Use this resource to get a return policy details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-warunki-zwrotow-przypisane-do-konta\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-return-policies-assigned-to-the-account\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AfterSaleServicesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AfterSaleServicesApi apiInstance = new AfterSaleServicesApi(defaultClient);
        String returnPolicyId = "returnPolicyId_example"; // String | The ID of the return policy.
        try {
            ReturnPolicyResponse result = apiInstance.getAfterSalesServiceReturnPolicyUsingGET(returnPolicyId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AfterSaleServicesApi#getAfterSalesServiceReturnPolicyUsingGET");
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
| **returnPolicyId** | **String**| The ID of the return policy. | |

### Return type

[**ReturnPolicyResponse**](ReturnPolicyResponse.md)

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


## getAfterSalesServiceWarrantyUsingGET

> WarrantyResponse getAfterSalesServiceWarrantyUsingGET(warrantyId)

Get the user&#39;s warranty

Use this resource to get a warranty details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-informacje-o-gwarancjach-przypisanych-do-konta\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-warranties-assigned-to-the-account\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AfterSaleServicesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AfterSaleServicesApi apiInstance = new AfterSaleServicesApi(defaultClient);
        String warrantyId = "warrantyId_example"; // String | The ID of the warranty.
        try {
            WarrantyResponse result = apiInstance.getAfterSalesServiceWarrantyUsingGET(warrantyId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AfterSaleServicesApi#getAfterSalesServiceWarrantyUsingGET");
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
| **warrantyId** | **String**| The ID of the warranty. | |

### Return type

[**WarrantyResponse**](WarrantyResponse.md)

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


## getPublicSellerListingUsingGET

> ImpliedWarrantiesListImpliedWarrantyBasic getPublicSellerListingUsingGET(limit, offset)

Get the user&#39;s implied warranties

Use this resource to get seller implied warranties listing. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-warunki-reklamacji-przypisane-do-konta\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-implied-warranties-assigned-to-the-account\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AfterSaleServicesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AfterSaleServicesApi apiInstance = new AfterSaleServicesApi(defaultClient);
        Integer limit = 60; // Integer | The limit of elements in the response.
        Integer offset = 0; // Integer | The offset of elements in the response.
        try {
            ImpliedWarrantiesListImpliedWarrantyBasic result = apiInstance.getPublicSellerListingUsingGET(limit, offset);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AfterSaleServicesApi#getPublicSellerListingUsingGET");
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
| **limit** | **Integer**| The limit of elements in the response. | [optional] [default to 60] |
| **offset** | **Integer**| The offset of elements in the response. | [optional] [default to 0] |

### Return type

[**ImpliedWarrantiesListImpliedWarrantyBasic**](ImpliedWarrantiesListImpliedWarrantyBasic.md)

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


## getPublicSellerListingUsingGET1

> ReturnPoliciesListReturnPolicy getPublicSellerListingUsingGET1(limit, offset)

Get the user&#39;s return policies

Use this resource to get seller return policies listing. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-warunki-zwrotow-przypisane-do-konta\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-return-policies-assigned-to-the-account\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AfterSaleServicesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AfterSaleServicesApi apiInstance = new AfterSaleServicesApi(defaultClient);
        Integer limit = 60; // Integer | The limit of elements in the response.
        Integer offset = 0; // Integer | The offset of elements in the response.
        try {
            ReturnPoliciesListReturnPolicy result = apiInstance.getPublicSellerListingUsingGET1(limit, offset);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AfterSaleServicesApi#getPublicSellerListingUsingGET1");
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
| **limit** | **Integer**| The limit of elements in the response. | [optional] [default to 60] |
| **offset** | **Integer**| The offset of elements in the response. | [optional] [default to 0] |

### Return type

[**ReturnPoliciesListReturnPolicy**](ReturnPoliciesListReturnPolicy.md)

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


## getPublicSellerListingUsingGET2

> WarrantiesListWarrantyBasic getPublicSellerListingUsingGET2(limit, offset)

Get the user&#39;s warranties

Use this resource to get seller warranties listing. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-informacje-o-gwarancjach-przypisanych-do-konta\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-warranties-assigned-to-the-account\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AfterSaleServicesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AfterSaleServicesApi apiInstance = new AfterSaleServicesApi(defaultClient);
        Integer limit = 60; // Integer | The limit of elements in the response.
        Integer offset = 0; // Integer | The offset of elements in the response.
        try {
            WarrantiesListWarrantyBasic result = apiInstance.getPublicSellerListingUsingGET2(limit, offset);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AfterSaleServicesApi#getPublicSellerListingUsingGET2");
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
| **limit** | **Integer**| The limit of elements in the response. | [optional] [default to 60] |
| **offset** | **Integer**| The offset of elements in the response. | [optional] [default to 0] |

### Return type

[**WarrantiesListWarrantyBasic**](WarrantiesListWarrantyBasic.md)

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


## updateAfterSalesServiceImpliedWarrantyUsingPUT

> ImpliedWarrantyResponse updateAfterSalesServiceImpliedWarrantyUsingPUT(impliedWarrantyId, impliedWarrantyRequest)

Change the user&#39;s implied warranty

Use this resource to modify the implied warranty details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-edytowac-informacje-o-warunkach-reklamacji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-update-implied-warranty-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AfterSaleServicesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AfterSaleServicesApi apiInstance = new AfterSaleServicesApi(defaultClient);
        String impliedWarrantyId = "impliedWarrantyId_example"; // String | The ID of the implied warranty.
        ImpliedWarrantyRequest impliedWarrantyRequest = new ImpliedWarrantyRequest(); // ImpliedWarrantyRequest | Implied warranty
        try {
            ImpliedWarrantyResponse result = apiInstance.updateAfterSalesServiceImpliedWarrantyUsingPUT(impliedWarrantyId, impliedWarrantyRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AfterSaleServicesApi#updateAfterSalesServiceImpliedWarrantyUsingPUT");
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
| **impliedWarrantyId** | **String**| The ID of the implied warranty. | |
| **impliedWarrantyRequest** | [**ImpliedWarrantyRequest**](ImpliedWarrantyRequest.md)| Implied warranty | |

### Return type

[**ImpliedWarrantyResponse**](ImpliedWarrantyResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **422** | Unprocessable Entity |  -  |


## updateAfterSalesServiceReturnPolicyUsingPUT

> ReturnPolicyResponse updateAfterSalesServiceReturnPolicyUsingPUT(returnPolicyId, returnPolicyRequest)

Change the user&#39;s return policy

Use this resource to modify the return policy details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-edytowac-informacje-o-warunkach-zwrotu\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-update-return-policy-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AfterSaleServicesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AfterSaleServicesApi apiInstance = new AfterSaleServicesApi(defaultClient);
        String returnPolicyId = "returnPolicyId_example"; // String | The ID of the return policy.
        ReturnPolicyRequest returnPolicyRequest = new ReturnPolicyRequest(); // ReturnPolicyRequest | Return Policy
        try {
            ReturnPolicyResponse result = apiInstance.updateAfterSalesServiceReturnPolicyUsingPUT(returnPolicyId, returnPolicyRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AfterSaleServicesApi#updateAfterSalesServiceReturnPolicyUsingPUT");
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
| **returnPolicyId** | **String**| The ID of the return policy. | |
| **returnPolicyRequest** | [**ReturnPolicyRequest**](ReturnPolicyRequest.md)| Return Policy | |

### Return type

[**ReturnPolicyResponse**](ReturnPolicyResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **422** | Unprocessable Entity |  -  |


## updateAfterSalesServiceWarrantyUsingPUT

> WarrantyResponse updateAfterSalesServiceWarrantyUsingPUT(warrantyId, warrantyRequest)

Change the user&#39;s warranty

Use this resource to modify the warranty details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-edytowac-informacje-o-gwarancjach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-update-warranty-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AfterSaleServicesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AfterSaleServicesApi apiInstance = new AfterSaleServicesApi(defaultClient);
        String warrantyId = "warrantyId_example"; // String | The ID of the warranty.
        WarrantyRequest warrantyRequest = new WarrantyRequest(); // WarrantyRequest | Warranty
        try {
            WarrantyResponse result = apiInstance.updateAfterSalesServiceWarrantyUsingPUT(warrantyId, warrantyRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AfterSaleServicesApi#updateAfterSalesServiceWarrantyUsingPUT");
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
| **warrantyId** | **String**| The ID of the warranty. | |
| **warrantyRequest** | [**WarrantyRequest**](WarrantyRequest.md)| Warranty | |

### Return type

[**WarrantyResponse**](WarrantyResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **422** | Unprocessable Entity |  -  |


## uploadAfterSalesServiceConditionsAttachmentUsingPUT

> AfterSalesServicesAttachment uploadAfterSalesServiceConditionsAttachmentUsingPUT(attachmentId, body)

Upload an warranty attachment

Upload an after sale services attachment. This operation should be used after creating an offer attachment with *POST /sale/offer-attachments* **Important!** You can find the URL address to upload the file to our server in the *Location* response header of *POST /after-sales-service-conditions/attachments*. The URL is unique and one-time. As its format may change in time, you should always use the address from the header. Do not compose the address on your own. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-dodac-zalacznik-do-informacji-o-gwarancjach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-add-attachment-to-warranty-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AfterSaleServicesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AfterSaleServicesApi apiInstance = new AfterSaleServicesApi(defaultClient);
        String attachmentId = "attachmentId_example"; // String | The ID of the attachment.
        File body = new File("/path/to/file"); // File | 
        try {
            AfterSalesServicesAttachment result = apiInstance.uploadAfterSalesServiceConditionsAttachmentUsingPUT(attachmentId, body);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AfterSaleServicesApi#uploadAfterSalesServiceConditionsAttachmentUsingPUT");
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
| **attachmentId** | **String**| The ID of the attachment. | |
| **body** | **File**|  | [optional] |

### Return type

[**AfterSalesServicesAttachment**](AfterSalesServicesAttachment.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/pdf
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | File uploaded correctly. |  -  |
| **400** | Syntactically incorrect request. |  -  |
| **401** | Invalid or missing bearer token. |  -  |
| **403** | Forbidden |  -  |
| **404** | Not found. |  -  |
| **413** | Payload too large. |  -  |
| **422** | Invalid file content. |  -  |

