# ShipmentManagementApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**cancelShipment**](ShipmentManagementApi.md#cancelShipment) | **POST** /shipment-management/shipments/cancel-commands | Cancel shipment |
| [**createNewShipment**](ShipmentManagementApi.md#createNewShipment) | **POST** /shipment-management/shipments/create-commands | Create new shipment |
| [**createPickup**](ShipmentManagementApi.md#createPickup) | **POST** /shipment-management/pickups/create-commands | Request shipments pickup |
| [**createPickupStatus**](ShipmentManagementApi.md#createPickupStatus) | **GET** /shipment-management/pickups/create-commands/{commandId} | Create pickup command status |
| [**getDeliveryServices**](ShipmentManagementApi.md#getDeliveryServices) | **GET** /shipment-management/delivery-services | Get available delivery services |
| [**getPickupDetails**](ShipmentManagementApi.md#getPickupDetails) | **GET** /shipment-management/pickups/{pickupId} | Get pickup details |
| [**getPickupProposals**](ShipmentManagementApi.md#getPickupProposals) | **POST** /shipment-management/pickup-proposals | Get shipments pickup proposals |
| [**getShipmentCancellationStatus**](ShipmentManagementApi.md#getShipmentCancellationStatus) | **GET** /shipment-management/shipments/cancel-commands/{commandId} | Get shipment cancellation status |
| [**getShipmentCreationStatus**](ShipmentManagementApi.md#getShipmentCreationStatus) | **GET** /shipment-management/shipments/create-commands/{commandId} | Get shipment creation command status |
| [**getShipmentDetails**](ShipmentManagementApi.md#getShipmentDetails) | **GET** /shipment-management/shipments/{shipmentId} | Get shipment details |
| [**getShipmentLabels**](ShipmentManagementApi.md#getShipmentLabels) | **POST** /shipment-management/label | Get shipments labels |
| [**getShipmentProtocol**](ShipmentManagementApi.md#getShipmentProtocol) | **POST** /shipment-management/protocol | Get shipments protocol |



## cancelShipment

> ShipmentCancelCommandDto cancelShipment(shipmentCancelCommandDto)

Cancel shipment

Use this resource to cancel parcel. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-przesylkami-przez-wysylam-z-allegro-LRVjK7K21sY#jak-anulowac-paczke\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-parcels-via-ship-with-allegro-ZM9YAyGKWTV#how-to-cancel-a-shipment\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ShipmentManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ShipmentManagementApi apiInstance = new ShipmentManagementApi(defaultClient);
        ShipmentCancelCommandDto shipmentCancelCommandDto = new ShipmentCancelCommandDto(); // ShipmentCancelCommandDto | 
        try {
            ShipmentCancelCommandDto result = apiInstance.cancelShipment(shipmentCancelCommandDto);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ShipmentManagementApi#cancelShipment");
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
| **shipmentCancelCommandDto** | [**ShipmentCancelCommandDto**](ShipmentCancelCommandDto.md)|  | |

### Return type

[**ShipmentCancelCommandDto**](ShipmentCancelCommandDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  * Retry-After - Suggested time interval (in seconds) between follow-up command status queries. <br>  |
| **400** | Bad request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |


## createNewShipment

> ShipmentCreateCommandDto createNewShipment(shipmentCreateCommandDto)

Create new shipment

Use this resource to create shipment for delivery. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-przesylkami-przez-wysylam-z-allegro-LRVjK7K21sY#jak-utworzyc-nowa-paczke\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-parcels-via-ship-with-allegro-ZM9YAyGKWTV#how-to-create-a-new-shipment\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ShipmentManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ShipmentManagementApi apiInstance = new ShipmentManagementApi(defaultClient);
        ShipmentCreateCommandDto shipmentCreateCommandDto = new ShipmentCreateCommandDto(); // ShipmentCreateCommandDto | 
        try {
            ShipmentCreateCommandDto result = apiInstance.createNewShipment(shipmentCreateCommandDto);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ShipmentManagementApi#createNewShipment");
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
| **shipmentCreateCommandDto** | [**ShipmentCreateCommandDto**](ShipmentCreateCommandDto.md)|  | |

### Return type

[**ShipmentCreateCommandDto**](ShipmentCreateCommandDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  * Retry-After - Suggested time interval (in seconds) between follow-up command status queries. <br>  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **504** | Gateway Timeout |  -  |


## createPickup

> PickupCreateCommandDto createPickup(pickupCreateCommandDto)

Request shipments pickup

Use this resource to request a pickup of shipments. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-przesylkami-przez-wysylam-z-allegro-LRVjK7K21sY#jak-zamowic-odbior-paczek-przez-kuriera\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-parcels-via-ship-with-allegro-ZM9YAyGKWTV#how-to-request-shipment-pickup-by-a-courier\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ShipmentManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ShipmentManagementApi apiInstance = new ShipmentManagementApi(defaultClient);
        PickupCreateCommandDto pickupCreateCommandDto = new PickupCreateCommandDto(); // PickupCreateCommandDto | 
        try {
            PickupCreateCommandDto result = apiInstance.createPickup(pickupCreateCommandDto);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ShipmentManagementApi#createPickup");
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
| **pickupCreateCommandDto** | [**PickupCreateCommandDto**](PickupCreateCommandDto.md)|  | |

### Return type

[**PickupCreateCommandDto**](PickupCreateCommandDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  * Retry-After - Suggested time interval (in seconds) between follow-up command status queries. <br>  |
| **400** | Bad request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |


## createPickupStatus

> CreatePickupCommandStatusDto createPickupStatus(commandId)

Create pickup command status

Use this resource to get pickup request status. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-przesylkami-przez-wysylam-z-allegro-LRVjK7K21sY#jak-sprawdzic-status-zamowienia-odbioru-paczek\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-parcels-via-ship-with-allegro-ZM9YAyGKWTV#how-to-check-shipment-pickup-request-status\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ShipmentManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ShipmentManagementApi apiInstance = new ShipmentManagementApi(defaultClient);
        String commandId = "14e142cf-e8e0-48cc-bcf6-399b5fd90b32"; // String | Command UUID.
        try {
            CreatePickupCommandStatusDto result = apiInstance.createPickupStatus(commandId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ShipmentManagementApi#createPickupStatus");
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
| **commandId** | **String**| Command UUID. | |

### Return type

[**CreatePickupCommandStatusDto**](CreatePickupCommandStatusDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  * Retry-After - Suggested time interval (in seconds) between follow-up command status queries. <br>  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **504** | Gateway Timeout |  -  |


## getDeliveryServices

> DeliveryServicesDto getDeliveryServices()

Get available delivery services

Use this resource to get delivery services available for user. It returns services provided by Allegro and contracts with carriers owned by user and configured by GUI. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-przesylkami-przez-wysylam-z-allegro-LRVjK7K21sY#jak-pobrac-liste-uslug-dostawy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-parcels-via-ship-with-allegro-ZM9YAyGKWTV#how-to-retrieve-a-list-of-delivery-services\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ShipmentManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ShipmentManagementApi apiInstance = new ShipmentManagementApi(defaultClient);
        try {
            DeliveryServicesDto result = apiInstance.getDeliveryServices();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ShipmentManagementApi#getDeliveryServices");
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

[**DeliveryServicesDto**](DeliveryServicesDto.md)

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
| **504** | Gateway Timeout |  -  |


## getPickupDetails

> PickupDto getPickupDetails(pickupId)

Get pickup details

Use this resource to get pickup details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-przesylkami-przez-wysylam-z-allegro-LRVjK7K21sY#jak-sprawdzic-status-zamowienia-odbioru-paczek\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-parcels-via-ship-with-allegro-ZM9YAyGKWTV#how-to-check-shipment-pickup-request-status\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ShipmentManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ShipmentManagementApi apiInstance = new ShipmentManagementApi(defaultClient);
        String pickupId = "pickupId_example"; // String | Pickup ID.
        try {
            PickupDto result = apiInstance.getPickupDetails(pickupId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ShipmentManagementApi#getPickupDetails");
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
| **pickupId** | **String**| Pickup ID. | |

### Return type

[**PickupDto**](PickupDto.md)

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
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **504** | Gateway Timeout |  -  |


## getPickupProposals

> List&lt;PickupProposalsResponseDto&gt; getPickupProposals(pickupProposalsRequestDto)

Get shipments pickup proposals

Use this resource to get parcels pickup date proposals. Pickup takes place, when courier arrives to take parcels for shipment. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-przesylkami-przez-wysylam-z-allegro-LRVjK7K21sY#jak-sprawdzic-proponowana-date-odbioru-paczek-przez-kuriera\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-parcels-via-ship-with-allegro-ZM9YAyGKWTV#how-to-check-pickup-date-proposals\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ShipmentManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ShipmentManagementApi apiInstance = new ShipmentManagementApi(defaultClient);
        PickupProposalsRequestDto pickupProposalsRequestDto = new PickupProposalsRequestDto(); // PickupProposalsRequestDto | 
        try {
            List<PickupProposalsResponseDto> result = apiInstance.getPickupProposals(pickupProposalsRequestDto);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ShipmentManagementApi#getPickupProposals");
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
| **pickupProposalsRequestDto** | [**PickupProposalsRequestDto**](PickupProposalsRequestDto.md)|  | |

### Return type

[**List&lt;PickupProposalsResponseDto&gt;**](PickupProposalsResponseDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **400** | Bad request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **504** | Gateway Timeout |  -  |


## getShipmentCancellationStatus

> CancelShipmentCommandStatusDto getShipmentCancellationStatus(commandId)

Get shipment cancellation status

Use this resource to get parcel cancellation status. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-przesylkami-przez-wysylam-z-allegro-LRVjK7K21sY#jak-sprawdzic-status-anulowania-paczki\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-parcels-via-ship-with-allegro-ZM9YAyGKWTV#how-to-check-shipment-cancellation-status\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ShipmentManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ShipmentManagementApi apiInstance = new ShipmentManagementApi(defaultClient);
        String commandId = "14e142cf-e8e0-48cc-bcf6-399b5fd90b32"; // String | Command UUID.
        try {
            CancelShipmentCommandStatusDto result = apiInstance.getShipmentCancellationStatus(commandId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ShipmentManagementApi#getShipmentCancellationStatus");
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
| **commandId** | **String**| Command UUID. | |

### Return type

[**CancelShipmentCommandStatusDto**](CancelShipmentCommandStatusDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  * Retry-After - Suggested time interval (in seconds) between follow-up command status queries. <br>  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **504** | Gateway Timeout |  -  |


## getShipmentCreationStatus

> CreateShipmentCommandStatusDto getShipmentCreationStatus(commandId)

Get shipment creation command status

Use this resource to get shipment creation status. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-przesylkami-przez-wysylam-z-allegro-LRVjK7K21sY#jak-sprawdzic-status-utworzenia-paczki\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-parcels-via-ship-with-allegro-ZM9YAyGKWTV#how-to-check-the-creation-status-of-a-shipment\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ShipmentManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ShipmentManagementApi apiInstance = new ShipmentManagementApi(defaultClient);
        String commandId = "14e142cf-e8e0-48cc-bcf6-399b5fd90b32"; // String | Command UUID.
        try {
            CreateShipmentCommandStatusDto result = apiInstance.getShipmentCreationStatus(commandId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ShipmentManagementApi#getShipmentCreationStatus");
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
| **commandId** | **String**| Command UUID. | |

### Return type

[**CreateShipmentCommandStatusDto**](CreateShipmentCommandStatusDto.md)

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
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **504** | Gateway Timeout |  -  |


## getShipmentDetails

> ShipmentDto getShipmentDetails(shipmentId)

Get shipment details

Use this resource to get parcel details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-przesylkami-przez-wysylam-z-allegro-LRVjK7K21sY#jak-pobrac-szczegolowe-informacje-o-paczce\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-parcels-via-ship-with-allegro-ZM9YAyGKWTV#how-to-retrieve-shipment-details\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ShipmentManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ShipmentManagementApi apiInstance = new ShipmentManagementApi(defaultClient);
        String shipmentId = "shipmentId_example"; // String | Shipment id.
        try {
            ShipmentDto result = apiInstance.getShipmentDetails(shipmentId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ShipmentManagementApi#getShipmentDetails");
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
| **shipmentId** | **String**| Shipment id. | |

### Return type

[**ShipmentDto**](ShipmentDto.md)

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
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **504** | Gateway Timeout |  -  |


## getShipmentLabels

> File getShipmentLabels(labelRequestDto)

Get shipments labels

Use this resource to get label for created shipment. &lt;br/&gt;Returned content type depends on created shipment. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-przesylkami-przez-wysylam-z-allegro-LRVjK7K21sY#jak-utworzyc-etykiete-na-paczke\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-parcels-via-ship-with-allegro-ZM9YAyGKWTV#how-to-create-a-label-for-shipment\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ShipmentManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ShipmentManagementApi apiInstance = new ShipmentManagementApi(defaultClient);
        LabelRequestDto labelRequestDto = new LabelRequestDto(); // LabelRequestDto | 
        try {
            File result = apiInstance.getShipmentLabels(labelRequestDto);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ShipmentManagementApi#getShipmentLabels");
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
| **labelRequestDto** | [**LabelRequestDto**](LabelRequestDto.md)|  | |

### Return type

[**File**](File.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/octet-stream, application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **204** | No Label For Given Parcel |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Shipment Not Found |  -  |
| **504** | Gateway Timeout |  -  |


## getShipmentProtocol

> File getShipmentProtocol(shipmentIdsDto)

Get shipments protocol

Protocol availability depends on Carrier. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-przesylkami-przez-wysylam-z-allegro-LRVjK7K21sY#jak-pobrac-protokol-nadania-przesylek\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-parcels-via-ship-with-allegro-ZM9YAyGKWTV#how-to-retrieve-shipment-protocol\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ShipmentManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ShipmentManagementApi apiInstance = new ShipmentManagementApi(defaultClient);
        ShipmentIdsDto shipmentIdsDto = new ShipmentIdsDto(); // ShipmentIdsDto | 
        try {
            File result = apiInstance.getShipmentProtocol(shipmentIdsDto);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ShipmentManagementApi#getShipmentProtocol");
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
| **shipmentIdsDto** | [**ShipmentIdsDto**](ShipmentIdsDto.md)|  | |

### Return type

[**File**](File.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/octet-stream, application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **204** | No Protocol For Given Parcels |  -  |
| **401** | Unauthorized |  -  |
| **400** | Bad Request |  -  |
| **403** | Forbidden |  -  |
| **404** | Shipment Not Found |  -  |
| **504** | Gateway Timeout |  -  |

