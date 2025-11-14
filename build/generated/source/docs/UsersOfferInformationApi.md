# UsersOfferInformationApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getOfferEvents**](UsersOfferInformationApi.md#getOfferEvents) | **GET** /sale/offer-events | Get events about the seller&#39;s offers |
| [**getOfferSmartClassificationGET**](UsersOfferInformationApi.md#getOfferSmartClassificationGET) | **GET** /sale/offers/{offerId}/smart | Get Smart! classification report of the particular offer |
| [**getPartialProductOffer**](UsersOfferInformationApi.md#getPartialProductOffer) | **GET** /sale/product-offers/{offerId}/parts | Get selected data of the particular product-offer |
| [**getProductOffer**](UsersOfferInformationApi.md#getProductOffer) | **GET** /sale/product-offers/{offerId} | Get all data of the particular product-offer |
| [**searchOffersUsingGET**](UsersOfferInformationApi.md#searchOffersUsingGET) | **GET** /sale/offers | Get seller&#39;s offers |



## getOfferEvents

> SellerOfferEventsResponse getOfferEvents(from, limit, type)

Get events about the seller&#39;s offers

Use this endpoint to get events from the last 24 hours concerning changes in the authorized seller&#39;s offers. At present we support the following events:   - OFFER_ACTIVATED - offer is visible on site and available for purchase, occurs when offer status changes from ACTIVATING to ACTIVE.   - OFFER_CHANGED - occurs when offer&#39;s fields has been changed e.g. description or photos.   - OFFER_ENDED - offer is no longer available for purchase, occurs when offer status changes from ACTIVE to ENDED.   - OFFER_STOCK_CHANGED - stock in an offer was changed either via purchase or by seller.   - OFFER_PRICE_CHANGED - occurs when price in an offer was changed.   - OFFER_ARCHIVED - offer is no longer available on listing and has been archived.   - OFFER_BID_PLACED - bid was placed on the offer.   - OFFER_BID_CANCELED - bid for offer was canceled.   - OFFER_TRANSLATION_UPDATED - translation of offer was updated.   - OFFER_VISIBILITY_CHANGED - visibility of offer was changed on marketplaces.  Returned events may occur by actions made via browser or API. The resource allows you to get events concerning active offers and offers scheduled for activation (status ACTIVE and ACTIVATING). Returned events do not concern offers in INACTIVE and ENDED status (the exception is OFFER_ARCHIVED event). External id is returned for all event types except OFFER_BID_PLACED and OFFER_BID_CANCELED. Please note that one change may result in more than one event. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#dziennik-zdarzen-w-ofertach-sprzedawcy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#event-journal-concerning-changes-in-seller-s-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.UsersOfferInformationApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        UsersOfferInformationApi apiInstance = new UsersOfferInformationApi(defaultClient);
        String from = "MTEzMjQzODU3NA"; // String | The ID of the last seen event. Events that occured after the given event will be returned.
        Integer limit = 100; // Integer | The number of events that will be returned in the response.
        List<String> type = Arrays.asList(); // List<String> | The types of events that will be returned in the response. All types of events are returned by default.
        try {
            SellerOfferEventsResponse result = apiInstance.getOfferEvents(from, limit, type);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling UsersOfferInformationApi#getOfferEvents");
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
| **from** | **String**| The ID of the last seen event. Events that occured after the given event will be returned. | [optional] |
| **limit** | **Integer**| The number of events that will be returned in the response. | [optional] [default to 100] |
| **type** | [**List&lt;String&gt;**](String.md)| The types of events that will be returned in the response. All types of events are returned by default. | [optional] [enum: OFFER_ACTIVATED, OFFER_CHANGED, OFFER_ENDED, OFFER_STOCK_CHANGED, OFFER_PRICE_CHANGED, OFFER_ARCHIVED, OFFER_BID_PLACED, OFFER_BID_CANCELED, OFFER_TRANSLATION_UPDATED, OFFER_VISIBILITY_CHANGED] |

### Return type

[**SellerOfferEventsResponse**](SellerOfferEventsResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json, application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The list of offer events returned successfully. |  -  |
| **400** | Invalid parameters supplied in the request. |  -  |
| **401** | Unauthorized |  -  |


## getOfferSmartClassificationGET

> SmartOfferClassificationReport getOfferSmartClassificationGET(offerId, marketplaceId)

Get Smart! classification report of the particular offer

Use this resource to get a full Smart! offer classification report of one of your offers. Please keep in mind you have to meet Smart! seller conditions first - for more details, use *GET /sale/smart*. To learn more about Smart! offer requirements, see our knowledge base article: [PL](https://allegro.pl/pomoc/dla-sprzedajacych/informacje-dla-sprzedajacych/co-zrobic-aby-moje-oferty-byly-oznaczone-ikona-allegro-smart-lDkP8VbKncV) / [EN](https://allegro.pl/help/for-sellers/allegro-smart-for-sellers/how-can-i-make-my-offers-be-marked-with-the-allegro-smart-badge-rKD1RV30jFM). Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#kwalifikacja-oferty\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#offer-qualification\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.UsersOfferInformationApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        UsersOfferInformationApi apiInstance = new UsersOfferInformationApi(defaultClient);
        String offerId = "offerId_example"; // String | Offer identifier.
        String marketplaceId = "allegro-pl"; // String | Marketplace for which offer classification report will be returned. If not specified, the result of the offer's base marketplace will be returned.
        try {
            SmartOfferClassificationReport result = apiInstance.getOfferSmartClassificationGET(offerId, marketplaceId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling UsersOfferInformationApi#getOfferSmartClassificationGET");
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
| **offerId** | **String**| Offer identifier. | |
| **marketplaceId** | **String**| Marketplace for which offer classification report will be returned. If not specified, the result of the offer&#39;s base marketplace will be returned. | [optional] |

### Return type

[**SmartOfferClassificationReport**](SmartOfferClassificationReport.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully returned offer Smart! classification report |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized action |  -  |
| **403** | Offer does not belong to seller |  -  |
| **404** | Not Found |  -  |
| **422** | Unprocessable entity - The offer is being created in our system and we are not able to process it yet. Try again later. - Provided marketplaceId is not supported.  |  -  |


## getPartialProductOffer

> SalePartialProductOfferResponse getPartialProductOffer(offerId, include, acceptLanguage)

Get selected data of the particular product-offer

Use this resource to retrieve selected data of the particular product-offer. The model and functionality is a subset of the full product offer get endpoint (&#x60;GET /sale/product-offers/{offerId}&#x60;), but it is faster and more reliable.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.UsersOfferInformationApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        UsersOfferInformationApi apiInstance = new UsersOfferInformationApi(defaultClient);
        String offerId = "offerId_example"; // String | Offer identifier.
        List<String> include = Arrays.asList(); // List<String> | Selection of parts intended to retrieve. Multiple parts can be specified at the same time.
        String acceptLanguage = "en-US"; // String | Expected language of messages.
        try {
            SalePartialProductOfferResponse result = apiInstance.getPartialProductOffer(offerId, include, acceptLanguage);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling UsersOfferInformationApi#getPartialProductOffer");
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
| **offerId** | **String**| Offer identifier. | |
| **include** | [**List&lt;String&gt;**](String.md)| Selection of parts intended to retrieve. Multiple parts can be specified at the same time. | [enum: stock, price] |
| **acceptLanguage** | **String**| Expected language of messages. | [optional] [enum: en-US, pl-PL, uk-UA, sk-SK, cs-CZ, hu-HU] |

### Return type

[**SalePartialProductOfferResponse**](SalePartialProductOfferResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Offer returned successfully |  -  |
| **400** | Invalid offer ID format or unsupported part name |  -  |
| **401** | Unauthorized - access to this resource requires authorization |  -  |
| **403** | Access to offer is forbidden for this account |  -  |
| **404** | Offer not found |  -  |


## getProductOffer

> SaleProductOfferResponseV1 getProductOffer(offerId)

Get all data of the particular product-offer

Use this resource to retrieve all data of the particular product-offer. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#publikacja-oferty-w-asynchronicznym-api\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#offer-publication-in-asynchronous-api\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.UsersOfferInformationApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        UsersOfferInformationApi apiInstance = new UsersOfferInformationApi(defaultClient);
        String offerId = "offerId_example"; // String | Offer identifier.
        try {
            SaleProductOfferResponseV1 result = apiInstance.getProductOffer(offerId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling UsersOfferInformationApi#getProductOffer");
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
| **offerId** | **String**| Offer identifier. | |

### Return type

[**SaleProductOfferResponseV1**](SaleProductOfferResponseV1.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Offer returned successfully |  -  |
| **400** | Invalid offer ID format |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |


## searchOffersUsingGET

> OffersSearchResultDto searchOffersUsingGET(offerId, name, sellingModePriceAmountGte, sellingModePriceAmountLte, sellingModePriceAutomationRuleId, sellingModePriceAutomationRuleIdEmpty, publicationStatus, publicationMarketplace, sellingModeFormat, externalId, deliveryShippingRatesId, deliveryShippingRatesIdEmpty, sort, limit, offset, categoryId, productIdEmpty, productizationRequired, b2bBuyableOnlyByBusiness, fundraisingCampaignId, fundraisingCampaignIdEmpty, afterSalesServicesReturnPolicyId)

Get seller&#39;s offers

Use this resource to get the list of the seller&#39;s offers. You can use different query parameters to filter the list. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-moje-oferty-w-rest-api\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#list-of-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.UsersOfferInformationApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        UsersOfferInformationApi apiInstance = new UsersOfferInformationApi(defaultClient);
        List<String> offerId = Arrays.asList(); // List<String> | Offer ID.
        String name = "iPhone 15"; // String | The text to search in the offer title.
        BigDecimal sellingModePriceAmountGte = new BigDecimal("9.99"); // BigDecimal | The lower threshold of price.  If additionally a `publication.marketplace` is provided, searches using the price on the given marketplace.
        BigDecimal sellingModePriceAmountLte = new BigDecimal("125.99"); // BigDecimal | The upper threshold of price.  If additionally a `publication.marketplace` is provided, searches using the price on the given marketplace.
        String sellingModePriceAutomationRuleId = "66950bc04a57a95dfad0891d"; // String | The ID of price automation rule. Returns offers with given price automation rule ID.  If additionally a `publication.marketplace` is provided, searches using the price automation rule on the given marketplace.
        Boolean sellingModePriceAutomationRuleIdEmpty = false; // Boolean | Allows to filter offers by existence of price automation rule ID. Passing 'false' will return offers with any price automation rule, passing 'true' will return offers without any price automation rules.  If additionally a `publication.marketplace` is provided, searches using the price automation rule on the given marketplace.
        List<String> publicationStatus = Arrays.asList(); // List<String> | The publication status of the offer. Passing more than one value will search for offers with any of the given statuses. By default all statuses are included. Example: `publication.status=INACTIVE&publication.status=ACTIVE` - returns offers with status `INACTIVE` or `ACTIVE`.
        String publicationMarketplace = "publicationMarketplace_example"; // String | Either the base marketplace or an additional marketplace of the offer.  When passing the parameter `publication.marketplace`, searches for offers with the given marketplace as either its base marketplace or one of its additional marketplaces. When the parameter is omitted, searches for offers with all marketplaces.  In addition to searching, passing the parameter also influences the functionality of other query parameter by searching and sorting by data (e.g. price) on the given marketplace.
        List<String> sellingModeFormat = Arrays.asList(); // List<String> | The offer's selling format. Passing more than one value will search for offers with any of the given formats. By default all formats are included. Example: `sellingMode.format=BUY_NOW&sellingMode.format=ADVERTISEMENT` - returns offers with with format `BUY_NOW` or `ADVERTISEMENT`.
        List<String> externalId = Arrays.asList(); // List<String> | The ID from the client's external system. Passing more than one value will search for offers with any of the given IDs. By default no ID is included. Example: `external.id=1233&external.id=1234` - returns offers with ID `1233` or `1234`. Single ID length shouldn't exceed 100 characters.
        UUID deliveryShippingRatesId = UUID.fromString("2991e29e-5fbc-46f5-963a-65c326ba65c2"); // UUID | The ID of shipping rates. Returns offers with given shipping rates ID.
        Boolean deliveryShippingRatesIdEmpty = false; // Boolean | Allows to filter offers by existence of shipping rates ID.
        String sort = "sellingMode.price.amount"; // String | The results' sorting order. No prefix in the value means ascending order. `-` prefix means descending order. If you don't provide the sort parameter, the list is sorted by offer creation time, descending.  If additionally a `publication.marketplace` is provided, sorts by price and `stock.sold` using the data on the given marketplace.
        Integer limit = 20; // Integer | The maximum number of offers returned in the response.
        Integer offset = 101; // Integer | Index of the first returned offer from all search results. Maximum sum of offset and limit is 10 000 000.
        String categoryId = "20285"; // String | The identifier of the category, where you want to search for offers.
        Boolean productIdEmpty = true; // Boolean | Allows to filter offers by existence of product ID.
        Boolean productizationRequired = true; // Boolean | Allows to search for offers from categories where productization is required.
        Boolean b2bBuyableOnlyByBusiness = false; // Boolean | Allows to search for offers buyable only by businesses.
        UUID fundraisingCampaignId = UUID.fromString("e2307b4f-6903-4be6-85e6-19e8ea303760"); // UUID | ID of the charity fundraising campaign that benefits from this offer.
        Boolean fundraisingCampaignIdEmpty = false; // Boolean | Allows to search for charity or commercial offers.
        UUID afterSalesServicesReturnPolicyId = UUID.randomUUID(); // UUID | The ID of return policy. Returns offers with given return policy ID.
        try {
            OffersSearchResultDto result = apiInstance.searchOffersUsingGET(offerId, name, sellingModePriceAmountGte, sellingModePriceAmountLte, sellingModePriceAutomationRuleId, sellingModePriceAutomationRuleIdEmpty, publicationStatus, publicationMarketplace, sellingModeFormat, externalId, deliveryShippingRatesId, deliveryShippingRatesIdEmpty, sort, limit, offset, categoryId, productIdEmpty, productizationRequired, b2bBuyableOnlyByBusiness, fundraisingCampaignId, fundraisingCampaignIdEmpty, afterSalesServicesReturnPolicyId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling UsersOfferInformationApi#searchOffersUsingGET");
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
| **offerId** | [**List&lt;String&gt;**](String.md)| Offer ID. | [optional] |
| **name** | **String**| The text to search in the offer title. | [optional] |
| **sellingModePriceAmountGte** | **BigDecimal**| The lower threshold of price.  If additionally a &#x60;publication.marketplace&#x60; is provided, searches using the price on the given marketplace. | [optional] |
| **sellingModePriceAmountLte** | **BigDecimal**| The upper threshold of price.  If additionally a &#x60;publication.marketplace&#x60; is provided, searches using the price on the given marketplace. | [optional] |
| **sellingModePriceAutomationRuleId** | **String**| The ID of price automation rule. Returns offers with given price automation rule ID.  If additionally a &#x60;publication.marketplace&#x60; is provided, searches using the price automation rule on the given marketplace. | [optional] |
| **sellingModePriceAutomationRuleIdEmpty** | **Boolean**| Allows to filter offers by existence of price automation rule ID. Passing &#39;false&#39; will return offers with any price automation rule, passing &#39;true&#39; will return offers without any price automation rules.  If additionally a &#x60;publication.marketplace&#x60; is provided, searches using the price automation rule on the given marketplace. | [optional] |
| **publicationStatus** | [**List&lt;String&gt;**](String.md)| The publication status of the offer. Passing more than one value will search for offers with any of the given statuses. By default all statuses are included. Example: &#x60;publication.status&#x3D;INACTIVE&amp;publication.status&#x3D;ACTIVE&#x60; - returns offers with status &#x60;INACTIVE&#x60; or &#x60;ACTIVE&#x60;. | [optional] [enum: INACTIVE, ACTIVE, ACTIVATING, ENDED] |
| **publicationMarketplace** | **String**| Either the base marketplace or an additional marketplace of the offer.  When passing the parameter &#x60;publication.marketplace&#x60;, searches for offers with the given marketplace as either its base marketplace or one of its additional marketplaces. When the parameter is omitted, searches for offers with all marketplaces.  In addition to searching, passing the parameter also influences the functionality of other query parameter by searching and sorting by data (e.g. price) on the given marketplace. | [optional] |
| **sellingModeFormat** | [**List&lt;String&gt;**](String.md)| The offer&#39;s selling format. Passing more than one value will search for offers with any of the given formats. By default all formats are included. Example: &#x60;sellingMode.format&#x3D;BUY_NOW&amp;sellingMode.format&#x3D;ADVERTISEMENT&#x60; - returns offers with with format &#x60;BUY_NOW&#x60; or &#x60;ADVERTISEMENT&#x60;. | [optional] [enum: BUY_NOW, ADVERTISEMENT, AUCTION] |
| **externalId** | [**List&lt;String&gt;**](String.md)| The ID from the client&#39;s external system. Passing more than one value will search for offers with any of the given IDs. By default no ID is included. Example: &#x60;external.id&#x3D;1233&amp;external.id&#x3D;1234&#x60; - returns offers with ID &#x60;1233&#x60; or &#x60;1234&#x60;. Single ID length shouldn&#39;t exceed 100 characters. | [optional] |
| **deliveryShippingRatesId** | **UUID**| The ID of shipping rates. Returns offers with given shipping rates ID. | [optional] |
| **deliveryShippingRatesIdEmpty** | **Boolean**| Allows to filter offers by existence of shipping rates ID. | [optional] |
| **sort** | **String**| The results&#39; sorting order. No prefix in the value means ascending order. &#x60;-&#x60; prefix means descending order. If you don&#39;t provide the sort parameter, the list is sorted by offer creation time, descending.  If additionally a &#x60;publication.marketplace&#x60; is provided, sorts by price and &#x60;stock.sold&#x60; using the data on the given marketplace. | [optional] [enum: sellingMode.price.amount, -sellingMode.price.amount, stock.sold, -stock.sold, stock.available, -stock.available] |
| **limit** | **Integer**| The maximum number of offers returned in the response. | [optional] [default to 20] |
| **offset** | **Integer**| Index of the first returned offer from all search results. Maximum sum of offset and limit is 10 000 000. | [optional] |
| **categoryId** | **String**| The identifier of the category, where you want to search for offers. | [optional] |
| **productIdEmpty** | **Boolean**| Allows to filter offers by existence of product ID. | [optional] |
| **productizationRequired** | **Boolean**| Allows to search for offers from categories where productization is required. | [optional] |
| **b2bBuyableOnlyByBusiness** | **Boolean**| Allows to search for offers buyable only by businesses. | [optional] |
| **fundraisingCampaignId** | **UUID**| ID of the charity fundraising campaign that benefits from this offer. | [optional] |
| **fundraisingCampaignIdEmpty** | **Boolean**| Allows to search for charity or commercial offers. | [optional] |
| **afterSalesServicesReturnPolicyId** | **UUID**| The ID of return policy. Returns offers with given return policy ID. | [optional] |

### Return type

[**OffersSearchResultDto**](OffersSearchResultDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The list of offers returned successfully. |  -  |
| **400** | The request query parameters are invalid. |  -  |
| **403** | The user has no rights to query offers or provided token is invalid. |  -  |

