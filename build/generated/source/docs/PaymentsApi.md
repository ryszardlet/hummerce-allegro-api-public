# PaymentsApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getPaymentsOperationHistory**](PaymentsApi.md#getPaymentsOperationHistory) | **GET** /payments/payment-operations | Payment operations history |
| [**getRefundedPayments**](PaymentsApi.md#getRefundedPayments) | **GET** /payments/refunds | Get a list of refunded payments |
| [**initiateRefund**](PaymentsApi.md#initiateRefund) | **POST** /payments/refunds | Initiate a refund of a payment |



## getPaymentsOperationHistory

> PaymentOperations getPaymentsOperationHistory(walletType, walletPaymentOperator, paymentId, participantLogin, occurredAtGte, occurredAtLte, group, marketplaceId, currency, limit, offset)

Payment operations history

Use this endpoint to get the list of the seller payment operations. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-sprawdzic-oplaty-nn9DOL5PASX#historia-operacji-platniczych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-check-the-fees-3An6Wame3Um#payment-operations\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.PaymentsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        PaymentsApi apiInstance = new PaymentsApi(defaultClient);
        String walletType = "AVAILABLE"; // String | Type of the wallet: * AVAILABLE - operations available for payout. * WAITING - operations temporarily suspended for payout.
        String walletPaymentOperator = "PAYU"; // String | Payment operator: * PAYU - operations processed by PAYU operator. * P24 - operations processed by PRZELEWY24 operator. * AF - operations processed by Allegro Finance operator. * AF_P24 - operations processed by Allegro Finance with PRZELEWY24. * AF_PAYU - operations processed by Allegro Finance with PAYU.
        UUID paymentId = UUID.randomUUID(); // UUID | The payment ID.
        String participantLogin = "participantLogin_example"; // String | Login of the participant. In case of REFUND_INCREASE operation this is the login of the seller, in other cases, of the buyer.
        OffsetDateTime occurredAtGte = OffsetDateTime.parse("2019-05-08T09:45:20.818Z"); // OffsetDateTime | The minimum date and time of operation occurrence in ISO 8601 format.
        OffsetDateTime occurredAtLte = OffsetDateTime.parse("2019-05-08T09:45:20.818Z"); // OffsetDateTime | The maximum date and time of operation occurrence in ISO 8601 format.
        List<String> group = Arrays.asList(); // List<String> | Group of operation types: * INCOME - CONTRIBUTION, SURCHARGE, CORRECTION, DEDUCTION_INCREASE, COMPENSATION. * OUTCOME - PAYOUT, PAYOUT_CANCEL, DEDUCTION_CHARGE. * REFUND - REFUND_CHARGE, REFUND_CANCEL, REFUND_INCREASE, CORRECTION, PROVIDER_REFUND_TRANSFER_CHARGE, PROVIDER_REFUND_TRANSFER_INCREASE. * BLOCKADES - BLOCKADE, BLOCKADE_RELEASE.
        String marketplaceId = "allegro-pl"; // String | The marketplace ID where operation was made. When the parameter is omitted, searches for operations with all marketplaces. Note, that there are operations not assigned to any marketplace.
        String currency = "PLN"; // String | Currency of the operations.
        Integer limit = 50; // Integer | Number of returned operations.
        Integer offset = 0; // Integer | Index of the first returned payment operation from all search results.
        try {
            PaymentOperations result = apiInstance.getPaymentsOperationHistory(walletType, walletPaymentOperator, paymentId, participantLogin, occurredAtGte, occurredAtLte, group, marketplaceId, currency, limit, offset);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PaymentsApi#getPaymentsOperationHistory");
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
| **walletType** | **String**| Type of the wallet: * AVAILABLE - operations available for payout. * WAITING - operations temporarily suspended for payout. | [optional] [default to AVAILABLE] [enum: AVAILABLE, WAITING] |
| **walletPaymentOperator** | **String**| Payment operator: * PAYU - operations processed by PAYU operator. * P24 - operations processed by PRZELEWY24 operator. * AF - operations processed by Allegro Finance operator. * AF_P24 - operations processed by Allegro Finance with PRZELEWY24. * AF_PAYU - operations processed by Allegro Finance with PAYU. | [optional] [enum: PAYU, P24, AF, AF_P24, AF_PAYU] |
| **paymentId** | **UUID**| The payment ID. | [optional] |
| **participantLogin** | **String**| Login of the participant. In case of REFUND_INCREASE operation this is the login of the seller, in other cases, of the buyer. | [optional] |
| **occurredAtGte** | **OffsetDateTime**| The minimum date and time of operation occurrence in ISO 8601 format. | [optional] |
| **occurredAtLte** | **OffsetDateTime**| The maximum date and time of operation occurrence in ISO 8601 format. | [optional] |
| **group** | [**List&lt;String&gt;**](String.md)| Group of operation types: * INCOME - CONTRIBUTION, SURCHARGE, CORRECTION, DEDUCTION_INCREASE, COMPENSATION. * OUTCOME - PAYOUT, PAYOUT_CANCEL, DEDUCTION_CHARGE. * REFUND - REFUND_CHARGE, REFUND_CANCEL, REFUND_INCREASE, CORRECTION, PROVIDER_REFUND_TRANSFER_CHARGE, PROVIDER_REFUND_TRANSFER_INCREASE. * BLOCKADES - BLOCKADE, BLOCKADE_RELEASE. | [optional] [enum: INCOME, OUTCOME, REFUND, BLOCKADES] |
| **marketplaceId** | **String**| The marketplace ID where operation was made. When the parameter is omitted, searches for operations with all marketplaces. Note, that there are operations not assigned to any marketplace. | [optional] [enum: allegro-pl, allegro-cz] |
| **currency** | **String**| Currency of the operations. | [optional] |
| **limit** | **Integer**| Number of returned operations. | [optional] [default to 50] |
| **offset** | **Integer**| Index of the first returned payment operation from all search results. | [optional] [default to 0] |

### Return type

[**PaymentOperations**](PaymentOperations.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **401** | Unauthorized |  -  |
| **200** | The payment operations history for given search criteria returned successfully. |  -  |
| **422** | Returned when any of the given search parameters have an invalid value or when the search result reached the limit of found operations - 10000. |  -  |


## getRefundedPayments

> GetRefundedPayments200Response getRefundedPayments(limit, offset, id, paymentId, orderId, occurredAtGte, occurredAtLte, status)

Get a list of refunded payments

Get a list of refunded payments. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-pobrac-liste-zwrotow-platnosci\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-retrieve-a-list-of-refunded-payment\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.PaymentsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        PaymentsApi apiInstance = new PaymentsApi(defaultClient);
        Integer limit = 50; // Integer | Number of returned operations.
        Integer offset = 0; // Integer | Index of the first returned payment operation from all search results.
        UUID id = UUID.randomUUID(); // UUID | ID of the refund.
        UUID paymentId = UUID.randomUUID(); // UUID | ID of the payment.
        UUID orderId = UUID.randomUUID(); // UUID | ID of the order.
        OffsetDateTime occurredAtGte = OffsetDateTime.parse("2019-05-08T09:45:43.818Z"); // OffsetDateTime | Minimum date and time when the refund occurred provided in ISO 8601 format.
        OffsetDateTime occurredAtLte = OffsetDateTime.parse("2019-05-08T09:45:32.818Z"); // OffsetDateTime | Maximum date and time when the refund occurred provided in ISO 8601 format.
        List<String> status = Arrays.asList(); // List<String> | Current status of payment refund.
        try {
            GetRefundedPayments200Response result = apiInstance.getRefundedPayments(limit, offset, id, paymentId, orderId, occurredAtGte, occurredAtLte, status);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PaymentsApi#getRefundedPayments");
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
| **limit** | **Integer**| Number of returned operations. | [optional] [default to 50] |
| **offset** | **Integer**| Index of the first returned payment operation from all search results. | [optional] [default to 0] |
| **id** | **UUID**| ID of the refund. | [optional] |
| **paymentId** | **UUID**| ID of the payment. | [optional] |
| **orderId** | **UUID**| ID of the order. | [optional] |
| **occurredAtGte** | **OffsetDateTime**| Minimum date and time when the refund occurred provided in ISO 8601 format. | [optional] |
| **occurredAtLte** | **OffsetDateTime**| Maximum date and time when the refund occurred provided in ISO 8601 format. | [optional] |
| **status** | [**List&lt;String&gt;**](String.md)| Current status of payment refund. | [optional] [enum: WAITING, IN_PROGRESS, SUCCESS, CANCELED, PARTIAL] |

### Return type

[**GetRefundedPayments200Response**](GetRefundedPayments200Response.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | List of payments refunds returned successfully. |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **422** | Unprocessable Entity. Returned when any of the given search parameters have an invalid value. |  -  |


## initiateRefund

> RefundDetails initiateRefund(initializeRefund)

Initiate a refund of a payment

Use this endpoint to initiate a refund of a payment. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-wykonac-zwrot-platnosci\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-refund-a-payment\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.PaymentsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        PaymentsApi apiInstance = new PaymentsApi(defaultClient);
        InitializeRefund initializeRefund = new InitializeRefund(); // InitializeRefund | 
        try {
            RefundDetails result = apiInstance.initiateRefund(initializeRefund);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PaymentsApi#initiateRefund");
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
| **initializeRefund** | [**InitializeRefund**](InitializeRefund.md)|  | [optional] |

### Return type

[**RefundDetails**](RefundDetails.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Refund request created successfully. |  -  |
| **400** | Syntactically incorrect request. |  -  |
| **401** | Unauthorized. |  -  |
| **422** | Unprocessable Entity. |  -  |
| **403** | Forbidden |  -  |
| **404** | Payment not found. |  -  |

