package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.ErrorsHolder;
import com.hummerce.modules.allegroApi.model.ListingResponse;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-09-17T13:55:26.217892+02:00[Europe/Warsaw]")
public class PublicOfferInformationApi {
    private ApiClient apiClient;

    public PublicOfferInformationApi() {
        this(new ApiClient());
    }

    public PublicOfferInformationApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Search offers
     * &lt;a href&#x3D;\&quot;../../listing/\&quot; target&#x3D;\&quot;_blank\&quot;&gt;Access for verified applications only&lt;/a&gt;. Use this resource to get a list of offers based on the provided query parameters. At least one of: phrase, seller.id or category.id is required. Additional available parameters vary depending on category.id. The parameters are defined in the filters entity. Changing the marketplace, country of delivery, currency or language may impact the availability of offers and filters. Note that requests for closed offers may be limited. This resource is rate limited to 270 requests per second.  Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-wyszukiwac-przegladac-oferty-ZM9YAKAwgfk\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-search-and-browse-offers-XxWm2ykMYHl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - The request successfully returns the search result.
     * <p><b>400</b> - Bad request. Check if all necessary parameters are provided.
     * <p><b>403</b> - Access is denied. Application verification required. Read more: &lt;a href&#x3D;\&quot;../../listing/\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../en/listing/\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;
     * <p><b>404</b> - Given category was not found. Check category.id parameter.
     * <p><b>406</b> - Value of one of Accept headers is invalid.
     * <p><b>422</b> - One of parameters have invalid value or given parameters combination is forbidden.
     * <p><b>429</b> - Request was rejected because the limit was exceeded.
     * <p><b>500</b> - Internal service error.
     * <p><b>502</b> - Error caused by upstream service failure.
     * @param categoryId The identifier of the category, where you want to search for offers. (optional)
     * @param phrase The search phrase. The phrase is searched in different fields of the offers depending on the value of the &#x60;searchMode&#x60; parameter. (optional)
     * @param sellerId The identifier of a seller, to limit the results to offers from this seller. May be provided more than once. Should not be provided when seller.login is given. (optional)
     * @param sellerLogin The login of a seller, to limit the results to offers from this seller. May be provided more than once. Should not be provided when seller.id is given. (optional)
     * @param marketplaceId Id of a marketplace where offers are visible. *Acceptable values* : &#x60;allegro-pl&#x60;, &#x60;allegro-cz&#x60;, &#x60;allegro-sk&#x60;, &#x60;allegro-hu&#x60;. (optional, default to allegro-pl)
     * @param shippingCountry Expected language of messages. (optional)
     * @param currency Currency of the offer prices. *Default value* : depends on marketplace, for allegro-pl: &#x60;PLN&#x60;, for allegro-cz: &#x60;CZK&#x60;, for allegro-sk: &#x60;EUR&#x60;. Check endpoint GET /marketplaces for acceptable currency values. (optional)
     * @param acceptLanguage Limits offers to the only translated to specified language. Also expected language of messages. *Default value* : depends on marketplace, for allegro-pl: &#x60;pl-PL&#x60;, for allegro-cz: &#x60;cs-CZ&#x60;, for allegro-sk: &#x60;sk-SK&#x60;. Check endpoint GET /marketplaces for acceptable language values. (optional)
     * @param searchMode Defines where the given phrase should be searched in. Allowed values:    - *REGULAR* - searching for a phrase in the title,   - *CLOSED* - searching for a phrase in the title of closed offers. Available only for &#x60;allegro-pl&#x60; marketplace. (optional, default to REGULAR)
     * @param offset Index of the first returned offer from all search results. Max offset is &#x60;600 - &lt;limit&gt;&#x60;. (optional, default to 0)
     * @param limit The maximum number of offers in a response. (optional, default to 60)
     * @param sort Search results sorting order. &#x60;+&#x60; or no prefix in the value means ascending order. &#x60;-&#x60; prefix means descending order. (optional, default to relevance)
     * @param include Specify parts of the response that should be included in the output. Allowed values are the names of top level entities and *all* as an alias to all entities. By default, all top level entities are included. Use &#x60;-&#x60; prefix to exclude an entity. Example: &#x60;include&#x3D;-all&amp;include&#x3D;filters&amp;include&#x3D;sort&#x60; - returns only filters and sort entities. (optional)
     * @param fallback Defines the behaviour of the search engine when no results with exact phrase match are found:    - *true* - related (not exact) results are returned,   - *false* - empty results are returned. (optional, default to true)
     * @param dynamicFilters You can filter and customize your search results to find exactly what you need by applying filters ids and their dictionary values to query according to the flowing pattern: id&#x3D;value. When the filter definition looks like:   &#x60;&#x60;&#x60;&#x60;     {       \&quot;id\&quot;: \&quot;parameter.11323\&quot;,       \&quot;type\&quot;: \&quot;MULTI\&quot;,       \&quot;name\&quot;: \&quot;Stan\&quot;,       \&quot;values\&quot;: [{           \&quot;value\&quot;: \&quot;11323_1\&quot;,           \&quot;name\&quot;: \&quot;nowe\&quot;,           \&quot;count\&quot;: 21,           \&quot;selected\&quot;: false         },         {           \&quot;value\&quot;: \&quot;11323_2\&quot;,           \&quot;name\&quot;: \&quot;używane\&quot;,           \&quot;count\&quot;: 157,           \&quot;selected\&quot;: false         },         {           \&quot;value\&quot;: \&quot;11323_238066\&quot;,           \&quot;name\&quot;: \&quot;po zwrocie\&quot;,           \&quot;count\&quot;: 1,           \&quot;selected\&quot;: false         }       ]     }   &#x60;&#x60;&#x60;&#x60; You can use &#39;Stan&#39; filter to query results, i.e.:   * &#x60;parameter.11323&#x3D;11323_1&#x60; for \&quot;nowe\&quot;   * &#x60;parameter.11323&#x3D;11323_2&#x60; for \&quot;używane\&quot;   * &#x60;parameter.11323&#x3D;11323_238066&#x60; for \&quot;po zwrocie\&quot;. (optional)
     * @return ListingResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ListingResponse getListing(String categoryId, String phrase, String sellerId, String sellerLogin, String marketplaceId, String shippingCountry, String currency, String acceptLanguage, String searchMode, Integer offset, Integer limit, String sort, String include, Boolean fallback, Map<String, String> dynamicFilters) throws RestClientException {
        return getListingWithHttpInfo(categoryId, phrase, sellerId, sellerLogin, marketplaceId, shippingCountry, currency, acceptLanguage, searchMode, offset, limit, sort, include, fallback, dynamicFilters).getBody();
    }

