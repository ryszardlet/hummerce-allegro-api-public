# AlleDiscountApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getAlleDiscountCampaigns**](AlleDiscountApi.md#getAlleDiscountCampaigns) | **GET** /sale/alle-discount/campaigns | List AlleDiscount campaigns |
| [**getOffersEligibleForAlleDiscount**](AlleDiscountApi.md#getOffersEligibleForAlleDiscount) | **GET** /sale/alle-discount/{campaignId}/eligible-offers | List eligible offers |
| [**getOffersSubmittedToAlleDiscount**](AlleDiscountApi.md#getOffersSubmittedToAlleDiscount) | **GET** /sale/alle-discount/{campaignId}/submitted-offers | List offer participations |
| [**getSubmitOfferToAlleDiscountCommandsStatus**](AlleDiscountApi.md#getSubmitOfferToAlleDiscountCommandsStatus) | **GET** /sale/alle-discount/submit-offer-commands/{commandId} | Get the offer submission command status |
| [**getWithdrawOfferFromAlleDiscountCommandsStatus**](AlleDiscountApi.md#getWithdrawOfferFromAlleDiscountCommandsStatus) | **GET** /sale/alle-discount/withdraw-offer-commands/{commandId} | Get the offer withdrawal command status |
| [**submitOfferToAlleDiscountCommands**](AlleDiscountApi.md#submitOfferToAlleDiscountCommands) | **POST** /sale/alle-discount/submit-offer-commands | Create submit offer command |
| [**withdrawOfferFromAlleDiscountCommands**](AlleDiscountApi.md#withdrawOfferFromAlleDiscountCommands) | **POST** /sale/alle-discount/withdraw-offer-commands | Create withdraw offer command |



## getAlleDiscountCampaigns

> AlleDiscountListCampaignsResponse getAlleDiscountCampaigns(campaignId)

List AlleDiscount campaigns

List current AlleDiscount campaigns. Each campaign has its own list of goods (products) that indicate which offers can be submitted to it. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#lista-dostepnych-kampanii-alleobnizka\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#list-of-available-allediscount-campaigns\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AlleDiscountApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AlleDiscountApi apiInstance = new AlleDiscountApi(defaultClient);
        String campaignId = "campaignId_example"; // String | Id of the searched campaign. If present, returns at most one entry.
        try {
            AlleDiscountListCampaignsResponse result = apiInstance.getAlleDiscountCampaigns(campaignId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AlleDiscountApi#getAlleDiscountCampaigns");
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
| **campaignId** | **String**| Id of the searched campaign. If present, returns at most one entry. | [optional] |

### Return type

[**AlleDiscountListCampaignsResponse**](AlleDiscountListCampaignsResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Lists current AlleDiscount campaigns. |  -  |
| **404** | Not Found. |  -  |
| **400** | Bad Request. |  -  |
| **401** | Unauthorized. |  -  |


## getOffersEligibleForAlleDiscount

> AlleDiscountListEligibleResponse getOffersEligibleForAlleDiscount(campaignId, limit, offset, meetsConditions, offerId)

List eligible offers

Endpoint returning info about offers that can be submitted to a given AlleDiscount campaign. Only offer linked to the product in published list of goods (products) can be submitted to a given AlleDiscount campaign. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#lista-ofert-kwalifikujacych-sie-do-kampanii\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#list-of-offers-eligible-for-the-selected-campaign\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AlleDiscountApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AlleDiscountApi apiInstance = new AlleDiscountApi(defaultClient);
        String campaignId = "campaignId_example"; // String | Campaign id to list offers from.
        Integer limit = 56; // Integer | Maximum number of offers returned in the eligibleOffers list; max value is 200.
        Integer offset = 56; // Integer | The number of offers to skip while listing the results.
        Boolean meetsConditions = true; // Boolean | If true, filters offers that only meet conditions of the campaign.
        String offerId = "offerId_example"; // String | ID of an offer; if the offer with the given ID exists, returns at most one element in the eligibleOffers list.
        try {
            AlleDiscountListEligibleResponse result = apiInstance.getOffersEligibleForAlleDiscount(campaignId, limit, offset, meetsConditions, offerId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AlleDiscountApi#getOffersEligibleForAlleDiscount");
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
| **campaignId** | **String**| Campaign id to list offers from. | |
| **limit** | **Integer**| Maximum number of offers returned in the eligibleOffers list; max value is 200. | [optional] |
| **offset** | **Integer**| The number of offers to skip while listing the results. | [optional] |
| **meetsConditions** | **Boolean**| If true, filters offers that only meet conditions of the campaign. | [optional] |
| **offerId** | **String**| ID of an offer; if the offer with the given ID exists, returns at most one element in the eligibleOffers list. | [optional] |

### Return type

[**AlleDiscountListEligibleResponse**](AlleDiscountListEligibleResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Lists offers eligible for submission. |  -  |
| **400** | Bad Request. Example error codes:   - OffsetNegative   - LimitBelowMin   - LimitAboveMax   - OfferIdInvalidFormat |  -  |
| **401** | Unauthorized. |  -  |
| **403** | Forbidden. Access to the AlleDiscount campaign may have been restricted, check user message. |  -  |
| **404** | Not Found. Check provided AlleDiscount campaign id. |  -  |


## getOffersSubmittedToAlleDiscount

> AlleDiscountListSubmittedResponse getOffersSubmittedToAlleDiscount(campaignId, limit, offset, offerId, participationId)

List offer participations

Endpoint returning info about offer participations for a given AlleDiscount campaign. With this endpoint you are able to validate if the offer participates in AlleDiscount and if it has lowered price on the platform. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#lista-ofert-zgloszonych-do-wybranej-kampanii\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#list-of-offers-submitted-for-the-selected-campaign\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AlleDiscountApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AlleDiscountApi apiInstance = new AlleDiscountApi(defaultClient);
        String campaignId = "campaignId_example"; // String | Campaign id to list offers from.
        Integer limit = 56; // Integer | Maximum number of offers returned in the eligibleOffers list; max value is 200.
        Integer offset = 56; // Integer | The number of offers to skip while listing the results.
        String offerId = "offerId_example"; // String | ID of an offer; if the offer with the given ID exists, returns at most one element in the submittedOffers list.
        String participationId = "participationId_example"; // String | Id of the participation, returns at most one element in the submittedOffers list.
        try {
            AlleDiscountListSubmittedResponse result = apiInstance.getOffersSubmittedToAlleDiscount(campaignId, limit, offset, offerId, participationId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AlleDiscountApi#getOffersSubmittedToAlleDiscount");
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
| **campaignId** | **String**| Campaign id to list offers from. | |
| **limit** | **Integer**| Maximum number of offers returned in the eligibleOffers list; max value is 200. | [optional] |
| **offset** | **Integer**| The number of offers to skip while listing the results. | [optional] |
| **offerId** | **String**| ID of an offer; if the offer with the given ID exists, returns at most one element in the submittedOffers list. | [optional] |
| **participationId** | **String**| Id of the participation, returns at most one element in the submittedOffers list. | [optional] |

### Return type

[**AlleDiscountListSubmittedResponse**](AlleDiscountListSubmittedResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Lists offer participations. |  -  |
| **400** | Bad Request. |  -  |
| **401** | Unauthorized. |  -  |
| **403** | Forbidden. Access to the AlleDiscount campaign may have been restricted, check user message. |  -  |
| **404** | Not Found. Check provided AlleDiscount campaign id. |  -  |


## getSubmitOfferToAlleDiscountCommandsStatus

> AlleDiscountGetSubmitCommandResponse getSubmitOfferToAlleDiscountCommandsStatus(commandId)

Get the offer submission command status

Use this resource to get information about the submit offer command execution status. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#jak-sprawdzic-status-zgloszenia-oferty-do-kampanii\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#how-to-check-the-status-of-an-offer-submission-to-a-campaign\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AlleDiscountApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AlleDiscountApi apiInstance = new AlleDiscountApi(defaultClient);
        String commandId = "commandId_example"; // String | Command id in UUID format, must be unique.
        try {
            AlleDiscountGetSubmitCommandResponse result = apiInstance.getSubmitOfferToAlleDiscountCommandsStatus(commandId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AlleDiscountApi#getSubmitOfferToAlleDiscountCommandsStatus");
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
| **commandId** | **String**| Command id in UUID format, must be unique. | |

### Return type

[**AlleDiscountGetSubmitCommandResponse**](AlleDiscountGetSubmitCommandResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Returns command output with status and possible errors. |  -  |
| **401** | Unauthorized. |  -  |
| **404** | Not Found. Check provided command id. |  -  |


## getWithdrawOfferFromAlleDiscountCommandsStatus

> AlleDiscountGetWithdrawCommandResponse getWithdrawOfferFromAlleDiscountCommandsStatus(commandId)

Get the offer withdrawal command status

Use this resource to get information about the withdrawal command execution status. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#jak-sprawdzic-status-wycofania-oferty-z-kampanii\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#how-to-check-the-withdrawal-status-of-an-offer-from-a-campaign\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AlleDiscountApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AlleDiscountApi apiInstance = new AlleDiscountApi(defaultClient);
        String commandId = "commandId_example"; // String | Command id in UUID format, must be unique.
        try {
            AlleDiscountGetWithdrawCommandResponse result = apiInstance.getWithdrawOfferFromAlleDiscountCommandsStatus(commandId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AlleDiscountApi#getWithdrawOfferFromAlleDiscountCommandsStatus");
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
| **commandId** | **String**| Command id in UUID format, must be unique. | |

### Return type

[**AlleDiscountGetWithdrawCommandResponse**](AlleDiscountGetWithdrawCommandResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Returns command output with status and possible errors. |  -  |
| **401** | Unauthorized. |  -  |
| **404** | Not Found. Check provided command id. |  -  |


## submitOfferToAlleDiscountCommands

> AlleDiscountSubmitCommandResponse submitOfferToAlleDiscountCommands(alleDiscountSubmitCommandRequest)

Create submit offer command

Use this resource to create a command for submitting an offer. Offer will be submitted to the AlleDiscount campaign only if command is processed successfully. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#jak-zglosic-oferte-do-kampanii\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#how-to-submit-an-offer-to-a-campaign\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AlleDiscountApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AlleDiscountApi apiInstance = new AlleDiscountApi(defaultClient);
        AlleDiscountSubmitCommandRequest alleDiscountSubmitCommandRequest = new AlleDiscountSubmitCommandRequest(); // AlleDiscountSubmitCommandRequest | 
        try {
            AlleDiscountSubmitCommandResponse result = apiInstance.submitOfferToAlleDiscountCommands(alleDiscountSubmitCommandRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AlleDiscountApi#submitOfferToAlleDiscountCommands");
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
| **alleDiscountSubmitCommandRequest** | [**AlleDiscountSubmitCommandRequest**](AlleDiscountSubmitCommandRequest.md)|  | |

### Return type

[**AlleDiscountSubmitCommandResponse**](AlleDiscountSubmitCommandResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Command has been created. |  * location - A location to created command (URI). <br>  |
| **400** | Bad request. Example error codes:   - CommandIdNotValidUuid   - ProposedPriceAmountInvalidNumberFormat   - ProposedPriceAmountNotPositive   - ProposedPriceAmountInvalidDecimalPlaces   - ProposedPriceAmountCannotBeNull |  -  |
| **401** | Unauthorized. |  -  |
| **409** | Provided UUID is already being used. |  -  |


## withdrawOfferFromAlleDiscountCommands

> AlleDiscountWithdrawCommandResponse withdrawOfferFromAlleDiscountCommands(alleDiscountWithdrawCommandRequest)

Create withdraw offer command

Use this resource to create a command for withdrawing an offer from specific campaign. Offer will be withdrawn from the AlleDiscount campaign only if command is processed successfully. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#jak-wycofac-oferte-z-kampanii\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#how-to-withdraw-an-offer-from-a-campaign\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AlleDiscountApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AlleDiscountApi apiInstance = new AlleDiscountApi(defaultClient);
        AlleDiscountWithdrawCommandRequest alleDiscountWithdrawCommandRequest = new AlleDiscountWithdrawCommandRequest(); // AlleDiscountWithdrawCommandRequest | 
        try {
            AlleDiscountWithdrawCommandResponse result = apiInstance.withdrawOfferFromAlleDiscountCommands(alleDiscountWithdrawCommandRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AlleDiscountApi#withdrawOfferFromAlleDiscountCommands");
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
| **alleDiscountWithdrawCommandRequest** | [**AlleDiscountWithdrawCommandRequest**](AlleDiscountWithdrawCommandRequest.md)|  | |

### Return type

[**AlleDiscountWithdrawCommandResponse**](AlleDiscountWithdrawCommandResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Command has been created. |  * location - A location to created command (URI). <br>  |
| **400** | Bad request. Example error codes:   - CommandIdNotValidUuid   - ParticipationIdMustBeUuid   - InputParticipationIdFieldMissing   - InputParticipationIdDoesNotExist |  -  |
| **401** | Unauthorized. |  -  |
| **409** | Provided UUID is already being used. |  -  |

