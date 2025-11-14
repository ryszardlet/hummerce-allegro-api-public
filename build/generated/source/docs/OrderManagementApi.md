# OrderManagementApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**addOrderInvoicesMetadata**](OrderManagementApi.md#addOrderInvoicesMetadata) | **POST** /order/checkout-forms/{id}/invoices | Post new invoice |
| [**createOrderShipmentsUsingPOST**](OrderManagementApi.md#createOrderShipmentsUsingPOST) | **POST** /order/checkout-forms/{id}/shipments | Add a parcel tracking number |
| [**getAllegroPickupDropOffPointsGET**](OrderManagementApi.md#getAllegroPickupDropOffPointsGET) | **GET** /order/carriers/ALLEGRO/points | Get Allegro pickup drop off points |
| [**getListOfOrdersUsingGET**](OrderManagementApi.md#getListOfOrdersUsingGET) | **GET** /order/checkout-forms | Get the user&#39;s orders |
| [**getOrderEventsStatisticsUsingGET**](OrderManagementApi.md#getOrderEventsStatisticsUsingGET) | **GET** /order/event-stats | Get order events statistics |
| [**getOrderEventsUsingGET**](OrderManagementApi.md#getOrderEventsUsingGET) | **GET** /order/events | Get order events |
| [**getOrderInvoicesDetails**](OrderManagementApi.md#getOrderInvoicesDetails) | **GET** /order/checkout-forms/{id}/invoices | Get order invoices details |
| [**getOrderShipmentsUsingGET**](OrderManagementApi.md#getOrderShipmentsUsingGET) | **GET** /order/checkout-forms/{id}/shipments | Get a list of parcel tracking numbers |
| [**getOrdersCarriersUsingGET**](OrderManagementApi.md#getOrdersCarriersUsingGET) | **GET** /order/carriers | Get a list of available shipping carriers |
| [**getOrdersDetailsUsingGET**](OrderManagementApi.md#getOrdersDetailsUsingGET) | **GET** /order/checkout-forms/{id} | Get an order&#39;s details |
| [**getParcelTrackingUsingGET**](OrderManagementApi.md#getParcelTrackingUsingGET) | **GET** /order/carriers/{carrierId}/tracking | Get carrier parcel tracking history |
| [**setOrderFulfillmentUsingPUT**](OrderManagementApi.md#setOrderFulfillmentUsingPUT) | **PUT** /order/checkout-forms/{id}/fulfillment | Set seller order status |
| [**uploadOrderInvoiceFile**](OrderManagementApi.md#uploadOrderInvoiceFile) | **PUT** /order/checkout-forms/{id}/invoices/{invoiceId}/file | Upload invoice file |



## addOrderInvoicesMetadata

> CheckFormsNewOrderInvoiceId addOrderInvoicesMetadata(id, checkFormsNewOrderInvoice)

Post new invoice

Use to add new invoice metadata. Before you send an invoice file, you need to initialize the invoice instance with the required parameters. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-dodac-fakture-do-zamowienia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#add-an-invoice-to-the-order\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OrderManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OrderManagementApi apiInstance = new OrderManagementApi(defaultClient);
        String id = "id_example"; // String | Order identifier.
        CheckFormsNewOrderInvoice checkFormsNewOrderInvoice = new CheckFormsNewOrderInvoice(); // CheckFormsNewOrderInvoice | request
        try {
            CheckFormsNewOrderInvoiceId result = apiInstance.addOrderInvoicesMetadata(id, checkFormsNewOrderInvoice);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OrderManagementApi#addOrderInvoicesMetadata");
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
| **id** | **String**| Order identifier. | |
| **checkFormsNewOrderInvoice** | [**CheckFormsNewOrderInvoice**](CheckFormsNewOrderInvoice.md)| request | |

### Return type

[**CheckFormsNewOrderInvoiceId**](CheckFormsNewOrderInvoiceId.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Invoice created successfully |  -  |
| **403** | You do not have permission to access this order |  -  |
| **404** | Order with given id does not exist |  -  |
| **409** | Order with given id already has seller invoice |  -  |
| **422** | Some of the provided data is invalid or order does not allow an invoice or order&#39;s payment is rejected or previously uploaded file is still in scanning. |  -  |
| **429** | You&#39;re trying to add another metadata too fast. Upload a file to previously added metadata or wait a few seconds before adding next metadata. |  -  |


## createOrderShipmentsUsingPOST

> CheckoutFormAddWaybillCreated createOrderShipmentsUsingPOST(id, checkoutFormAddWaybillRequest)

Add a parcel tracking number

Add a parcel tracking number (shipment) to given order line items. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-dodac-numer-przesylki-do-przedmiotu-w-zamowieniu\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#add-tracking-number-to-order\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OrderManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OrderManagementApi apiInstance = new OrderManagementApi(defaultClient);
        String id = "id_example"; // String | Order identifier.
        CheckoutFormAddWaybillRequest checkoutFormAddWaybillRequest = new CheckoutFormAddWaybillRequest(); // CheckoutFormAddWaybillRequest | request
        try {
            CheckoutFormAddWaybillCreated result = apiInstance.createOrderShipmentsUsingPOST(id, checkoutFormAddWaybillRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OrderManagementApi#createOrderShipmentsUsingPOST");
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
| **id** | **String**| Order identifier. | |
| **checkoutFormAddWaybillRequest** | [**CheckoutFormAddWaybillRequest**](CheckoutFormAddWaybillRequest.md)| request | |

### Return type

[**CheckoutFormAddWaybillCreated**](CheckoutFormAddWaybillCreated.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | The request is OK and the parcel tracking number will be assigned to the order |  -  |
| **400** | Missing required field or invalid value in the request (e.g. unknown carrier id, carrier name too long, invalid tracking number structure) |  -  |
| **401** | Authentication failed, e.g. token is expired |  -  |
| **404** | Order not found or doesn’t belong to the seller |  -  |
| **409** | Maximum waybill usage exceeded (e.g. used in too many orders) |  -  |
| **422** | Some of the provided data is invalid, e.g. line item doesn’t belong to the order |  -  |


## getAllegroPickupDropOffPointsGET

> AllegroPickupDropOffPointsResponse getAllegroPickupDropOffPointsGET(carriers, ifModifiedSince)

Get Allegro pickup drop off points

Get a list of Allegro pickup drop off points. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-przesylkami-przez-wysylam-z-allegro-LRVjK7K21sY#jak-pobrac-liste-punktow-allegro\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-parcels-via-ship-with-allegro-ZM9YAyGKWTV#how-to-retrieve-list-of-allegro-pickup-drop-off-points\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OrderManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        // Configure OAuth2 access token for authorization: bearer-token-for-application
        OAuth bearer-token-for-application = (OAuth) defaultClient.getAuthentication("bearer-token-for-application");
        bearer-token-for-application.setAccessToken("YOUR ACCESS TOKEN");

        OrderManagementApi apiInstance = new OrderManagementApi(defaultClient);
        List<AllegroCarrier> carriers = Arrays.asList(); // List<AllegroCarrier> | List of carrier ids to filter the drop off/pick up points to only the ones where any of the listed carriers operate. In case of an empty list, all points are returned.
        String ifModifiedSince = "Sat, 01 Dec 2018 10:00:00 GMT"; // String | Date of last data modification. If data has been modified after specified date, full set of data is returned. If header is not specified, full set of data is returned. Date has to be provided in HTTP-date format. Information about date (the same HTTP-date format) of last modified data is available in response - `Last-Modified`.
        try {
            AllegroPickupDropOffPointsResponse result = apiInstance.getAllegroPickupDropOffPointsGET(carriers, ifModifiedSince);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OrderManagementApi#getAllegroPickupDropOffPointsGET");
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
| **carriers** | [**List&lt;AllegroCarrier&gt;**](AllegroCarrier.md)| List of carrier ids to filter the drop off/pick up points to only the ones where any of the listed carriers operate. In case of an empty list, all points are returned. | [optional] |
| **ifModifiedSince** | **String**| Date of last data modification. If data has been modified after specified date, full set of data is returned. If header is not specified, full set of data is returned. Date has to be provided in HTTP-date format. Information about date (the same HTTP-date format) of last modified data is available in response - &#x60;Last-Modified&#x60;. | [optional] |

### Return type

[**AllegroPickupDropOffPointsResponse**](AllegroPickupDropOffPointsResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user), [bearer-token-for-application](../README.md#bearer-token-for-application)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Returns a list of Allegro pickup drop off points |  -  |
| **304** | Data has not been modified after the date provided in If-Modified-Since header. |  -  |
| **400** | Bad request. Invalid query parameters. |  -  |
| **401** | Authentication failed, e.g. token is expired |  -  |


## getListOfOrdersUsingGET

> CheckoutForms getListOfOrdersUsingGET(offset, limit, status, fulfillmentStatus, fulfillmentShipmentSummaryLineItemsSent, lineItemsBoughtAtLte, lineItemsBoughtAtGte, paymentId, surchargesId, deliveryMethodId, buyerLogin, marketplaceId, updatedAtLte, updatedAtGte, sort)

Get the user&#39;s orders

Use this resource to get an order list. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#lista-zamowien\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#order-list\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OrderManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OrderManagementApi apiInstance = new OrderManagementApi(defaultClient);
        Integer offset = 0; // Integer | Index of first returned checkout-form from all search results.
        Integer limit = 100; // Integer | Maximum number of checkout-forms in response.
        String status = "status_example"; // String | Specify status value that checkout-forms must have to be included in the output. Allowed values are:   * `BOUGHT`: purchase without checkout form filled in.   * `FILLED_IN`: checkout form filled in but payment is not completed yet so data could still change.   * `READY_FOR_PROCESSING`: payment completed. Purchase is ready for processing.   * `CANCELLED`: purchase cancelled by buyer.
        String fulfillmentStatus = "fulfillmentStatus_example"; // String | Specify seller status value that checkout-forms must have to be included in the output. Allowed values are:   * `NEW`   * `PROCESSING`   * `READY_FOR_SHIPMENT`   * `READY_FOR_PICKUP`   * `SENT`   * `PICKED_UP`   * `CANCELLED`   * `SUSPENDED`   * `RETURNED`.
        String fulfillmentShipmentSummaryLineItemsSent = "fulfillmentShipmentSummaryLineItemsSent_example"; // String | Specify filter for line items sending status. Allowed values are:   * `NONE`: none of line items have tracking number specified   * `SOME`: some of line items have tracking number specified   * `ALL`: all of line items have tracking number specified.
        OffsetDateTime lineItemsBoughtAtLte = OffsetDateTime.now(); // OffsetDateTime | Latest line item bought date. The upper bound of date time range from which checkout forms will be taken.
        OffsetDateTime lineItemsBoughtAtGte = OffsetDateTime.now(); // OffsetDateTime | Latest line item bought date. The lower bound of date time range from which checkout forms will be taken.
        String paymentId = "paymentId_example"; // String | Find checkout-forms having specified payment id.
        String surchargesId = "surchargesId_example"; // String | Find checkout-forms having specified surcharge id.
        String deliveryMethodId = "deliveryMethodId_example"; // String | Find checkout-forms having specified delivery method id.
        String buyerLogin = "buyerLogin_example"; // String | Find checkout-forms having specified buyer login.
        String marketplaceId = "marketplaceId_example"; // String | Find checkout-forms of orders purchased on specified marketplace.
        OffsetDateTime updatedAtLte = OffsetDateTime.now(); // OffsetDateTime | Checkout form last modification date. The upper bound of date time range from which checkout forms will be taken.
        OffsetDateTime updatedAtGte = OffsetDateTime.now(); // OffsetDateTime | Checkout form last modification date. The lower bound of date time range from which checkout forms will be taken.
        String sort = "lineItems.boughtAt"; // String | The results' sorting order. No prefix in the value means ascending order. `-` prefix means descending order. If you don't provide the sort parameter, the list is sorted by line item boughtAt date, descending.
        try {
            CheckoutForms result = apiInstance.getListOfOrdersUsingGET(offset, limit, status, fulfillmentStatus, fulfillmentShipmentSummaryLineItemsSent, lineItemsBoughtAtLte, lineItemsBoughtAtGte, paymentId, surchargesId, deliveryMethodId, buyerLogin, marketplaceId, updatedAtLte, updatedAtGte, sort);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OrderManagementApi#getListOfOrdersUsingGET");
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
| **offset** | **Integer**| Index of first returned checkout-form from all search results. | [optional] [default to 0] |
| **limit** | **Integer**| Maximum number of checkout-forms in response. | [optional] [default to 100] |
| **status** | **String**| Specify status value that checkout-forms must have to be included in the output. Allowed values are:   * &#x60;BOUGHT&#x60;: purchase without checkout form filled in.   * &#x60;FILLED_IN&#x60;: checkout form filled in but payment is not completed yet so data could still change.   * &#x60;READY_FOR_PROCESSING&#x60;: payment completed. Purchase is ready for processing.   * &#x60;CANCELLED&#x60;: purchase cancelled by buyer. | [optional] |
| **fulfillmentStatus** | **String**| Specify seller status value that checkout-forms must have to be included in the output. Allowed values are:   * &#x60;NEW&#x60;   * &#x60;PROCESSING&#x60;   * &#x60;READY_FOR_SHIPMENT&#x60;   * &#x60;READY_FOR_PICKUP&#x60;   * &#x60;SENT&#x60;   * &#x60;PICKED_UP&#x60;   * &#x60;CANCELLED&#x60;   * &#x60;SUSPENDED&#x60;   * &#x60;RETURNED&#x60;. | [optional] |
| **fulfillmentShipmentSummaryLineItemsSent** | **String**| Specify filter for line items sending status. Allowed values are:   * &#x60;NONE&#x60;: none of line items have tracking number specified   * &#x60;SOME&#x60;: some of line items have tracking number specified   * &#x60;ALL&#x60;: all of line items have tracking number specified. | [optional] |
| **lineItemsBoughtAtLte** | **OffsetDateTime**| Latest line item bought date. The upper bound of date time range from which checkout forms will be taken. | [optional] |
| **lineItemsBoughtAtGte** | **OffsetDateTime**| Latest line item bought date. The lower bound of date time range from which checkout forms will be taken. | [optional] |
| **paymentId** | **String**| Find checkout-forms having specified payment id. | [optional] |
| **surchargesId** | **String**| Find checkout-forms having specified surcharge id. | [optional] |
| **deliveryMethodId** | **String**| Find checkout-forms having specified delivery method id. | [optional] |
| **buyerLogin** | **String**| Find checkout-forms having specified buyer login. | [optional] |
| **marketplaceId** | **String**| Find checkout-forms of orders purchased on specified marketplace. | [optional] |
| **updatedAtLte** | **OffsetDateTime**| Checkout form last modification date. The upper bound of date time range from which checkout forms will be taken. | [optional] |
| **updatedAtGte** | **OffsetDateTime**| Checkout form last modification date. The lower bound of date time range from which checkout forms will be taken. | [optional] |
| **sort** | **String**| The results&#39; sorting order. No prefix in the value means ascending order. &#x60;-&#x60; prefix means descending order. If you don&#39;t provide the sort parameter, the list is sorted by line item boughtAt date, descending. | [optional] [enum: lineItems.boughtAt, -lineItems.boughtAt, updatedAt, -updatedAt] |

### Return type

[**CheckoutForms**](CheckoutForms.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **400** | Bad Request - Returned when request parameters contains illegal values.  |  -  |
| **401** | Unauthorized |  -  |
| **406** | Not Acceptable |  -  |
| **422** | Unprocessable Entity - Returned when limit or offset value is outside an acceptable range  |  -  |


## getOrderEventsStatisticsUsingGET

> OrderEventStats getOrderEventsStatisticsUsingGET()

Get order events statistics

Use this resource to returns object that contains event id and occurrence date of the latest event. It gives you current starting point for reading events. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-znalezc-najnowsze-zdarzenie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-find-the-newest-event\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OrderManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OrderManagementApi apiInstance = new OrderManagementApi(defaultClient);
        try {
            OrderEventStats result = apiInstance.getOrderEventsStatisticsUsingGET();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OrderManagementApi#getOrderEventsStatisticsUsingGET");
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

[**OrderEventStats**](OrderEventStats.md)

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


## getOrderEventsUsingGET

> OrderEventsList getOrderEventsUsingGET(from, type, limit)

Get order events

Use this resource to return events that allow you to monitor actions which clients perform, i.e. making a purchase, filling in the checkout form (FOD), finishing payment process, making a surcharge. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#dziennik-zdarzen\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#event-log\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OrderManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OrderManagementApi apiInstance = new OrderManagementApi(defaultClient);
        String from = "from_example"; // String | You can use the event ID to retrieve subsequent chunks of events.
        List<String> type = Arrays.asList(); // List<String> | Specify array of event types for filtering. Allowed values are:   * `BOUGHT`: purchase without checkout form filled in   * `FILLED_IN`: checkout form filled in but payment is not completed yet so data could still change   * `READY_FOR_PROCESSING`: payment completed. Purchase is ready for processing   * `BUYER_CANCELLED`: purchase was cancelled by buyer   * `FULFILLMENT_STATUS_CHANGED`: fulfillment status changed   * `AUTO_CANCELLED`: purchase was cancelled automatically by Allegro.
        Integer limit = 100; // Integer | The maximum number of events returned in the response.
        try {
            OrderEventsList result = apiInstance.getOrderEventsUsingGET(from, type, limit);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OrderManagementApi#getOrderEventsUsingGET");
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
| **from** | **String**| You can use the event ID to retrieve subsequent chunks of events. | [optional] |
| **type** | [**List&lt;String&gt;**](String.md)| Specify array of event types for filtering. Allowed values are:   * &#x60;BOUGHT&#x60;: purchase without checkout form filled in   * &#x60;FILLED_IN&#x60;: checkout form filled in but payment is not completed yet so data could still change   * &#x60;READY_FOR_PROCESSING&#x60;: payment completed. Purchase is ready for processing   * &#x60;BUYER_CANCELLED&#x60;: purchase was cancelled by buyer   * &#x60;FULFILLMENT_STATUS_CHANGED&#x60;: fulfillment status changed   * &#x60;AUTO_CANCELLED&#x60;: purchase was cancelled automatically by Allegro. | [optional] |
| **limit** | **Integer**| The maximum number of events returned in the response. | [optional] [default to 100] |

### Return type

[**OrderEventsList**](OrderEventsList.md)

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
| **422** | Unprocessable Entity - Returned when query parameters are incorrect. |  -  |


## getOrderInvoicesDetails

> CheckoutFormsOrderInvoices getOrderInvoicesDetails(id)

Get order invoices details

Use to get invoices details including antivirus scan results and EPT invoice verification status. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-pobrac-informacje-o-fakturach-dodanych-do-zamowienia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#retrieve-information-about-invoices\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OrderManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OrderManagementApi apiInstance = new OrderManagementApi(defaultClient);
        String id = "id_example"; // String | Order identifier.
        try {
            CheckoutFormsOrderInvoices result = apiInstance.getOrderInvoicesDetails(id);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OrderManagementApi#getOrderInvoicesDetails");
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
| **id** | **String**| Order identifier. | |

### Return type

[**CheckoutFormsOrderInvoices**](CheckoutFormsOrderInvoices.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Invoices fetched successfully |  -  |
| **403** | You do not have permission to access this order |  -  |
| **404** | Order with given id does not exist |  -  |


## getOrderShipmentsUsingGET

> CheckoutFormOrderWaybillResponse getOrderShipmentsUsingGET(id)

Get a list of parcel tracking numbers

Get a list of parcel tracking numbers currently assigned to the order. Orders can be retrieved using REST API resource GET /order/checkout-forms. Please note that the shipment list may contain parcel tracking numbers added through other channels such as Moje Allegro or by the carrier that delivers the parcel. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-pobrac-numery-przesylek-dodane-do-zamowienia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#retrieving-tracking-numbers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OrderManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OrderManagementApi apiInstance = new OrderManagementApi(defaultClient);
        String id = "id_example"; // String | Order identifier.
        try {
            CheckoutFormOrderWaybillResponse result = apiInstance.getOrderShipmentsUsingGET(id);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OrderManagementApi#getOrderShipmentsUsingGET");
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
| **id** | **String**| Order identifier. | |

### Return type

[**CheckoutFormOrderWaybillResponse**](CheckoutFormOrderWaybillResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Returns a list of parcel tracking numbers (shipments) |  -  |
| **401** | Authentication failed, e.g. token is expired |  -  |
| **404** | Order not found or doesn’t belong to the seller |  -  |


## getOrdersCarriersUsingGET

> OrdersShippingCarriersResponse getOrdersCarriersUsingGET()

Get a list of available shipping carriers

Shipping carriers are essential to provide accurate tracking experience for customers. Use this resource to get a list of all available shipping carriers.  The response of this resource can be stored in accordance with returned caching headers. Read more: &lt;a href&#x3D;\&quot;../../news/nowy-zasob-do-pobrania-identyfikatorow-przewoznikow-8dmljjGRGUE\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resource-to-retrieve-available-delivery-company-id-VL6zDDdr4hk\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OrderManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        // Configure OAuth2 access token for authorization: bearer-token-for-application
        OAuth bearer-token-for-application = (OAuth) defaultClient.getAuthentication("bearer-token-for-application");
        bearer-token-for-application.setAccessToken("YOUR ACCESS TOKEN");

        OrderManagementApi apiInstance = new OrderManagementApi(defaultClient);
        try {
            OrdersShippingCarriersResponse result = apiInstance.getOrdersCarriersUsingGET();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OrderManagementApi#getOrdersCarriersUsingGET");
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

[**OrdersShippingCarriersResponse**](OrdersShippingCarriersResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user), [bearer-token-for-application](../README.md#bearer-token-for-application)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | List of available shipping carriers. |  -  |
| **401** | Unauthorized |  -  |
| **404** | Not Found |  -  |


## getOrdersDetailsUsingGET

> CheckoutForm getOrdersDetailsUsingGET(id)

Get an order&#39;s details

Use this resource to get an order details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#szczegoly-zamowienia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#order-details\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OrderManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OrderManagementApi apiInstance = new OrderManagementApi(defaultClient);
        UUID id = UUID.fromString("29738e61-7f6a-11e8-ac45-09db60ede9d6"); // UUID | Checkout form identifier.
        try {
            CheckoutForm result = apiInstance.getOrdersDetailsUsingGET(id);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OrderManagementApi#getOrdersDetailsUsingGET");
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
| **id** | **UUID**| Checkout form identifier. | |

### Return type

[**CheckoutForm**](CheckoutForm.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **404** | Not Found |  -  |
| **406** | Not Acceptable |  -  |
| **422** | Unprocessable Entity - Returned when order id is malformed UUID.  |  -  |


## getParcelTrackingUsingGET

> CarrierParcelTrackingResponse getParcelTrackingUsingGET(carrierId, waybill)

Get carrier parcel tracking history

Get tracking history for parcels. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-przesylkami-przez-wysylam-z-allegro-LRVjK7K21sY#jak-pobrac-historie-statusow-przesylek\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-parcels-via-ship-with-allegro-ZM9YAyGKWTV#how-to-retrieve-parcels-statuses-history\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OrderManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        // Configure OAuth2 access token for authorization: bearer-token-for-application
        OAuth bearer-token-for-application = (OAuth) defaultClient.getAuthentication("bearer-token-for-application");
        bearer-token-for-application.setAccessToken("YOUR ACCESS TOKEN");

        OrderManagementApi apiInstance = new OrderManagementApi(defaultClient);
        String carrierId = "carrierId_example"; // String | Carrier identifier.
        List<String> waybill = Arrays.asList(); // List<String> | Waybill number (parcel tracking number). Example: `waybill=AAA0000E5D201&waybill=BBB00000E5D202` - returns parcel tracking history for `AAA0000E5D201` as well as for `BBB00000E5D202`.
        try {
            CarrierParcelTrackingResponse result = apiInstance.getParcelTrackingUsingGET(carrierId, waybill);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OrderManagementApi#getParcelTrackingUsingGET");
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
| **carrierId** | **String**| Carrier identifier. | |
| **waybill** | [**List&lt;String&gt;**](String.md)| Waybill number (parcel tracking number). Example: &#x60;waybill&#x3D;AAA0000E5D201&amp;waybill&#x3D;BBB00000E5D202&#x60; - returns parcel tracking history for &#x60;AAA0000E5D201&#x60; as well as for &#x60;BBB00000E5D202&#x60;. | |

### Return type

[**CarrierParcelTrackingResponse**](CarrierParcelTrackingResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user), [bearer-token-for-application](../README.md#bearer-token-for-application)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Returns parcel tracking history for given waybills |  -  |
| **400** | Bad request, e.g. unknown carrier id, missing or too many waybills in query parameter |  -  |
| **401** | Unauthorized, e.g. token is expired |  -  |


## setOrderFulfillmentUsingPUT

> setOrderFulfillmentUsingPUT(id, checkoutFormFulfillment, checkoutFormRevision)

Set seller order status

Use to set seller order status. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#zmiana-statusu-realizacji-zamowienia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#order-fulfillment-status-change\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OrderManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OrderManagementApi apiInstance = new OrderManagementApi(defaultClient);
        String id = "id_example"; // String | Order identifier.
        CheckoutFormFulfillment checkoutFormFulfillment = new CheckoutFormFulfillment(); // CheckoutFormFulfillment | request
        String checkoutFormRevision = "819b5836"; // String | Checkout form revision.
        try {
            apiInstance.setOrderFulfillmentUsingPUT(id, checkoutFormFulfillment, checkoutFormRevision);
        } catch (ApiException e) {
            System.err.println("Exception when calling OrderManagementApi#setOrderFulfillmentUsingPUT");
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
| **id** | **String**| Order identifier. | |
| **checkoutFormFulfillment** | [**CheckoutFormFulfillment**](CheckoutFormFulfillment.md)| request | |
| **checkoutFormRevision** | **String**| Checkout form revision. | [optional] |

### Return type

null (empty response body)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | Fulfillment set successfully |  -  |
| **401** | Authentication failed, e.g. token is expired |  -  |
| **404** | Order not found or doesn’t belong to the seller |  -  |
| **409** | Conflict. Provided revision is outdated. |  -  |
| **422** | Some of the provided data is invalid, e.g. unrecognized status value or given status is not allowed to be set (e.g. &#x60;RETURNED&#x60; status). |  -  |


## uploadOrderInvoiceFile

> uploadOrderInvoiceFile(id, invoiceId, body)

Upload invoice file

Use to upload invoice file to match created invoice metadata. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-dodac-fakture-do-zamowienia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#add-an-invoice-to-the-order\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OrderManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OrderManagementApi apiInstance = new OrderManagementApi(defaultClient);
        String id = "id_example"; // String | Order identifier.
        String invoiceId = "invoiceId_example"; // String | Invoice identifier.
        File body = new File("/path/to/file"); // File | 
        try {
            apiInstance.uploadOrderInvoiceFile(id, invoiceId, body);
        } catch (ApiException e) {
            System.err.println("Exception when calling OrderManagementApi#uploadOrderInvoiceFile");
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
| **id** | **String**| Order identifier. | |
| **invoiceId** | **String**| Invoice identifier. | |
| **body** | **File**|  | [optional] |

### Return type

null (empty response body)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/pdf
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Invoice file uploaded successfully |  -  |
| **403** | You do not have permission to access this order |  -  |
| **404** | Order or invoice with given id does not exist |  -  |
| **409** | Invoice with given id already has invoice file uploaded |  -  |
| **413** | The file is too large. Max file size is 3MB |  -  |
| **422** | Uploaded file is empty or order&#39;s payment is rejected |  -  |

