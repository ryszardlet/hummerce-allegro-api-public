# BadgeCampaignsApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**badgeApplicationsGetAll**](BadgeCampaignsApi.md#badgeApplicationsGetAll) | **GET** /sale/badge-applications | Get a list of badge applications |
| [**badgeApplicationsGetOne**](BadgeCampaignsApi.md#badgeApplicationsGetOne) | **GET** /sale/badge-applications/{applicationId} | Get a badge application details |
| [**badgeCampaignsGetAll**](BadgeCampaignsApi.md#badgeCampaignsGetAll) | **GET** /sale/badge-campaigns | Get a list of available badge campaigns |
| [**badgeOperationsGetOne**](BadgeCampaignsApi.md#badgeOperationsGetOne) | **GET** /sale/badge-operations/{operationId} | Get badge operation details |
| [**getBadges**](BadgeCampaignsApi.md#getBadges) | **GET** /sale/badges | Get a list of badges |
| [**patchBadge**](BadgeCampaignsApi.md#patchBadge) | **PATCH** /sale/badges/offers/{offerId}/campaigns/{campaignId} | Update campaign badge for the given offer |
| [**postBadges**](BadgeCampaignsApi.md#postBadges) | **POST** /sale/badges | Apply for badge in selected offer |



## badgeApplicationsGetAll

> BadgeApplications badgeApplicationsGetAll(campaignId, offerId, offset, limit)

Get a list of badge applications

Use this resource to get a list of badge applications. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#pobierz-swoje-zgloszenia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#retrieve-all-campaign-applications\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.BadgeCampaignsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        BadgeCampaignsApi apiInstance = new BadgeCampaignsApi(defaultClient);
        String campaignId = "campaignId_example"; // String | Campaign ID.
        String offerId = "offerId_example"; // String | Offer ID.
        Integer offset = 56; // Integer | Offset.
        Integer limit = 50; // Integer | The maximum number of applications returned in the response.
        try {
            BadgeApplications result = apiInstance.badgeApplicationsGetAll(campaignId, offerId, offset, limit);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BadgeCampaignsApi#badgeApplicationsGetAll");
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
| **campaignId** | **String**| Campaign ID. | [optional] |
| **offerId** | **String**| Offer ID. | [optional] |
| **offset** | **Integer**| Offset. | [optional] |
| **limit** | **Integer**| The maximum number of applications returned in the response. | [optional] [default to 50] |

### Return type

[**BadgeApplications**](BadgeApplications.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully returned badge applications list. |  -  |
| **400** | Invalid values supplied in the query parameters. |  -  |
| **401** | Unauthorized. |  -  |
| **403** | The account is not a Business Account. |  -  |


## badgeApplicationsGetOne

> BadgeApplication badgeApplicationsGetOne(applicationId)

Get a badge application details

Use this resource to get a badge application details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#pobierz-dane-zgloszenie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#retrieve-campaign-application\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.BadgeCampaignsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        BadgeCampaignsApi apiInstance = new BadgeCampaignsApi(defaultClient);
        String applicationId = "applicationId_example"; // String | Badge application ID.
        try {
            BadgeApplication result = apiInstance.badgeApplicationsGetOne(applicationId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BadgeCampaignsApi#badgeApplicationsGetOne");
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
| **applicationId** | **String**| Badge application ID. | |

### Return type

[**BadgeApplication**](BadgeApplication.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully returned badge application. |  -  |
| **401** | Unauthorized. |  -  |
| **403** | The account is not a Business Account. |  -  |
| **404** | Badge application not found. |  -  |


## badgeCampaignsGetAll

> GetBadgeCampaignsList badgeCampaignsGetAll(marketplaceId)

Get a list of available badge campaigns

Badge campaigns are another way to promote your offers. You can apply for a badge, which - depending on a type - will be displayed on your offer page of on the list of offers. First - use this resource to get a list of all available badge campaigns at the moment, then use *POST /sale/badges* to apply for badge. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#lista-dostepnych-kampanii\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#list-of-available-campaigns\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.BadgeCampaignsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        BadgeCampaignsApi apiInstance = new BadgeCampaignsApi(defaultClient);
        String marketplaceId = "allegro-pl"; // String | The marketplace of campaigns.
        try {
            GetBadgeCampaignsList result = apiInstance.badgeCampaignsGetAll(marketplaceId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BadgeCampaignsApi#badgeCampaignsGetAll");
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
| **marketplaceId** | **String**| The marketplace of campaigns. | [optional] |

### Return type

[**GetBadgeCampaignsList**](GetBadgeCampaignsList.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | List of available badge campaigns. |  -  |
| **400** | Invalid values supplied in the query parameters. |  -  |
| **401** | Unauthorized. |  -  |
| **403** | The account is not a Business Account. |  -  |


## badgeOperationsGetOne

> BadgeOperation badgeOperationsGetOne(operationId)

Get badge operation details

Use this resource to get badge operation details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#zmiana-ceny-i-zakonczenie-oznaczenia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#change-price-and-finish-badge\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.BadgeCampaignsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        BadgeCampaignsApi apiInstance = new BadgeCampaignsApi(defaultClient);
        String operationId = "operationId_example"; // String | Badge operation ID.
        try {
            BadgeOperation result = apiInstance.badgeOperationsGetOne(operationId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BadgeCampaignsApi#badgeOperationsGetOne");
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
| **operationId** | **String**| Badge operation ID. | |

### Return type

[**BadgeOperation**](BadgeOperation.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully returned badge operation details. |  -  |
| **401** | Unauthorized. |  -  |
| **403** | You don&#39;t have permission to access this resource. |  -  |
| **404** | Badge operation not found. |  -  |


## getBadges

> BadgesList getBadges(marketplaceId, offerId, offset, limit)

Get a list of badges

Use this resource to get a list of badges in authorized seller&#39;s offers. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#kampanie-przypisane-do-ofert\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#check-badges-assigned-to-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.BadgeCampaignsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        BadgeCampaignsApi apiInstance = new BadgeCampaignsApi(defaultClient);
        String marketplaceId = "allegro-pl"; // String | The marketplace of badges.
        String offerId = "offerId_example"; // String | Offer ID.
        Integer offset = 56; // Integer | Offset.
        Integer limit = 50; // Integer | The maximum number of badges returned in the response.
        try {
            BadgesList result = apiInstance.getBadges(marketplaceId, offerId, offset, limit);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BadgeCampaignsApi#getBadges");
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
| **marketplaceId** | **String**| The marketplace of badges. | |
| **offerId** | **String**| Offer ID. | [optional] |
| **offset** | **Integer**| Offset. | [optional] |
| **limit** | **Integer**| The maximum number of badges returned in the response. | [optional] [default to 50] |

### Return type

[**BadgesList**](BadgesList.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully returned list of badges. |  -  |
| **400** | Invalid values supplied in the query parameters. |  -  |
| **401** | Unauthorized. |  -  |
| **403** | The account is not a Business Account. |  -  |


## patchBadge

> PatchBadge202Response patchBadge(offerId, campaignId, badgePatchRequest)

Update campaign badge for the given offer

This resource allows you to update a campaign badge for the given offer. You can use *Location* provided in header of the response to track your update status. Update offer price in a campaign or finish marking an offer in a campaign. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#zmiana-ceny-i-zakonczenie-oznaczenia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#change-price-and-finish-badge\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.BadgeCampaignsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        BadgeCampaignsApi apiInstance = new BadgeCampaignsApi(defaultClient);
        String offerId = "offerId_example"; // String | Offer ID.
        String campaignId = "campaignId_example"; // String | Campaign ID.
        BadgePatchRequest badgePatchRequest = new BadgePatchRequest(); // BadgePatchRequest | 
        try {
            PatchBadge202Response result = apiInstance.patchBadge(offerId, campaignId, badgePatchRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BadgeCampaignsApi#patchBadge");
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
| **offerId** | **String**| Offer ID. | |
| **campaignId** | **String**| Campaign ID. | |
| **badgePatchRequest** | [**BadgePatchRequest**](BadgePatchRequest.md)|  | [optional] |

### Return type

[**PatchBadge202Response**](PatchBadge202Response.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Successfully requested badge update. |  * Location - The location URI points to a resource that will display the status of the asynchronous processing. <br>  |
| **400** | Syntactically incorrect request. |  -  |
| **401** | Unauthorized. |  -  |
| **403** | You don&#39;t have permission to access this resource. |  -  |
| **404** | Resource not found. |  -  |
| **409** | Asynchronous badge operation for this offer already exists in status REQUESTED. |  -  |
| **422** | Validation error. Invalid parameters provided in the request. |  -  |


## postBadges

> BadgeApplication postBadges(badgeApplicationRequest)

Apply for badge in selected offer

This resource allows you to apply for a badge. Most badges involve additional fee charged. Your badge application will be verified and you will be notified about the verification status via e-mail. You can use *Location* provided in header of the response to track your application status. Application will be removed after 30 days when status of the application was changed form PROCESSED or DECLINED. Fees will be charged in accordance with Annex No. 1 to the   &lt;a href&#x3D;\&quot;https://allegro.pl/regulaminy/regulamin-strefy-okazji-9dGVAPB69In\&quot;     target&#x3D;\&quot;_blank\&quot;&gt;Daily deals zone terms and conditions&lt;/a&gt;.  By using this resource you agree to the   &lt;a href&#x3D;\&quot;https://allegro.pl/regulaminy/regulamin-strefy-okazji-9dGVAPB69In\&quot;     target&#x3D;\&quot;_blank\&quot;&gt;Daily deals zone terms and conditions&lt;/a&gt; or   &lt;a href&#x3D;\&quot;https://allegro.pl/regulaminy/regulamin-programu-bonusowego-prowizja-nawet-0-5-0KPkAE7wkcv\&quot;     target&#x3D;\&quot;_blank\&quot;&gt;Commission discount terms and conditions&lt;/a&gt;. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#zglos-oferte-do-kampanii\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#submit-offer-to-a-campaign\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.BadgeCampaignsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        BadgeCampaignsApi apiInstance = new BadgeCampaignsApi(defaultClient);
        BadgeApplicationRequest badgeApplicationRequest = new BadgeApplicationRequest(); // BadgeApplicationRequest | 
        try {
            BadgeApplication result = apiInstance.postBadges(badgeApplicationRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BadgeCampaignsApi#postBadges");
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
| **badgeApplicationRequest** | [**BadgeApplicationRequest**](BadgeApplicationRequest.md)|  | [optional] |

### Return type

[**BadgeApplication**](BadgeApplication.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | Successfully applied for a badge. |  -  |
| **400** | Syntactically incorrect request. |  -  |
| **401** | Unauthorized |  -  |
| **403** | The account is not a Business Account. |  -  |
| **422** | Validation error. Invalid parameters provided in the request. |  -  |

