package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.AuthError;
import com.hummerce.modules.allegroApi.model.BadgeApplication;
import com.hummerce.modules.allegroApi.model.BadgeApplicationRequest;
import com.hummerce.modules.allegroApi.model.BadgeApplications;
import com.hummerce.modules.allegroApi.model.BadgeOperation;
import com.hummerce.modules.allegroApi.model.BadgePatchRequest;
import com.hummerce.modules.allegroApi.model.BadgesList;
import com.hummerce.modules.allegroApi.model.ErrorsHolder;
import com.hummerce.modules.allegroApi.model.GetBadgeCampaignsList;
import com.hummerce.modules.allegroApi.model.PatchBadge202Response;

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
public class BadgeCampaignsApi {
    private ApiClient apiClient;

    public BadgeCampaignsApi() {
        this(new ApiClient());
    }

    public BadgeCampaignsApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Get a list of badge applications
     * Use this resource to get a list of badge applications. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#pobierz-swoje-zgloszenia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#retrieve-all-campaign-applications\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully returned badge applications list.
     * <p><b>400</b> - Invalid values supplied in the query parameters.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - The account is not a Business Account.
     * @param campaignId Campaign ID. (optional)
     * @param offerId Offer ID. (optional)
     * @param offset Offset. (optional)
     * @param limit The maximum number of applications returned in the response. (optional, default to 50)
     * @return BadgeApplications
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public BadgeApplications badgeApplicationsGetAll(String campaignId, String offerId, Integer offset, Integer limit) throws RestClientException {
        return badgeApplicationsGetAllWithHttpInfo(campaignId, offerId, offset, limit).getBody();
    }

