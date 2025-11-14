# PublicOfferInformationApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getListing**](PublicOfferInformationApi.md#getListing) | **GET** /offers/listing | Search offers |



## getListing

> ListingResponse getListing(categoryId, phrase, sellerId, sellerLogin, marketplaceId, shippingCountry, currency, acceptLanguage, searchMode, offset, limit, sort, include, fallback, dynamicFilters)

Search offers

&lt;a href&#x3D;\&quot;../../listing/\&quot; target&#x3D;\&quot;_blank\&quot;&gt;Access for verified applications only&lt;/a&gt;. Use this resource to get a list of offers based on the provided query parameters. At least one of: phrase, seller.id or category.id is required. Additional available parameters vary depending on category.id. The parameters are defined in the filters entity. Changing the marketplace, country of delivery, currency or language may impact the availability of offers and filters. Note that requests for closed offers may be limited. This resource is rate limited to 270 requests per second.  Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-wyszukiwac-przegladac-oferty-ZM9YAKAwgfk\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-search-and-browse-offers-XxWm2ykMYHl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.PublicOfferInformationApi;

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

        PublicOfferInformationApi apiInstance = new PublicOfferInformationApi(defaultClient);
        String categoryId = "categoryId_example"; // String | The identifier of the category, where you want to search for offers.
        String phrase = "phrase_example"; // String | The search phrase. The phrase is searched in different fields of the offers depending on the value of the `searchMode` parameter.
        String sellerId = "sellerId_example"; // String | The identifier of a seller, to limit the results to offers from this seller. May be provided more than once. Should not be provided when seller.login is given.
        String sellerLogin = "sellerLogin_example"; // String | The login of a seller, to limit the results to offers from this seller. May be provided more than once. Should not be provided when seller.id is given.
        String marketplaceId = "allegro-pl"; // String | Id of a marketplace where offers are visible. *Acceptable values* : `allegro-pl`, `allegro-cz`, `allegro-sk`, `allegro-hu`.
        String shippingCountry = "PL"; // String | Expected language of messages.
        String currency = "PLN"; // String | Currency of the offer prices. *Default value* : depends on marketplace, for allegro-pl: `PLN`, for allegro-cz: `CZK`, for allegro-sk: `EUR`. Check endpoint GET /marketplaces for acceptable currency values.
        String acceptLanguage = "pl-PL"; // String | Limits offers to the only translated to specified language. Also expected language of messages. *Default value* : depends on marketplace, for allegro-pl: `pl-PL`, for allegro-cz: `cs-CZ`, for allegro-sk: `sk-SK`. Check endpoint GET /marketplaces for acceptable language values.
        String searchMode = "REGULAR"; // String | Defines where the given phrase should be searched in. Allowed values:    - *REGULAR* - searching for a phrase in the title,   - *CLOSED* - searching for a phrase in the title of closed offers. Available only for `allegro-pl` marketplace.
        Integer offset = 0; // Integer | Index of the first returned offer from all search results. Max offset is `600 - <limit>`.
        Integer limit = 60; // Integer | The maximum number of offers in a response.
        String sort = "relevance"; // String | Search results sorting order. `+` or no prefix in the value means ascending order. `-` prefix means descending order.
        String include = "include_example"; // String | Specify parts of the response that should be included in the output. Allowed values are the names of top level entities and *all* as an alias to all entities. By default, all top level entities are included. Use `-` prefix to exclude an entity. Example: `include=-all&include=filters&include=sort` - returns only filters and sort entities.
        Boolean fallback = true; // Boolean | Defines the behaviour of the search engine when no results with exact phrase match are found:    - *true* - related (not exact) results are returned,   - *false* - empty results are returned.
        Map<String, String> dynamicFilters = new HashMap(); // Map<String, String> | You can filter and customize your search results to find exactly what you need by applying filters ids and their dictionary values to query according to the flowing pattern: id=value. When the filter definition looks like:   ````     {       \"id\": \"parameter.11323\",       \"type\": \"MULTI\",       \"name\": \"Stan\",       \"values\": [{           \"value\": \"11323_1\",           \"name\": \"nowe\",           \"count\": 21,           \"selected\": false         },         {           \"value\": \"11323_2\",           \"name\": \"używane\",           \"count\": 157,           \"selected\": false         },         {           \"value\": \"11323_238066\",           \"name\": \"po zwrocie\",           \"count\": 1,           \"selected\": false         }       ]     }   ```` You can use 'Stan' filter to query results, i.e.:   * `parameter.11323=11323_1` for \"nowe\"   * `parameter.11323=11323_2` for \"używane\"   * `parameter.11323=11323_238066` for \"po zwrocie\".
        try {
            ListingResponse result = apiInstance.getListing(categoryId, phrase, sellerId, sellerLogin, marketplaceId, shippingCountry, currency, acceptLanguage, searchMode, offset, limit, sort, include, fallback, dynamicFilters);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PublicOfferInformationApi#getListing");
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
| **categoryId** | **String**| The identifier of the category, where you want to search for offers. | [optional] |
| **phrase** | **String**| The search phrase. The phrase is searched in different fields of the offers depending on the value of the &#x60;searchMode&#x60; parameter. | [optional] |
| **sellerId** | **String**| The identifier of a seller, to limit the results to offers from this seller. May be provided more than once. Should not be provided when seller.login is given. | [optional] |
| **sellerLogin** | **String**| The login of a seller, to limit the results to offers from this seller. May be provided more than once. Should not be provided when seller.id is given. | [optional] |
| **marketplaceId** | **String**| Id of a marketplace where offers are visible. *Acceptable values* : &#x60;allegro-pl&#x60;, &#x60;allegro-cz&#x60;, &#x60;allegro-sk&#x60;, &#x60;allegro-hu&#x60;. | [optional] [default to allegro-pl] |
| **shippingCountry** | **String**| Expected language of messages. | [optional] |
| **currency** | **String**| Currency of the offer prices. *Default value* : depends on marketplace, for allegro-pl: &#x60;PLN&#x60;, for allegro-cz: &#x60;CZK&#x60;, for allegro-sk: &#x60;EUR&#x60;. Check endpoint GET /marketplaces for acceptable currency values. | [optional] |
| **acceptLanguage** | **String**| Limits offers to the only translated to specified language. Also expected language of messages. *Default value* : depends on marketplace, for allegro-pl: &#x60;pl-PL&#x60;, for allegro-cz: &#x60;cs-CZ&#x60;, for allegro-sk: &#x60;sk-SK&#x60;. Check endpoint GET /marketplaces for acceptable language values. | [optional] |
| **searchMode** | **String**| Defines where the given phrase should be searched in. Allowed values:    - *REGULAR* - searching for a phrase in the title,   - *CLOSED* - searching for a phrase in the title of closed offers. Available only for &#x60;allegro-pl&#x60; marketplace. | [optional] [default to REGULAR] [enum: REGULAR, CLOSED] |
| **offset** | **Integer**| Index of the first returned offer from all search results. Max offset is &#x60;600 - &lt;limit&gt;&#x60;. | [optional] [default to 0] |
| **limit** | **Integer**| The maximum number of offers in a response. | [optional] [default to 60] |
| **sort** | **String**| Search results sorting order. &#x60;+&#x60; or no prefix in the value means ascending order. &#x60;-&#x60; prefix means descending order. | [optional] [default to relevance] [enum: relevance, +price, -price, +withDeliveryPrice, -withDeliveryPrice, +endTime, -startTime] |
| **include** | **String**| Specify parts of the response that should be included in the output. Allowed values are the names of top level entities and *all* as an alias to all entities. By default, all top level entities are included. Use &#x60;-&#x60; prefix to exclude an entity. Example: &#x60;include&#x3D;-all&amp;include&#x3D;filters&amp;include&#x3D;sort&#x60; - returns only filters and sort entities. | [optional] |
| **fallback** | **Boolean**| Defines the behaviour of the search engine when no results with exact phrase match are found:    - *true* - related (not exact) results are returned,   - *false* - empty results are returned. | [optional] [default to true] |
| **dynamicFilters** | [**Map&lt;String, String&gt;**](String.md)| You can filter and customize your search results to find exactly what you need by applying filters ids and their dictionary values to query according to the flowing pattern: id&#x3D;value. When the filter definition looks like:   &#x60;&#x60;&#x60;&#x60;     {       \&quot;id\&quot;: \&quot;parameter.11323\&quot;,       \&quot;type\&quot;: \&quot;MULTI\&quot;,       \&quot;name\&quot;: \&quot;Stan\&quot;,       \&quot;values\&quot;: [{           \&quot;value\&quot;: \&quot;11323_1\&quot;,           \&quot;name\&quot;: \&quot;nowe\&quot;,           \&quot;count\&quot;: 21,           \&quot;selected\&quot;: false         },         {           \&quot;value\&quot;: \&quot;11323_2\&quot;,           \&quot;name\&quot;: \&quot;używane\&quot;,           \&quot;count\&quot;: 157,           \&quot;selected\&quot;: false         },         {           \&quot;value\&quot;: \&quot;11323_238066\&quot;,           \&quot;name\&quot;: \&quot;po zwrocie\&quot;,           \&quot;count\&quot;: 1,           \&quot;selected\&quot;: false         }       ]     }   &#x60;&#x60;&#x60;&#x60; You can use &#39;Stan&#39; filter to query results, i.e.:   * &#x60;parameter.11323&#x3D;11323_1&#x60; for \&quot;nowe\&quot;   * &#x60;parameter.11323&#x3D;11323_2&#x60; for \&quot;używane\&quot;   * &#x60;parameter.11323&#x3D;11323_238066&#x60; for \&quot;po zwrocie\&quot;. | [optional] |

### Return type

[**ListingResponse**](ListingResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user), [bearer-token-for-application](../README.md#bearer-token-for-application)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The request successfully returns the search result. |  -  |
| **400** | Bad request. Check if all necessary parameters are provided. |  -  |
| **403** | Access is denied. Application verification required. Read more: &lt;a href&#x3D;\&quot;../../listing/\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../en/listing/\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt; |  -  |
| **404** | Given category was not found. Check category.id parameter. |  -  |
| **406** | Value of one of Accept headers is invalid. |  -  |
| **422** | One of parameters have invalid value or given parameters combination is forbidden. |  -  |
| **429** | Request was rejected because the limit was exceeded. |  -  |
| **500** | Internal service error. |  -  |
| **502** | Error caused by upstream service failure. |  -  |

