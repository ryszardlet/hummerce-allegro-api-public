# CommissionRefundsApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**cancelRefundApplication**](CommissionRefundsApi.md#cancelRefundApplication) | **DELETE** /order/refund-claims/{claimId} | Cancel a refund application |
| [**createRefundApplication**](CommissionRefundsApi.md#createRefundApplication) | **POST** /order/refund-claims | Create a refund application |
| [**getRefundApplication**](CommissionRefundsApi.md#getRefundApplication) | **GET** /order/refund-claims/{claimId} | Get a refund application details |
| [**getRefundApplications**](CommissionRefundsApi.md#getRefundApplications) | **GET** /order/refund-claims | Get a list of refund applications |



## cancelRefundApplication

> cancelRefundApplication(claimId)

Cancel a refund application

Use this resource to cancel a refund application. This cannot be undone. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-anulowac-wniosek-o-rabat-transakcyjny\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-cancel-sale-commission-refund\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.CommissionRefundsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        CommissionRefundsApi apiInstance = new CommissionRefundsApi(defaultClient);
        String claimId = "claimId_example"; // String | Refund application ID.
        try {
            apiInstance.cancelRefundApplication(claimId);
        } catch (ApiException e) {
            System.err.println("Exception when calling CommissionRefundsApi#cancelRefundApplication");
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
| **claimId** | **String**| Refund application ID. | |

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
| **204** | Refund application was cancelled successfully. |  -  |
| **400** | Semantically incorrect request or provided conditions not correct. |  -  |
| **401** | Unauthorized. |  -  |
| **403** | Refund application does not belong to you. |  -  |
| **404** | Refund application not found. |  -  |
| **406** | Not Acceptable. |  -  |
| **422** | Refund application has already been processed. |  -  |


## createRefundApplication

> RefundClaimResponse createRefundApplication(refundClaimRequest)

Create a refund application

Use this resource to create a refund application. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-utworzyc-wniosek-o-rabat-transakcyjny\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-create-a-sale-commission-refund-application\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.CommissionRefundsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        CommissionRefundsApi apiInstance = new CommissionRefundsApi(defaultClient);
        RefundClaimRequest refundClaimRequest = new RefundClaimRequest(); // RefundClaimRequest | 
        try {
            RefundClaimResponse result = apiInstance.createRefundApplication(refundClaimRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CommissionRefundsApi#createRefundApplication");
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
| **refundClaimRequest** | [**RefundClaimRequest**](RefundClaimRequest.md)|  | |

### Return type

[**RefundClaimResponse**](RefundClaimResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | The refund application was created successfully. |  -  |
| **400** | Semantically incorrect request or provided conditions not correct. |  -  |
| **401** | Unauthorized. |  -  |
| **403** | Forbidden. |  -  |
| **406** | Not Acceptable. |  -  |
| **422** | Unprocessable Entity. |  -  |


## getRefundApplication

> RefundClaim getRefundApplication(claimId)

Get a refund application details

Use this resource to get refund application details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-pobrac-pojedynczy-wniosek-o-rabat-transakcyjny\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-retrieve-single-sale-commission-refund\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.CommissionRefundsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        CommissionRefundsApi apiInstance = new CommissionRefundsApi(defaultClient);
        String claimId = "claimId_example"; // String | Refund application ID.
        try {
            RefundClaim result = apiInstance.getRefundApplication(claimId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CommissionRefundsApi#getRefundApplication");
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
| **claimId** | **String**| Refund application ID. | |

### Return type

[**RefundClaim**](RefundClaim.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully returned refund application. |  -  |
| **400** | Semantically incorrect request or provided conditions not correct. |  -  |
| **401** | Unauthorized. |  -  |
| **403** | Refund application does not belong to you. |  -  |
| **404** | Refund application not found. |  -  |
| **406** | Not Acceptable. |  -  |
| **422** | Unprocessable Entity. |  -  |


## getRefundApplications

> GetRefundApplications200Response getRefundApplications(lineItemOfferId, buyerLogin, status, limit, offset)

Get a list of refund applications

Use this resource to get a list of refund applications based on the provided query parameters. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-pobrac-liste-utworzonych-wnioskow-o-rabat-transakcyjny\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-retrieve-list-of-sale-commission-refunds\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.CommissionRefundsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        CommissionRefundsApi apiInstance = new CommissionRefundsApi(defaultClient);
        String lineItemOfferId = "lineItemOfferId_example"; // String | ID of the offer associated with the refund application.
        String buyerLogin = "buyerLogin_example"; // String | Login of the buyer that made the purchase associated with the refund application.
        String status = "IN_PROGRESS"; // String | Status of the refund application.
        Integer limit = 25; // Integer | Maximum number of returned refund applications in response.
        Integer offset = 0; // Integer | Index of the first returned refund application from all search results.
        try {
            GetRefundApplications200Response result = apiInstance.getRefundApplications(lineItemOfferId, buyerLogin, status, limit, offset);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CommissionRefundsApi#getRefundApplications");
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
| **lineItemOfferId** | **String**| ID of the offer associated with the refund application. | [optional] |
| **buyerLogin** | **String**| Login of the buyer that made the purchase associated with the refund application. | [optional] |
| **status** | **String**| Status of the refund application. | [optional] [enum: IN_PROGRESS, WAITING_FOR_PAYMENT_REFUND, GRANTED, REJECTED, REJECTED_AFTER_APPEAL, CANCELLED, APPEALED] |
| **limit** | **Integer**| Maximum number of returned refund applications in response. | [optional] [default to 25] |
| **offset** | **Integer**| Index of the first returned refund application from all search results. | [optional] [default to 0] |

### Return type

[**GetRefundApplications200Response**](GetRefundApplications200Response.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully returned list of refund applications. |  -  |
| **400** | Semantically incorrect request or provided conditions not correct. |  -  |
| **401** | Unauthorized. |  -  |
| **403** | Refund application does not belong to you. |  -  |
| **406** | Not Acceptable. |  -  |
| **422** | Unprocessable Entity. |  -  |