    /**
     * Get a list of badge applications
     * Use this resource to get a list of badge applications. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#pobierz-swoje-zgloszenia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#retrieve-all-campaign-applications\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully returned badge applications list.
     * <p><b>400</b> - Invalid values supplied in the query parameters.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - The account is not a Business Account.
     * @param campaignId Campaign ID. (optional)
     * @param offerId Offer ID. (optional)
     * @param offset Offset. (optional)
     * @param limit The maximum number of applications returned in the response. (optional, default to 50)
     * @return ResponseEntity&lt;BadgeApplications&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<BadgeApplications> badgeApplicationsGetAllWithHttpInfo(String campaignId, String offerId, Integer offset, Integer limit) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "campaign.id", campaignId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offer.id", offerId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<BadgeApplications> localReturnType = new ParameterizedTypeReference<BadgeApplications>() {};
        return apiClient.invokeAPI("/sale/badge-applications", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get a badge application details
     * Use this resource to get a badge application details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#pobierz-dane-zgloszenie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#retrieve-campaign-application\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully returned badge application.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - The account is not a Business Account.
     * <p><b>404</b> - Badge application not found.
     * @param applicationId Badge application ID. (required)
     * @return BadgeApplication
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public BadgeApplication badgeApplicationsGetOne(String applicationId) throws RestClientException {
        return badgeApplicationsGetOneWithHttpInfo(applicationId).getBody();
    }

    /**
     * Get a badge application details
     * Use this resource to get a badge application details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#pobierz-dane-zgloszenie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#retrieve-campaign-application\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully returned badge application.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - The account is not a Business Account.
     * <p><b>404</b> - Badge application not found.
     * @param applicationId Badge application ID. (required)
     * @return ResponseEntity&lt;BadgeApplication&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<BadgeApplication> badgeApplicationsGetOneWithHttpInfo(String applicationId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'applicationId' is set
        if (applicationId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'applicationId' when calling badgeApplicationsGetOne");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("applicationId", applicationId);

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

        ParameterizedTypeReference<BadgeApplication> localReturnType = new ParameterizedTypeReference<BadgeApplication>() {};
        return apiClient.invokeAPI("/sale/badge-applications/{applicationId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get a list of available badge campaigns
     * Badge campaigns are another way to promote your offers. You can apply for a badge, which - depending on a type - will be displayed on your offer page of on the list of offers. First - use this resource to get a list of all available badge campaigns at the moment, then use *POST /sale/badges* to apply for badge. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#lista-dostepnych-kampanii\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#list-of-available-campaigns\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - List of available badge campaigns.
     * <p><b>400</b> - Invalid values supplied in the query parameters.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - The account is not a Business Account.
     * @param marketplaceId The marketplace of campaigns. (optional)
     * @return GetBadgeCampaignsList
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public GetBadgeCampaignsList badgeCampaignsGetAll(String marketplaceId) throws RestClientException {
        return badgeCampaignsGetAllWithHttpInfo(marketplaceId).getBody();
    }

    /**
     * Get a list of available badge campaigns
     * Badge campaigns are another way to promote your offers. You can apply for a badge, which - depending on a type - will be displayed on your offer page of on the list of offers. First - use this resource to get a list of all available badge campaigns at the moment, then use *POST /sale/badges* to apply for badge. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#lista-dostepnych-kampanii\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#list-of-available-campaigns\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - List of available badge campaigns.
     * <p><b>400</b> - Invalid values supplied in the query parameters.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - The account is not a Business Account.
     * @param marketplaceId The marketplace of campaigns. (optional)
     * @return ResponseEntity&lt;GetBadgeCampaignsList&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<GetBadgeCampaignsList> badgeCampaignsGetAllWithHttpInfo(String marketplaceId) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "marketplace.id", marketplaceId));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<GetBadgeCampaignsList> localReturnType = new ParameterizedTypeReference<GetBadgeCampaignsList>() {};
        return apiClient.invokeAPI("/sale/badge-campaigns", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get badge operation details
     * Use this resource to get badge operation details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#zmiana-ceny-i-zakonczenie-oznaczenia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#change-price-and-finish-badge\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully returned badge operation details.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - You don&#39;t have permission to access this resource.
     * <p><b>404</b> - Badge operation not found.
     * @param operationId Badge operation ID. (required)
     * @return BadgeOperation
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public BadgeOperation badgeOperationsGetOne(String operationId) throws RestClientException {
        return badgeOperationsGetOneWithHttpInfo(operationId).getBody();
    }

    /**
     * Get badge operation details
     * Use this resource to get badge operation details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#zmiana-ceny-i-zakonczenie-oznaczenia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#change-price-and-finish-badge\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully returned badge operation details.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - You don&#39;t have permission to access this resource.
     * <p><b>404</b> - Badge operation not found.
     * @param operationId Badge operation ID. (required)
     * @return ResponseEntity&lt;BadgeOperation&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<BadgeOperation> badgeOperationsGetOneWithHttpInfo(String operationId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'operationId' is set
        if (operationId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'operationId' when calling badgeOperationsGetOne");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("operationId", operationId);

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

        ParameterizedTypeReference<BadgeOperation> localReturnType = new ParameterizedTypeReference<BadgeOperation>() {};
        return apiClient.invokeAPI("/sale/badge-operations/{operationId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get a list of badges
     * Use this resource to get a list of badges in authorized seller&#39;s offers. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#kampanie-przypisane-do-ofert\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#check-badges-assigned-to-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully returned list of badges.
     * <p><b>400</b> - Invalid values supplied in the query parameters.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - The account is not a Business Account.
     * @param marketplaceId The marketplace of badges. (required)
     * @param offerId Offer ID. (optional)
     * @param offset Offset. (optional)
     * @param limit The maximum number of badges returned in the response. (optional, default to 50)
     * @return BadgesList
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public BadgesList getBadges(String marketplaceId, String offerId, Integer offset, Integer limit) throws RestClientException {
        return getBadgesWithHttpInfo(marketplaceId, offerId, offset, limit).getBody();
    }

    /**
     * Get a list of badges
     * Use this resource to get a list of badges in authorized seller&#39;s offers. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#kampanie-przypisane-do-ofert\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#check-badges-assigned-to-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully returned list of badges.
     * <p><b>400</b> - Invalid values supplied in the query parameters.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - The account is not a Business Account.
     * @param marketplaceId The marketplace of badges. (required)
     * @param offerId Offer ID. (optional)
     * @param offset Offset. (optional)
     * @param limit The maximum number of badges returned in the response. (optional, default to 50)
     * @return ResponseEntity&lt;BadgesList&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<BadgesList> getBadgesWithHttpInfo(String marketplaceId, String offerId, Integer offset, Integer limit) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'marketplaceId' is set
        if (marketplaceId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'marketplaceId' when calling getBadges");
        }
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offer.id", offerId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "marketplace.id", marketplaceId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<BadgesList> localReturnType = new ParameterizedTypeReference<BadgesList>() {};
        return apiClient.invokeAPI("/sale/badges", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Update campaign badge for the given offer
     * This resource allows you to update a campaign badge for the given offer. You can use *Location* provided in header of the response to track your update status. Update offer price in a campaign or finish marking an offer in a campaign. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#zmiana-ceny-i-zakonczenie-oznaczenia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#change-price-and-finish-badge\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>202</b> - Successfully requested badge update.
     * <p><b>400</b> - Syntactically incorrect request.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - You don&#39;t have permission to access this resource.
     * <p><b>404</b> - Resource not found.
     * <p><b>409</b> - Asynchronous badge operation for this offer already exists in status REQUESTED.
     * <p><b>422</b> - Validation error. Invalid parameters provided in the request.
     * @param offerId Offer ID. (required)
     * @param campaignId Campaign ID. (required)
     * @param badgePatchRequest  (optional)
     * @return PatchBadge202Response
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public PatchBadge202Response patchBadge(String offerId, String campaignId, BadgePatchRequest badgePatchRequest) throws RestClientException {
        return patchBadgeWithHttpInfo(offerId, campaignId, badgePatchRequest).getBody();
    }

    /**
     * Update campaign badge for the given offer
     * This resource allows you to update a campaign badge for the given offer. You can use *Location* provided in header of the response to track your update status. Update offer price in a campaign or finish marking an offer in a campaign. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#zmiana-ceny-i-zakonczenie-oznaczenia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#change-price-and-finish-badge\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>202</b> - Successfully requested badge update.
     * <p><b>400</b> - Syntactically incorrect request.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - You don&#39;t have permission to access this resource.
     * <p><b>404</b> - Resource not found.
     * <p><b>409</b> - Asynchronous badge operation for this offer already exists in status REQUESTED.
     * <p><b>422</b> - Validation error. Invalid parameters provided in the request.
     * @param offerId Offer ID. (required)
     * @param campaignId Campaign ID. (required)
     * @param badgePatchRequest  (optional)
     * @return ResponseEntity&lt;PatchBadge202Response&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<PatchBadge202Response> patchBadgeWithHttpInfo(String offerId, String campaignId, BadgePatchRequest badgePatchRequest) throws RestClientException {
        Object localVarPostBody = badgePatchRequest;
        
        // verify the required parameter 'offerId' is set
        if (offerId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerId' when calling patchBadge");
        }
        
        // verify the required parameter 'campaignId' is set
        if (campaignId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'campaignId' when calling patchBadge");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("offerId", offerId);
        uriVariables.put("campaignId", campaignId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/vnd.allegro.public.v1+json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<PatchBadge202Response> localReturnType = new ParameterizedTypeReference<PatchBadge202Response>() {};
        return apiClient.invokeAPI("/sale/badges/offers/{offerId}/campaigns/{campaignId}", HttpMethod.PATCH, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Apply for badge in selected offer
     * This resource allows you to apply for a badge. Most badges involve additional fee charged. Your badge application will be verified and you will be notified about the verification status via e-mail. You can use *Location* provided in header of the response to track your application status. Application will be removed after 30 days when status of the application was changed form PROCESSED or DECLINED. Fees will be charged in accordance with Annex No. 1 to the   &lt;a href&#x3D;\&quot;https://allegro.pl/regulaminy/regulamin-strefy-okazji-9dGVAPB69In\&quot;     target&#x3D;\&quot;_blank\&quot;&gt;Daily deals zone terms and conditions&lt;/a&gt;.  By using this resource you agree to the   &lt;a href&#x3D;\&quot;https://allegro.pl/regulaminy/regulamin-strefy-okazji-9dGVAPB69In\&quot;     target&#x3D;\&quot;_blank\&quot;&gt;Daily deals zone terms and conditions&lt;/a&gt; or   &lt;a href&#x3D;\&quot;https://allegro.pl/regulaminy/regulamin-programu-bonusowego-prowizja-nawet-0-5-0KPkAE7wkcv\&quot;     target&#x3D;\&quot;_blank\&quot;&gt;Commission discount terms and conditions&lt;/a&gt;. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#zglos-oferte-do-kampanii\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#submit-offer-to-a-campaign\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>202</b> - Successfully applied for a badge.
     * <p><b>400</b> - Syntactically incorrect request.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - The account is not a Business Account.
     * <p><b>422</b> - Validation error. Invalid parameters provided in the request.
     * @param badgeApplicationRequest  (optional)
     * @return BadgeApplication
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public BadgeApplication postBadges(BadgeApplicationRequest badgeApplicationRequest) throws RestClientException {
        return postBadgesWithHttpInfo(badgeApplicationRequest).getBody();
    }

    /**
     * Apply for badge in selected offer
     * This resource allows you to apply for a badge. Most badges involve additional fee charged. Your badge application will be verified and you will be notified about the verification status via e-mail. You can use *Location* provided in header of the response to track your application status. Application will be removed after 30 days when status of the application was changed form PROCESSED or DECLINED. Fees will be charged in accordance with Annex No. 1 to the   &lt;a href&#x3D;\&quot;https://allegro.pl/regulaminy/regulamin-strefy-okazji-9dGVAPB69In\&quot;     target&#x3D;\&quot;_blank\&quot;&gt;Daily deals zone terms and conditions&lt;/a&gt;.  By using this resource you agree to the   &lt;a href&#x3D;\&quot;https://allegro.pl/regulaminy/regulamin-strefy-okazji-9dGVAPB69In\&quot;     target&#x3D;\&quot;_blank\&quot;&gt;Daily deals zone terms and conditions&lt;/a&gt; or   &lt;a href&#x3D;\&quot;https://allegro.pl/regulaminy/regulamin-programu-bonusowego-prowizja-nawet-0-5-0KPkAE7wkcv\&quot;     target&#x3D;\&quot;_blank\&quot;&gt;Commission discount terms and conditions&lt;/a&gt;. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#zglos-oferte-do-kampanii\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#submit-offer-to-a-campaign\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>202</b> - Successfully applied for a badge.
     * <p><b>400</b> - Syntactically incorrect request.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - The account is not a Business Account.
     * <p><b>422</b> - Validation error. Invalid parameters provided in the request.
     * @param badgeApplicationRequest  (optional)
     * @return ResponseEntity&lt;BadgeApplication&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<BadgeApplication> postBadgesWithHttpInfo(BadgeApplicationRequest badgeApplicationRequest) throws RestClientException {
        Object localVarPostBody = badgeApplicationRequest;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/vnd.allegro.public.v1+json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<BadgeApplication> localReturnType = new ParameterizedTypeReference<BadgeApplication>() {};
        return apiClient.invokeAPI("/sale/badges", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