    /**
     * Search offers
     * &lt;a href&#x3D;\&quot;../../listing/\&quot; target&#x3D;\&quot;_blank\&quot;&gt;Access for verified applications only&lt;/a&gt;. Use this resource to get a list of offers based on the provided query parameters. At least one of: phrase, seller.id or category.id is required. Additional available parameters vary depending on category.id. The parameters are defined in the filters entity. Changing the marketplace, country of delivery, currency or language may impact the availability of offers and filters. Note that requests for closed offers may be limited. This resource is rate limited to 270 requests per second.  Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-wyszukiwac-przegladac-oferty-ZM9YAKAwgfk\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-search-and-browse-offers-XxWm2ykMYHl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - The request successfully returns the search result.
     * <p><b>400</b> - Bad request. Check if all necessary parameters are provided.
     * <p><b>403</b> - Access is denied. Application verification required. Read more: &lt;a href&#x3D;\&quot;../../listing/\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../en/listing/\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;
     * <p><b>404</b> - Given category was not found. Check category.id parameter.
     * <p><b>406</b> - Value of one of Accept headers is invalid.
     * <p><b>422</b> - One of parameters have invalid value or given parameters combination is forbidden.
     * <p><b>429</b> - Request was rejected because the limit was exceeded.
     * <p><b>500</b> - Internal service error.
     * <p><b>502</b> - Error caused by upstream service failure.
     * @param categoryId The identifier of the category, where you want to search for offers. (optional)
     * @param phrase The search phrase. The phrase is searched in different fields of the offers depending on the value of the &#x60;searchMode&#x60; parameter. (optional)
     * @param sellerId The identifier of a seller, to limit the results to offers from this seller. May be provided more than once. Should not be provided when seller.login is given. (optional)
     * @param sellerLogin The login of a seller, to limit the results to offers from this seller. May be provided more than once. Should not be provided when seller.id is given. (optional)
     * @param marketplaceId Id of a marketplace where offers are visible. *Acceptable values* : &#x60;allegro-pl&#x60;, &#x60;allegro-cz&#x60;, &#x60;allegro-sk&#x60;, &#x60;allegro-hu&#x60;. (optional, default to allegro-pl)
     * @param shippingCountry Expected language of messages. (optional)
     * @param currency Currency of the offer prices. *Default value* : depends on marketplace, for allegro-pl: &#x60;PLN&#x60;, for allegro-cz: &#x60;CZK&#x60;, for allegro-sk: &#x60;EUR&#x60;. Check endpoint GET /marketplaces for acceptable currency values. (optional)
     * @param acceptLanguage Limits offers to the only translated to specified language. Also expected language of messages. *Default value* : depends on marketplace, for allegro-pl: &#x60;pl-PL&#x60;, for allegro-cz: &#x60;cs-CZ&#x60;, for allegro-sk: &#x60;sk-SK&#x60;. Check endpoint GET /marketplaces for acceptable language values. (optional)
     * @param searchMode Defines where the given phrase should be searched in. Allowed values:    - *REGULAR* - searching for a phrase in the title,   - *CLOSED* - searching for a phrase in the title of closed offers. Available only for &#x60;allegro-pl&#x60; marketplace. (optional, default to REGULAR)
     * @param offset Index of the first returned offer from all search results. Max offset is &#x60;600 - &lt;limit&gt;&#x60;. (optional, default to 0)
     * @param limit The maximum number of offers in a response. (optional, default to 60)
     * @param sort Search results sorting order. &#x60;+&#x60; or no prefix in the value means ascending order. &#x60;-&#x60; prefix means descending order. (optional, default to relevance)
     * @param include Specify parts of the response that should be included in the output. Allowed values are the names of top level entities and *all* as an alias to all entities. By default, all top level entities are included. Use &#x60;-&#x60; prefix to exclude an entity. Example: &#x60;include&#x3D;-all&amp;include&#x3D;filters&amp;include&#x3D;sort&#x60; - returns only filters and sort entities. (optional)
     * @param fallback Defines the behaviour of the search engine when no results with exact phrase match are found:    - *true* - related (not exact) results are returned,   - *false* - empty results are returned. (optional, default to true)
     * @param dynamicFilters You can filter and customize your search results to find exactly what you need by applying filters ids and their dictionary values to query according to the flowing pattern: id&#x3D;value. When the filter definition looks like:   &#x60;&#x60;&#x60;&#x60;     {       \&quot;id\&quot;: \&quot;parameter.11323\&quot;,       \&quot;type\&quot;: \&quot;MULTI\&quot;,       \&quot;name\&quot;: \&quot;Stan\&quot;,       \&quot;values\&quot;: [{           \&quot;value\&quot;: \&quot;11323_1\&quot;,           \&quot;name\&quot;: \&quot;nowe\&quot;,           \&quot;count\&quot;: 21,           \&quot;selected\&quot;: false         },         {           \&quot;value\&quot;: \&quot;11323_2\&quot;,           \&quot;name\&quot;: \&quot;używane\&quot;,           \&quot;count\&quot;: 157,           \&quot;selected\&quot;: false         },         {           \&quot;value\&quot;: \&quot;11323_238066\&quot;,           \&quot;name\&quot;: \&quot;po zwrocie\&quot;,           \&quot;count\&quot;: 1,           \&quot;selected\&quot;: false         }       ]     }   &#x60;&#x60;&#x60;&#x60; You can use &#39;Stan&#39; filter to query results, i.e.:   * &#x60;parameter.11323&#x3D;11323_1&#x60; for \&quot;nowe\&quot;   * &#x60;parameter.11323&#x3D;11323_2&#x60; for \&quot;używane\&quot;   * &#x60;parameter.11323&#x3D;11323_238066&#x60; for \&quot;po zwrocie\&quot;. (optional)
     * @return ResponseEntity&lt;ListingResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<ListingResponse> getListingWithHttpInfo(String categoryId, String phrase, String sellerId, String sellerLogin, String marketplaceId, String shippingCountry, String currency, String acceptLanguage, String searchMode, Integer offset, Integer limit, String sort, String include, Boolean fallback, Map<String, String> dynamicFilters) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "category.id", categoryId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "phrase", phrase));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "seller.id", sellerId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "seller.login", sellerLogin));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "marketplaceId", marketplaceId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "shipping.country", shippingCountry));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "currency", currency));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "searchMode", searchMode));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "sort", sort));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "include", include));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "fallback", fallback));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "Dynamic filters", dynamicFilters));

        if (acceptLanguage != null)
        localVarHeaderParams.add("Accept-Language", apiClient.parameterToString(acceptLanguage));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user", "bearer-token-for-application" };

        ParameterizedTypeReference<ListingResponse> localReturnType = new ParameterizedTypeReference<ListingResponse>() {};
        return apiClient.invokeAPI("/offers/listing", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
