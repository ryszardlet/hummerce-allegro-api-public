# CustomerReturnsApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getCustomerReturnById**](CustomerReturnsApi.md#getCustomerReturnById) | **GET** /order/customer-returns/{customerReturnId} | [BETA] Get customer return by id |
| [**getCustomerReturns**](CustomerReturnsApi.md#getCustomerReturns) | **GET** /order/customer-returns | [BETA] Get customer returns by provided query parameters |
| [**rejectCustomerReturnRefund**](CustomerReturnsApi.md#rejectCustomerReturnRefund) | **POST** /order/customer-returns/{customerReturnId}/rejection | [BETA] Reject customer return refund |



## getCustomerReturnById

> CustomerReturn getCustomerReturnById(customerReturnId)

[BETA] Get customer return by id

Use this resource to get customer returns by its identifier. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-pobrac-szczegolowe-informacje-o-zwrocie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-retrieve-detailed-information-about-customer-return\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.CustomerReturnsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        CustomerReturnsApi apiInstance = new CustomerReturnsApi(defaultClient);
        String customerReturnId = "customerReturnId_example"; // String | Id of the customer return.
        try {
            CustomerReturn result = apiInstance.getCustomerReturnById(customerReturnId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CustomerReturnsApi#getCustomerReturnById");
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
| **customerReturnId** | **String**| Id of the customer return. | |

### Return type

[**CustomerReturn**](CustomerReturn.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.beta.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully retrieved customer return. |  -  |
| **400** | Bad request. |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not found |  -  |
| **406** | Not Acceptable |  -  |


## getCustomerReturns

> CustomerReturnResponse getCustomerReturns(customerReturnId, orderId, buyerEmail, buyerLogin, itemsOfferId, itemsName, parcelsWaybill, parcelsTransportingWaybill, parcelsCarrierId, parcelsTransportingCarrierId, parcelsSenderPhoneNumber, referenceNumber, from, createdAtGte, createdAtLte, marketplaceId, status, limit, offset)

[BETA] Get customer returns by provided query parameters

Use this resource to get all customer returns filtered by query parameters. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-pobrac-liste-zwrotow\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-retrieve-customer-returns-list\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is limited to 25 requests per second for a single user and 50 requests per second for clientId.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.CustomerReturnsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        CustomerReturnsApi apiInstance = new CustomerReturnsApi(defaultClient);
        String customerReturnId = "customerReturnId_example"; // String | One or more customer return id's.
        String orderId = "orderId_example"; // String | One or more order id's.
        String buyerEmail = "buyerEmail_example"; // String | One or more buyer emails.
        String buyerLogin = "buyerLogin_example"; // String | One or more buyer logins.
        String itemsOfferId = "itemsOfferId_example"; // String | One or more returned item offer id's.
        String itemsName = "itemsName_example"; // String | One or more item names.
        String parcelsWaybill = "parcelsWaybill_example"; // String | One or more waybill id's.
        String parcelsTransportingWaybill = "parcelsTransportingWaybill_example"; // String | Waybill ids as generated by carriers physically transporting the parcel. Will be null if there's only one carrier involved in a parcel shipment.
        String parcelsCarrierId = "parcelsCarrierId_example"; // String | One or more carrier id's.
        String parcelsTransportingCarrierId = "parcelsTransportingCarrierId_example"; // String | Carrier id of a carrier physically transporting the parcel. Will be null if there's only one carrier involved in a parcel shipment.
        String parcelsSenderPhoneNumber = "parcelsSenderPhoneNumber_example"; // String | One or more phone numbers.
        String referenceNumber = "referenceNumber_example"; // String | One or more reference numbers.
        String from = "from_example"; // String | The ID of the last seen customer return. Customer returns created after the given customer return will be returned.
        String createdAtGte = "createdAtGte_example"; // String | Date of the return in ISO 8601 format to search by greater or equal.
        String createdAtLte = "createdAtLte_example"; // String | Date of the return in ISO 8601 format to search by lower or equal.
        String marketplaceId = "marketplaceId_example"; // String | The marketplace ID where operation was made. When the parameter is omitted, searches for operations with all marketplaces.
        String status = "status_example"; // String | Current return timeline statuses. The allowed values are:   * CREATED   * DISPATCHED   * IN_TRANSIT   * DELIVERED   * FINISHED   * FINISHED_APT   * REJECTED   * COMMISSION_REFUND_CLAIMED   * COMMISSION_REFUNDED   * WAREHOUSE_DELIVERED   * WAREHOUSE_VERIFICATION.
        Integer limit = 100; // Integer | Limit of customer returns per page.
        Integer offset = 0; // Integer | The offset of elements in the response.
        try {
            CustomerReturnResponse result = apiInstance.getCustomerReturns(customerReturnId, orderId, buyerEmail, buyerLogin, itemsOfferId, itemsName, parcelsWaybill, parcelsTransportingWaybill, parcelsCarrierId, parcelsTransportingCarrierId, parcelsSenderPhoneNumber, referenceNumber, from, createdAtGte, createdAtLte, marketplaceId, status, limit, offset);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CustomerReturnsApi#getCustomerReturns");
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
| **customerReturnId** | **String**| One or more customer return id&#39;s. | [optional] |
| **orderId** | **String**| One or more order id&#39;s. | [optional] |
| **buyerEmail** | **String**| One or more buyer emails. | [optional] |
| **buyerLogin** | **String**| One or more buyer logins. | [optional] |
| **itemsOfferId** | **String**| One or more returned item offer id&#39;s. | [optional] |
| **itemsName** | **String**| One or more item names. | [optional] |
| **parcelsWaybill** | **String**| One or more waybill id&#39;s. | [optional] |
| **parcelsTransportingWaybill** | **String**| Waybill ids as generated by carriers physically transporting the parcel. Will be null if there&#39;s only one carrier involved in a parcel shipment. | [optional] |
| **parcelsCarrierId** | **String**| One or more carrier id&#39;s. | [optional] |
| **parcelsTransportingCarrierId** | **String**| Carrier id of a carrier physically transporting the parcel. Will be null if there&#39;s only one carrier involved in a parcel shipment. | [optional] |
| **parcelsSenderPhoneNumber** | **String**| One or more phone numbers. | [optional] |
| **referenceNumber** | **String**| One or more reference numbers. | [optional] |
| **from** | **String**| The ID of the last seen customer return. Customer returns created after the given customer return will be returned. | [optional] |
| **createdAtGte** | **String**| Date of the return in ISO 8601 format to search by greater or equal. | [optional] |
| **createdAtLte** | **String**| Date of the return in ISO 8601 format to search by lower or equal. | [optional] |
| **marketplaceId** | **String**| The marketplace ID where operation was made. When the parameter is omitted, searches for operations with all marketplaces. | [optional] |
| **status** | **String**| Current return timeline statuses. The allowed values are:   * CREATED   * DISPATCHED   * IN_TRANSIT   * DELIVERED   * FINISHED   * FINISHED_APT   * REJECTED   * COMMISSION_REFUND_CLAIMED   * COMMISSION_REFUNDED   * WAREHOUSE_DELIVERED   * WAREHOUSE_VERIFICATION. | [optional] |
| **limit** | **Integer**| Limit of customer returns per page. | [optional] [default to 100] |
| **offset** | **Integer**| The offset of elements in the response. | [optional] [default to 0] |

### Return type

[**CustomerReturnResponse**](CustomerReturnResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.beta.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully retrieved customer returns. |  -  |
| **400** | Bad request. |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **406** | Not Acceptable |  -  |


## rejectCustomerReturnRefund

> CustomerReturn rejectCustomerReturnRefund(customerReturnId, customerReturnRefundRejectionRequest)

[BETA] Reject customer return refund

Use this resource to reject customer return refund with provided reason. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-odmowic-zwrotu-wplaty\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-reject-customer-return-refund\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.CustomerReturnsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        CustomerReturnsApi apiInstance = new CustomerReturnsApi(defaultClient);
        String customerReturnId = "customerReturnId_example"; // String | Id of the customer return.
        CustomerReturnRefundRejectionRequest customerReturnRefundRejectionRequest = new CustomerReturnRefundRejectionRequest(); // CustomerReturnRefundRejectionRequest | 
        try {
            CustomerReturn result = apiInstance.rejectCustomerReturnRefund(customerReturnId, customerReturnRefundRejectionRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CustomerReturnsApi#rejectCustomerReturnRefund");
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
| **customerReturnId** | **String**| Id of the customer return. | |
| **customerReturnRefundRejectionRequest** | [**CustomerReturnRefundRejectionRequest**](CustomerReturnRefundRejectionRequest.md)|  | |

### Return type

[**CustomerReturn**](CustomerReturn.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.beta.v1+json
- **Accept**: application/vnd.allegro.beta.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully rejected customer return. |  -  |
| **400** | Bad request. |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **406** | Not Acceptable |  -  |
| **422** | Unprocessable Entity. Might occur when customer return has already been rejected |  -  |

