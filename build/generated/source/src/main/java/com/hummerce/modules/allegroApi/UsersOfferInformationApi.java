package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.AuthError;
import java.math.BigDecimal;
import com.hummerce.modules.allegroApi.model.ErrorsHolder;
import com.hummerce.modules.allegroApi.model.GetOfferSmartClassificationGET400Response;
import com.hummerce.modules.allegroApi.model.GetOfferSmartClassificationGET403Response;
import com.hummerce.modules.allegroApi.model.OffersSearchResultDto;
import com.hummerce.modules.allegroApi.model.SalePartialProductOfferResponse;
import com.hummerce.modules.allegroApi.model.SaleProductOfferResponseV1;
import com.hummerce.modules.allegroApi.model.SellerOfferEventsResponse;
import com.hummerce.modules.allegroApi.model.SmartOfferClassificationReport;
import java.util.UUID;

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
public class UsersOfferInformationApi {
    private ApiClient apiClient;

    public UsersOfferInformationApi() {
        this(new ApiClient());
    }

    public UsersOfferInformationApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Get events about the seller&#39;s offers
     * Use this endpoint to get events from the last 24 hours concerning changes in the authorized seller&#39;s offers. At present we support the following events:   - OFFER_ACTIVATED - offer is visible on site and available for purchase, occurs when offer status changes from ACTIVATING to ACTIVE.   - OFFER_CHANGED - occurs when offer&#39;s fields has been changed e.g. description or photos.   - OFFER_ENDED - offer is no longer available for purchase, occurs when offer status changes from ACTIVE to ENDED.   - OFFER_STOCK_CHANGED - stock in an offer was changed either via purchase or by seller.   - OFFER_PRICE_CHANGED - occurs when price in an offer was changed.   - OFFER_ARCHIVED - offer is no longer available on listing and has been archived.   - OFFER_BID_PLACED - bid was placed on the offer.   - OFFER_BID_CANCELED - bid for offer was canceled.   - OFFER_TRANSLATION_UPDATED - translation of offer was updated.   - OFFER_VISIBILITY_CHANGED - visibility of offer was changed on marketplaces.  Returned events may occur by actions made via browser or API. The resource allows you to get events concerning active offers and offers scheduled for activation (status ACTIVE and ACTIVATING). Returned events do not concern offers in INACTIVE and ENDED status (the exception is OFFER_ARCHIVED event). External id is returned for all event types except OFFER_BID_PLACED and OFFER_BID_CANCELED. Please note that one change may result in more than one event. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#dziennik-zdarzen-w-ofertach-sprzedawcy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#event-journal-concerning-changes-in-seller-s-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - The list of offer events returned successfully.
     * <p><b>400</b> - Invalid parameters supplied in the request.
     * <p><b>401</b> - Unauthorized
     * @param from The ID of the last seen event. Events that occured after the given event will be returned. (optional)
     * @param limit The number of events that will be returned in the response. (optional, default to 100)
     * @param type The types of events that will be returned in the response. All types of events are returned by default. (optional)
     * @return SellerOfferEventsResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public SellerOfferEventsResponse getOfferEvents(String from, Integer limit, List<String> type) throws RestClientException {
        return getOfferEventsWithHttpInfo(from, limit, type).getBody();
    }

    /**
     * Get events about the seller&#39;s offers
     * Use this endpoint to get events from the last 24 hours concerning changes in the authorized seller&#39;s offers. At present we support the following events:   - OFFER_ACTIVATED - offer is visible on site and available for purchase, occurs when offer status changes from ACTIVATING to ACTIVE.   - OFFER_CHANGED - occurs when offer&#39;s fields has been changed e.g. description or photos.   - OFFER_ENDED - offer is no longer available for purchase, occurs when offer status changes from ACTIVE to ENDED.   - OFFER_STOCK_CHANGED - stock in an offer was changed either via purchase or by seller.   - OFFER_PRICE_CHANGED - occurs when price in an offer was changed.   - OFFER_ARCHIVED - offer is no longer available on listing and has been archived.   - OFFER_BID_PLACED - bid was placed on the offer.   - OFFER_BID_CANCELED - bid for offer was canceled.   - OFFER_TRANSLATION_UPDATED - translation of offer was updated.   - OFFER_VISIBILITY_CHANGED - visibility of offer was changed on marketplaces.  Returned events may occur by actions made via browser or API. The resource allows you to get events concerning active offers and offers scheduled for activation (status ACTIVE and ACTIVATING). Returned events do not concern offers in INACTIVE and ENDED status (the exception is OFFER_ARCHIVED event). External id is returned for all event types except OFFER_BID_PLACED and OFFER_BID_CANCELED. Please note that one change may result in more than one event. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#dziennik-zdarzen-w-ofertach-sprzedawcy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#event-journal-concerning-changes-in-seller-s-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - The list of offer events returned successfully.
     * <p><b>400</b> - Invalid parameters supplied in the request.
     * <p><b>401</b> - Unauthorized
     * @param from The ID of the last seen event. Events that occured after the given event will be returned. (optional)
     * @param limit The number of events that will be returned in the response. (optional, default to 100)
     * @param type The types of events that will be returned in the response. All types of events are returned by default. (optional)
     * @return ResponseEntity&lt;SellerOfferEventsResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<SellerOfferEventsResponse> getOfferEventsWithHttpInfo(String from, Integer limit, List<String> type) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "from", from));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(ApiClient.CollectionFormat.valueOf("multi".toUpperCase(Locale.ROOT)), "type", type));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json", "application/json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<SellerOfferEventsResponse> localReturnType = new ParameterizedTypeReference<SellerOfferEventsResponse>() {};
        return apiClient.invokeAPI("/sale/offer-events", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get Smart! classification report of the particular offer
     * Use this resource to get a full Smart! offer classification report of one of your offers. Please keep in mind you have to meet Smart! seller conditions first - for more details, use *GET /sale/smart*. To learn more about Smart! offer requirements, see our knowledge base article: [PL](https://allegro.pl/pomoc/dla-sprzedajacych/informacje-dla-sprzedajacych/co-zrobic-aby-moje-oferty-byly-oznaczone-ikona-allegro-smart-lDkP8VbKncV) / [EN](https://allegro.pl/help/for-sellers/allegro-smart-for-sellers/how-can-i-make-my-offers-be-marked-with-the-allegro-smart-badge-rKD1RV30jFM). Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#kwalifikacja-oferty\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#offer-qualification\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully returned offer Smart! classification report
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized action
     * <p><b>403</b> - Offer does not belong to seller
     * <p><b>404</b> - Not Found
     * <p><b>422</b> - Unprocessable entity - The offer is being created in our system and we are not able to process it yet. Try again later. - Provided marketplaceId is not supported. 
     * @param offerId Offer identifier. (required)
     * @param marketplaceId Marketplace for which offer classification report will be returned. If not specified, the result of the offer&#39;s base marketplace will be returned. (optional)
     * @return SmartOfferClassificationReport
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public SmartOfferClassificationReport getOfferSmartClassificationGET(String offerId, String marketplaceId) throws RestClientException {
        return getOfferSmartClassificationGETWithHttpInfo(offerId, marketplaceId).getBody();
    }

    /**
     * Get Smart! classification report of the particular offer
     * Use this resource to get a full Smart! offer classification report of one of your offers. Please keep in mind you have to meet Smart! seller conditions first - for more details, use *GET /sale/smart*. To learn more about Smart! offer requirements, see our knowledge base article: [PL](https://allegro.pl/pomoc/dla-sprzedajacych/informacje-dla-sprzedajacych/co-zrobic-aby-moje-oferty-byly-oznaczone-ikona-allegro-smart-lDkP8VbKncV) / [EN](https://allegro.pl/help/for-sellers/allegro-smart-for-sellers/how-can-i-make-my-offers-be-marked-with-the-allegro-smart-badge-rKD1RV30jFM). Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#kwalifikacja-oferty\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#offer-qualification\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully returned offer Smart! classification report
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized action
     * <p><b>403</b> - Offer does not belong to seller
     * <p><b>404</b> - Not Found
     * <p><b>422</b> - Unprocessable entity - The offer is being created in our system and we are not able to process it yet. Try again later. - Provided marketplaceId is not supported. 
     * @param offerId Offer identifier. (required)
     * @param marketplaceId Marketplace for which offer classification report will be returned. If not specified, the result of the offer&#39;s base marketplace will be returned. (optional)
     * @return ResponseEntity&lt;SmartOfferClassificationReport&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<SmartOfferClassificationReport> getOfferSmartClassificationGETWithHttpInfo(String offerId, String marketplaceId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'offerId' is set
        if (offerId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerId' when calling getOfferSmartClassificationGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("offerId", offerId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "marketplaceId", marketplaceId));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<SmartOfferClassificationReport> localReturnType = new ParameterizedTypeReference<SmartOfferClassificationReport>() {};
        return apiClient.invokeAPI("/sale/offers/{offerId}/smart", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get selected data of the particular product-offer
     * Use this resource to retrieve selected data of the particular product-offer. The model and functionality is a subset of the full product offer get endpoint (&#x60;GET /sale/product-offers/{offerId}&#x60;), but it is faster and more reliable.
     * <p><b>200</b> - Offer returned successfully
     * <p><b>400</b> - Invalid offer ID format or unsupported part name
     * <p><b>401</b> - Unauthorized - access to this resource requires authorization
     * <p><b>403</b> - Access to offer is forbidden for this account
     * <p><b>404</b> - Offer not found
     * @param offerId Offer identifier. (required)
     * @param include Selection of parts intended to retrieve. Multiple parts can be specified at the same time. (required)
     * @param acceptLanguage Expected language of messages. (optional)
     * @return SalePartialProductOfferResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public SalePartialProductOfferResponse getPartialProductOffer(String offerId, List<String> include, String acceptLanguage) throws RestClientException {
        return getPartialProductOfferWithHttpInfo(offerId, include, acceptLanguage).getBody();
    }

    /**
     * Get selected data of the particular product-offer
     * Use this resource to retrieve selected data of the particular product-offer. The model and functionality is a subset of the full product offer get endpoint (&#x60;GET /sale/product-offers/{offerId}&#x60;), but it is faster and more reliable.
     * <p><b>200</b> - Offer returned successfully
     * <p><b>400</b> - Invalid offer ID format or unsupported part name
     * <p><b>401</b> - Unauthorized - access to this resource requires authorization
     * <p><b>403</b> - Access to offer is forbidden for this account
     * <p><b>404</b> - Offer not found
     * @param offerId Offer identifier. (required)
     * @param include Selection of parts intended to retrieve. Multiple parts can be specified at the same time. (required)
     * @param acceptLanguage Expected language of messages. (optional)
     * @return ResponseEntity&lt;SalePartialProductOfferResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<SalePartialProductOfferResponse> getPartialProductOfferWithHttpInfo(String offerId, List<String> include, String acceptLanguage) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'offerId' is set
        if (offerId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerId' when calling getPartialProductOffer");
        }
        
        // verify the required parameter 'include' is set
        if (include == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'include' when calling getPartialProductOffer");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("offerId", offerId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(ApiClient.CollectionFormat.valueOf("multi".toUpperCase(Locale.ROOT)), "include", include));

        if (acceptLanguage != null)
        localVarHeaderParams.add("Accept-Language", apiClient.parameterToString(acceptLanguage));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<SalePartialProductOfferResponse> localReturnType = new ParameterizedTypeReference<SalePartialProductOfferResponse>() {};
        return apiClient.invokeAPI("/sale/product-offers/{offerId}/parts", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get all data of the particular product-offer
     * Use this resource to retrieve all data of the particular product-offer. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#publikacja-oferty-w-asynchronicznym-api\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#offer-publication-in-asynchronous-api\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Offer returned successfully
     * <p><b>400</b> - Invalid offer ID format
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param offerId Offer identifier. (required)
     * @return SaleProductOfferResponseV1
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public SaleProductOfferResponseV1 getProductOffer(String offerId) throws RestClientException {
        return getProductOfferWithHttpInfo(offerId).getBody();
    }

    /**
     * Get all data of the particular product-offer
     * Use this resource to retrieve all data of the particular product-offer. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#publikacja-oferty-w-asynchronicznym-api\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#offer-publication-in-asynchronous-api\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Offer returned successfully
     * <p><b>400</b> - Invalid offer ID format
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param offerId Offer identifier. (required)
     * @return ResponseEntity&lt;SaleProductOfferResponseV1&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<SaleProductOfferResponseV1> getProductOfferWithHttpInfo(String offerId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'offerId' is set
        if (offerId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerId' when calling getProductOffer");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("offerId", offerId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<SaleProductOfferResponseV1> localReturnType = new ParameterizedTypeReference<SaleProductOfferResponseV1>() {};
        return apiClient.invokeAPI("/sale/product-offers/{offerId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get seller&#39;s offers
     * Use this resource to get the list of the seller&#39;s offers. You can use different query parameters to filter the list. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-moje-oferty-w-rest-api\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#list-of-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - The list of offers returned successfully.
     * <p><b>400</b> - The request query parameters are invalid.
     * <p><b>403</b> - The user has no rights to query offers or provided token is invalid.
     * @param offerId Offer ID. (optional)
     * @param name The text to search in the offer title. (optional)
     * @param sellingModePriceAmountGte The lower threshold of price.  If additionally a &#x60;publication.marketplace&#x60; is provided, searches using the price on the given marketplace. (optional)
     * @param sellingModePriceAmountLte The upper threshold of price.  If additionally a &#x60;publication.marketplace&#x60; is provided, searches using the price on the given marketplace. (optional)
     * @param sellingModePriceAutomationRuleId The ID of price automation rule. Returns offers with given price automation rule ID.  If additionally a &#x60;publication.marketplace&#x60; is provided, searches using the price automation rule on the given marketplace. (optional)
     * @param sellingModePriceAutomationRuleIdEmpty Allows to filter offers by existence of price automation rule ID. Passing &#39;false&#39; will return offers with any price automation rule, passing &#39;true&#39; will return offers without any price automation rules.  If additionally a &#x60;publication.marketplace&#x60; is provided, searches using the price automation rule on the given marketplace. (optional)
     * @param publicationStatus The publication status of the offer. Passing more than one value will search for offers with any of the given statuses. By default all statuses are included. Example: &#x60;publication.status&#x3D;INACTIVE&amp;publication.status&#x3D;ACTIVE&#x60; - returns offers with status &#x60;INACTIVE&#x60; or &#x60;ACTIVE&#x60;. (optional)
     * @param publicationMarketplace Either the base marketplace or an additional marketplace of the offer.  When passing the parameter &#x60;publication.marketplace&#x60;, searches for offers with the given marketplace as either its base marketplace or one of its additional marketplaces. When the parameter is omitted, searches for offers with all marketplaces.  In addition to searching, passing the parameter also influences the functionality of other query parameter by searching and sorting by data (e.g. price) on the given marketplace. (optional)
     * @param sellingModeFormat The offer&#39;s selling format. Passing more than one value will search for offers with any of the given formats. By default all formats are included. Example: &#x60;sellingMode.format&#x3D;BUY_NOW&amp;sellingMode.format&#x3D;ADVERTISEMENT&#x60; - returns offers with with format &#x60;BUY_NOW&#x60; or &#x60;ADVERTISEMENT&#x60;. (optional)
     * @param externalId The ID from the client&#39;s external system. Passing more than one value will search for offers with any of the given IDs. By default no ID is included. Example: &#x60;external.id&#x3D;1233&amp;external.id&#x3D;1234&#x60; - returns offers with ID &#x60;1233&#x60; or &#x60;1234&#x60;. Single ID length shouldn&#39;t exceed 100 characters. (optional)
     * @param deliveryShippingRatesId The ID of shipping rates. Returns offers with given shipping rates ID. (optional)
     * @param deliveryShippingRatesIdEmpty Allows to filter offers by existence of shipping rates ID. (optional)
     * @param sort The results&#39; sorting order. No prefix in the value means ascending order. &#x60;-&#x60; prefix means descending order. If you don&#39;t provide the sort parameter, the list is sorted by offer creation time, descending.  If additionally a &#x60;publication.marketplace&#x60; is provided, sorts by price and &#x60;stock.sold&#x60; using the data on the given marketplace. (optional)
     * @param limit The maximum number of offers returned in the response. (optional, default to 20)
     * @param offset Index of the first returned offer from all search results. Maximum sum of offset and limit is 10 000 000. (optional)
     * @param categoryId The identifier of the category, where you want to search for offers. (optional)
     * @param productIdEmpty Allows to filter offers by existence of product ID. (optional)
     * @param productizationRequired Allows to search for offers from categories where productization is required. (optional)
     * @param b2bBuyableOnlyByBusiness Allows to search for offers buyable only by businesses. (optional)
     * @param fundraisingCampaignId ID of the charity fundraising campaign that benefits from this offer. (optional)
     * @param fundraisingCampaignIdEmpty Allows to search for charity or commercial offers. (optional)
     * @param afterSalesServicesReturnPolicyId The ID of return policy. Returns offers with given return policy ID. (optional)
     * @return OffersSearchResultDto
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public OffersSearchResultDto searchOffersUsingGET(List<String> offerId, String name, BigDecimal sellingModePriceAmountGte, BigDecimal sellingModePriceAmountLte, String sellingModePriceAutomationRuleId, Boolean sellingModePriceAutomationRuleIdEmpty, List<String> publicationStatus, String publicationMarketplace, List<String> sellingModeFormat, List<String> externalId, UUID deliveryShippingRatesId, Boolean deliveryShippingRatesIdEmpty, String sort, Integer limit, Integer offset, String categoryId, Boolean productIdEmpty, Boolean productizationRequired, Boolean b2bBuyableOnlyByBusiness, UUID fundraisingCampaignId, Boolean fundraisingCampaignIdEmpty, UUID afterSalesServicesReturnPolicyId) throws RestClientException {
        return searchOffersUsingGETWithHttpInfo(offerId, name, sellingModePriceAmountGte, sellingModePriceAmountLte, sellingModePriceAutomationRuleId, sellingModePriceAutomationRuleIdEmpty, publicationStatus, publicationMarketplace, sellingModeFormat, externalId, deliveryShippingRatesId, deliveryShippingRatesIdEmpty, sort, limit, offset, categoryId, productIdEmpty, productizationRequired, b2bBuyableOnlyByBusiness, fundraisingCampaignId, fundraisingCampaignIdEmpty, afterSalesServicesReturnPolicyId).getBody();
    }

    /**
     * Get seller&#39;s offers
     * Use this resource to get the list of the seller&#39;s offers. You can use different query parameters to filter the list. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-moje-oferty-w-rest-api\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#list-of-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - The list of offers returned successfully.
     * <p><b>400</b> - The request query parameters are invalid.
     * <p><b>403</b> - The user has no rights to query offers or provided token is invalid.
     * @param offerId Offer ID. (optional)
     * @param name The text to search in the offer title. (optional)
     * @param sellingModePriceAmountGte The lower threshold of price.  If additionally a &#x60;publication.marketplace&#x60; is provided, searches using the price on the given marketplace. (optional)
     * @param sellingModePriceAmountLte The upper threshold of price.  If additionally a &#x60;publication.marketplace&#x60; is provided, searches using the price on the given marketplace. (optional)
     * @param sellingModePriceAutomationRuleId The ID of price automation rule. Returns offers with given price automation rule ID.  If additionally a &#x60;publication.marketplace&#x60; is provided, searches using the price automation rule on the given marketplace. (optional)
     * @param sellingModePriceAutomationRuleIdEmpty Allows to filter offers by existence of price automation rule ID. Passing &#39;false&#39; will return offers with any price automation rule, passing &#39;true&#39; will return offers without any price automation rules.  If additionally a &#x60;publication.marketplace&#x60; is provided, searches using the price automation rule on the given marketplace. (optional)
     * @param publicationStatus The publication status of the offer. Passing more than one value will search for offers with any of the given statuses. By default all statuses are included. Example: &#x60;publication.status&#x3D;INACTIVE&amp;publication.status&#x3D;ACTIVE&#x60; - returns offers with status &#x60;INACTIVE&#x60; or &#x60;ACTIVE&#x60;. (optional)
     * @param publicationMarketplace Either the base marketplace or an additional marketplace of the offer.  When passing the parameter &#x60;publication.marketplace&#x60;, searches for offers with the given marketplace as either its base marketplace or one of its additional marketplaces. When the parameter is omitted, searches for offers with all marketplaces.  In addition to searching, passing the parameter also influences the functionality of other query parameter by searching and sorting by data (e.g. price) on the given marketplace. (optional)
     * @param sellingModeFormat The offer&#39;s selling format. Passing more than one value will search for offers with any of the given formats. By default all formats are included. Example: &#x60;sellingMode.format&#x3D;BUY_NOW&amp;sellingMode.format&#x3D;ADVERTISEMENT&#x60; - returns offers with with format &#x60;BUY_NOW&#x60; or &#x60;ADVERTISEMENT&#x60;. (optional)
     * @param externalId The ID from the client&#39;s external system. Passing more than one value will search for offers with any of the given IDs. By default no ID is included. Example: &#x60;external.id&#x3D;1233&amp;external.id&#x3D;1234&#x60; - returns offers with ID &#x60;1233&#x60; or &#x60;1234&#x60;. Single ID length shouldn&#39;t exceed 100 characters. (optional)
     * @param deliveryShippingRatesId The ID of shipping rates. Returns offers with given shipping rates ID. (optional)
     * @param deliveryShippingRatesIdEmpty Allows to filter offers by existence of shipping rates ID. (optional)
     * @param sort The results&#39; sorting order. No prefix in the value means ascending order. &#x60;-&#x60; prefix means descending order. If you don&#39;t provide the sort parameter, the list is sorted by offer creation time, descending.  If additionally a &#x60;publication.marketplace&#x60; is provided, sorts by price and &#x60;stock.sold&#x60; using the data on the given marketplace. (optional)
     * @param limit The maximum number of offers returned in the response. (optional, default to 20)
     * @param offset Index of the first returned offer from all search results. Maximum sum of offset and limit is 10 000 000. (optional)
     * @param categoryId The identifier of the category, where you want to search for offers. (optional)
     * @param productIdEmpty Allows to filter offers by existence of product ID. (optional)
     * @param productizationRequired Allows to search for offers from categories where productization is required. (optional)
     * @param b2bBuyableOnlyByBusiness Allows to search for offers buyable only by businesses. (optional)
     * @param fundraisingCampaignId ID of the charity fundraising campaign that benefits from this offer. (optional)
     * @param fundraisingCampaignIdEmpty Allows to search for charity or commercial offers. (optional)
     * @param afterSalesServicesReturnPolicyId The ID of return policy. Returns offers with given return policy ID. (optional)
     * @return ResponseEntity&lt;OffersSearchResultDto&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<OffersSearchResultDto> searchOffersUsingGETWithHttpInfo(List<String> offerId, String name, BigDecimal sellingModePriceAmountGte, BigDecimal sellingModePriceAmountLte, String sellingModePriceAutomationRuleId, Boolean sellingModePriceAutomationRuleIdEmpty, List<String> publicationStatus, String publicationMarketplace, List<String> sellingModeFormat, List<String> externalId, UUID deliveryShippingRatesId, Boolean deliveryShippingRatesIdEmpty, String sort, Integer limit, Integer offset, String categoryId, Boolean productIdEmpty, Boolean productizationRequired, Boolean b2bBuyableOnlyByBusiness, UUID fundraisingCampaignId, Boolean fundraisingCampaignIdEmpty, UUID afterSalesServicesReturnPolicyId) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(ApiClient.CollectionFormat.valueOf("multi".toUpperCase(Locale.ROOT)), "offer.id", offerId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "name", name));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "sellingMode.price.amount.gte", sellingModePriceAmountGte));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "sellingMode.price.amount.lte", sellingModePriceAmountLte));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "sellingMode.priceAutomation.rule.id", sellingModePriceAutomationRuleId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "sellingMode.priceAutomation.rule.id.empty", sellingModePriceAutomationRuleIdEmpty));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(ApiClient.CollectionFormat.valueOf("multi".toUpperCase(Locale.ROOT)), "publication.status", publicationStatus));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "publication.marketplace", publicationMarketplace));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(ApiClient.CollectionFormat.valueOf("multi".toUpperCase(Locale.ROOT)), "sellingMode.format", sellingModeFormat));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(ApiClient.CollectionFormat.valueOf("multi".toUpperCase(Locale.ROOT)), "external.id", externalId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "delivery.shippingRates.id", deliveryShippingRatesId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "delivery.shippingRates.id.empty", deliveryShippingRatesIdEmpty));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "sort", sort));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "category.id", categoryId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "product.id.empty", productIdEmpty));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "productizationRequired", productizationRequired));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "b2b.buyableOnlyByBusiness", b2bBuyableOnlyByBusiness));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "fundraisingCampaign.id", fundraisingCampaignId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "fundraisingCampaign.id.empty", fundraisingCampaignIdEmpty));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "afterSalesServices.returnPolicy.id", afterSalesServicesReturnPolicyId));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<OffersSearchResultDto> localReturnType = new ParameterizedTypeReference<OffersSearchResultDto>() {};
        return apiClient.invokeAPI("/sale/offers", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
