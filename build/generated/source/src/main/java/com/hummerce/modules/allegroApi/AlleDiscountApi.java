package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.AlleDiscountGetSubmitCommandResponse;
import com.hummerce.modules.allegroApi.model.AlleDiscountGetWithdrawCommandResponse;
import com.hummerce.modules.allegroApi.model.AlleDiscountListCampaignsResponse;
import com.hummerce.modules.allegroApi.model.AlleDiscountListEligibleResponse;
import com.hummerce.modules.allegroApi.model.AlleDiscountListSubmittedResponse;
import com.hummerce.modules.allegroApi.model.AlleDiscountSubmitCommandRequest;
import com.hummerce.modules.allegroApi.model.AlleDiscountSubmitCommandResponse;
import com.hummerce.modules.allegroApi.model.AlleDiscountWithdrawCommandRequest;
import com.hummerce.modules.allegroApi.model.AlleDiscountWithdrawCommandResponse;
import com.hummerce.modules.allegroApi.model.ErrorsHolder;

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
public class AlleDiscountApi {
    private ApiClient apiClient;

    public AlleDiscountApi() {
        this(new ApiClient());
    }

    public AlleDiscountApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * List AlleDiscount campaigns
     * List current AlleDiscount campaigns. Each campaign has its own list of goods (products) that indicate which offers can be submitted to it. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#lista-dostepnych-kampanii-alleobnizka\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#list-of-available-allediscount-campaigns\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Lists current AlleDiscount campaigns.
     * <p><b>404</b> - Not Found.
     * <p><b>400</b> - Bad Request.
     * <p><b>401</b> - Unauthorized.
     * @param campaignId Id of the searched campaign. If present, returns at most one entry. (optional)
     * @return AlleDiscountListCampaignsResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public AlleDiscountListCampaignsResponse getAlleDiscountCampaigns(String campaignId) throws RestClientException {
        return getAlleDiscountCampaignsWithHttpInfo(campaignId).getBody();
    }

    /**
     * List AlleDiscount campaigns
     * List current AlleDiscount campaigns. Each campaign has its own list of goods (products) that indicate which offers can be submitted to it. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#lista-dostepnych-kampanii-alleobnizka\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#list-of-available-allediscount-campaigns\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Lists current AlleDiscount campaigns.
     * <p><b>404</b> - Not Found.
     * <p><b>400</b> - Bad Request.
     * <p><b>401</b> - Unauthorized.
     * @param campaignId Id of the searched campaign. If present, returns at most one entry. (optional)
     * @return ResponseEntity&lt;AlleDiscountListCampaignsResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<AlleDiscountListCampaignsResponse> getAlleDiscountCampaignsWithHttpInfo(String campaignId) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "campaignId", campaignId));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<AlleDiscountListCampaignsResponse> localReturnType = new ParameterizedTypeReference<AlleDiscountListCampaignsResponse>() {};
        return apiClient.invokeAPI("/sale/alle-discount/campaigns", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * List eligible offers
     * Endpoint returning info about offers that can be submitted to a given AlleDiscount campaign. Only offer linked to the product in published list of goods (products) can be submitted to a given AlleDiscount campaign. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#lista-ofert-kwalifikujacych-sie-do-kampanii\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#list-of-offers-eligible-for-the-selected-campaign\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Lists offers eligible for submission.
     * <p><b>400</b> - Bad Request. Example error codes:   - OffsetNegative   - LimitBelowMin   - LimitAboveMax   - OfferIdInvalidFormat
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - Forbidden. Access to the AlleDiscount campaign may have been restricted, check user message.
     * <p><b>404</b> - Not Found. Check provided AlleDiscount campaign id.
     * @param campaignId Campaign id to list offers from. (required)
     * @param limit Maximum number of offers returned in the eligibleOffers list; max value is 200. (optional)
     * @param offset The number of offers to skip while listing the results. (optional)
     * @param meetsConditions If true, filters offers that only meet conditions of the campaign. (optional)
     * @param offerId ID of an offer; if the offer with the given ID exists, returns at most one element in the eligibleOffers list. (optional)
     * @return AlleDiscountListEligibleResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public AlleDiscountListEligibleResponse getOffersEligibleForAlleDiscount(String campaignId, Integer limit, Integer offset, Boolean meetsConditions, String offerId) throws RestClientException {
        return getOffersEligibleForAlleDiscountWithHttpInfo(campaignId, limit, offset, meetsConditions, offerId).getBody();
    }

    /**
     * List eligible offers
     * Endpoint returning info about offers that can be submitted to a given AlleDiscount campaign. Only offer linked to the product in published list of goods (products) can be submitted to a given AlleDiscount campaign. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#lista-ofert-kwalifikujacych-sie-do-kampanii\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#list-of-offers-eligible-for-the-selected-campaign\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Lists offers eligible for submission.
     * <p><b>400</b> - Bad Request. Example error codes:   - OffsetNegative   - LimitBelowMin   - LimitAboveMax   - OfferIdInvalidFormat
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - Forbidden. Access to the AlleDiscount campaign may have been restricted, check user message.
     * <p><b>404</b> - Not Found. Check provided AlleDiscount campaign id.
     * @param campaignId Campaign id to list offers from. (required)
     * @param limit Maximum number of offers returned in the eligibleOffers list; max value is 200. (optional)
     * @param offset The number of offers to skip while listing the results. (optional)
     * @param meetsConditions If true, filters offers that only meet conditions of the campaign. (optional)
     * @param offerId ID of an offer; if the offer with the given ID exists, returns at most one element in the eligibleOffers list. (optional)
     * @return ResponseEntity&lt;AlleDiscountListEligibleResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<AlleDiscountListEligibleResponse> getOffersEligibleForAlleDiscountWithHttpInfo(String campaignId, Integer limit, Integer offset, Boolean meetsConditions, String offerId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'campaignId' is set
        if (campaignId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'campaignId' when calling getOffersEligibleForAlleDiscount");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("campaignId", campaignId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "meetsConditions", meetsConditions));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offerId", offerId));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<AlleDiscountListEligibleResponse> localReturnType = new ParameterizedTypeReference<AlleDiscountListEligibleResponse>() {};
        return apiClient.invokeAPI("/sale/alle-discount/{campaignId}/eligible-offers", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * List offer participations
     * Endpoint returning info about offer participations for a given AlleDiscount campaign. With this endpoint you are able to validate if the offer participates in AlleDiscount and if it has lowered price on the platform. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#lista-ofert-zgloszonych-do-wybranej-kampanii\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#list-of-offers-submitted-for-the-selected-campaign\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Lists offer participations.
     * <p><b>400</b> - Bad Request.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - Forbidden. Access to the AlleDiscount campaign may have been restricted, check user message.
     * <p><b>404</b> - Not Found. Check provided AlleDiscount campaign id.
     * @param campaignId Campaign id to list offers from. (required)
     * @param limit Maximum number of offers returned in the eligibleOffers list; max value is 200. (optional)
     * @param offset The number of offers to skip while listing the results. (optional)
     * @param offerId ID of an offer; if the offer with the given ID exists, returns at most one element in the submittedOffers list. (optional)
     * @param participationId Id of the participation, returns at most one element in the submittedOffers list. (optional)
     * @return AlleDiscountListSubmittedResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public AlleDiscountListSubmittedResponse getOffersSubmittedToAlleDiscount(String campaignId, Integer limit, Integer offset, String offerId, String participationId) throws RestClientException {
        return getOffersSubmittedToAlleDiscountWithHttpInfo(campaignId, limit, offset, offerId, participationId).getBody();
    }

    /**
     * List offer participations
     * Endpoint returning info about offer participations for a given AlleDiscount campaign. With this endpoint you are able to validate if the offer participates in AlleDiscount and if it has lowered price on the platform. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#lista-ofert-zgloszonych-do-wybranej-kampanii\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#list-of-offers-submitted-for-the-selected-campaign\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Lists offer participations.
     * <p><b>400</b> - Bad Request.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - Forbidden. Access to the AlleDiscount campaign may have been restricted, check user message.
     * <p><b>404</b> - Not Found. Check provided AlleDiscount campaign id.
     * @param campaignId Campaign id to list offers from. (required)
     * @param limit Maximum number of offers returned in the eligibleOffers list; max value is 200. (optional)
     * @param offset The number of offers to skip while listing the results. (optional)
     * @param offerId ID of an offer; if the offer with the given ID exists, returns at most one element in the submittedOffers list. (optional)
     * @param participationId Id of the participation, returns at most one element in the submittedOffers list. (optional)
     * @return ResponseEntity&lt;AlleDiscountListSubmittedResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<AlleDiscountListSubmittedResponse> getOffersSubmittedToAlleDiscountWithHttpInfo(String campaignId, Integer limit, Integer offset, String offerId, String participationId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'campaignId' is set
        if (campaignId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'campaignId' when calling getOffersSubmittedToAlleDiscount");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("campaignId", campaignId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offerId", offerId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "participationId", participationId));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<AlleDiscountListSubmittedResponse> localReturnType = new ParameterizedTypeReference<AlleDiscountListSubmittedResponse>() {};
        return apiClient.invokeAPI("/sale/alle-discount/{campaignId}/submitted-offers", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the offer submission command status
     * Use this resource to get information about the submit offer command execution status. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#jak-sprawdzic-status-zgloszenia-oferty-do-kampanii\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#how-to-check-the-status-of-an-offer-submission-to-a-campaign\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns command output with status and possible errors.
     * <p><b>401</b> - Unauthorized.
     * <p><b>404</b> - Not Found. Check provided command id.
     * @param commandId Command id in UUID format, must be unique. (required)
     * @return AlleDiscountGetSubmitCommandResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public AlleDiscountGetSubmitCommandResponse getSubmitOfferToAlleDiscountCommandsStatus(String commandId) throws RestClientException {
        return getSubmitOfferToAlleDiscountCommandsStatusWithHttpInfo(commandId).getBody();
    }

    /**
     * Get the offer submission command status
     * Use this resource to get information about the submit offer command execution status. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#jak-sprawdzic-status-zgloszenia-oferty-do-kampanii\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#how-to-check-the-status-of-an-offer-submission-to-a-campaign\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns command output with status and possible errors.
     * <p><b>401</b> - Unauthorized.
     * <p><b>404</b> - Not Found. Check provided command id.
     * @param commandId Command id in UUID format, must be unique. (required)
     * @return ResponseEntity&lt;AlleDiscountGetSubmitCommandResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<AlleDiscountGetSubmitCommandResponse> getSubmitOfferToAlleDiscountCommandsStatusWithHttpInfo(String commandId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'commandId' is set
        if (commandId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'commandId' when calling getSubmitOfferToAlleDiscountCommandsStatus");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("commandId", commandId);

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

        ParameterizedTypeReference<AlleDiscountGetSubmitCommandResponse> localReturnType = new ParameterizedTypeReference<AlleDiscountGetSubmitCommandResponse>() {};
        return apiClient.invokeAPI("/sale/alle-discount/submit-offer-commands/{commandId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the offer withdrawal command status
     * Use this resource to get information about the withdrawal command execution status. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#jak-sprawdzic-status-wycofania-oferty-z-kampanii\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#how-to-check-the-withdrawal-status-of-an-offer-from-a-campaign\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns command output with status and possible errors.
     * <p><b>401</b> - Unauthorized.
     * <p><b>404</b> - Not Found. Check provided command id.
     * @param commandId Command id in UUID format, must be unique. (required)
     * @return AlleDiscountGetWithdrawCommandResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public AlleDiscountGetWithdrawCommandResponse getWithdrawOfferFromAlleDiscountCommandsStatus(String commandId) throws RestClientException {
        return getWithdrawOfferFromAlleDiscountCommandsStatusWithHttpInfo(commandId).getBody();
    }

    /**
     * Get the offer withdrawal command status
     * Use this resource to get information about the withdrawal command execution status. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#jak-sprawdzic-status-wycofania-oferty-z-kampanii\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#how-to-check-the-withdrawal-status-of-an-offer-from-a-campaign\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns command output with status and possible errors.
     * <p><b>401</b> - Unauthorized.
     * <p><b>404</b> - Not Found. Check provided command id.
     * @param commandId Command id in UUID format, must be unique. (required)
     * @return ResponseEntity&lt;AlleDiscountGetWithdrawCommandResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<AlleDiscountGetWithdrawCommandResponse> getWithdrawOfferFromAlleDiscountCommandsStatusWithHttpInfo(String commandId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'commandId' is set
        if (commandId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'commandId' when calling getWithdrawOfferFromAlleDiscountCommandsStatus");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("commandId", commandId);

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

        ParameterizedTypeReference<AlleDiscountGetWithdrawCommandResponse> localReturnType = new ParameterizedTypeReference<AlleDiscountGetWithdrawCommandResponse>() {};
        return apiClient.invokeAPI("/sale/alle-discount/withdraw-offer-commands/{commandId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Create submit offer command
     * Use this resource to create a command for submitting an offer. Offer will be submitted to the AlleDiscount campaign only if command is processed successfully. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#jak-zglosic-oferte-do-kampanii\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#how-to-submit-an-offer-to-a-campaign\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Command has been created.
     * <p><b>400</b> - Bad request. Example error codes:   - CommandIdNotValidUuid   - ProposedPriceAmountInvalidNumberFormat   - ProposedPriceAmountNotPositive   - ProposedPriceAmountInvalidDecimalPlaces   - ProposedPriceAmountCannotBeNull
     * <p><b>401</b> - Unauthorized.
     * <p><b>409</b> - Provided UUID is already being used.
     * @param alleDiscountSubmitCommandRequest  (required)
     * @return AlleDiscountSubmitCommandResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public AlleDiscountSubmitCommandResponse submitOfferToAlleDiscountCommands(AlleDiscountSubmitCommandRequest alleDiscountSubmitCommandRequest) throws RestClientException {
        return submitOfferToAlleDiscountCommandsWithHttpInfo(alleDiscountSubmitCommandRequest).getBody();
    }

    /**
     * Create submit offer command
     * Use this resource to create a command for submitting an offer. Offer will be submitted to the AlleDiscount campaign only if command is processed successfully. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#jak-zglosic-oferte-do-kampanii\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#how-to-submit-an-offer-to-a-campaign\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Command has been created.
     * <p><b>400</b> - Bad request. Example error codes:   - CommandIdNotValidUuid   - ProposedPriceAmountInvalidNumberFormat   - ProposedPriceAmountNotPositive   - ProposedPriceAmountInvalidDecimalPlaces   - ProposedPriceAmountCannotBeNull
     * <p><b>401</b> - Unauthorized.
     * <p><b>409</b> - Provided UUID is already being used.
     * @param alleDiscountSubmitCommandRequest  (required)
     * @return ResponseEntity&lt;AlleDiscountSubmitCommandResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<AlleDiscountSubmitCommandResponse> submitOfferToAlleDiscountCommandsWithHttpInfo(AlleDiscountSubmitCommandRequest alleDiscountSubmitCommandRequest) throws RestClientException {
        Object localVarPostBody = alleDiscountSubmitCommandRequest;
        
        // verify the required parameter 'alleDiscountSubmitCommandRequest' is set
        if (alleDiscountSubmitCommandRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'alleDiscountSubmitCommandRequest' when calling submitOfferToAlleDiscountCommands");
        }
        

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

        ParameterizedTypeReference<AlleDiscountSubmitCommandResponse> localReturnType = new ParameterizedTypeReference<AlleDiscountSubmitCommandResponse>() {};
        return apiClient.invokeAPI("/sale/alle-discount/submit-offer-commands", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Create withdraw offer command
     * Use this resource to create a command for withdrawing an offer from specific campaign. Offer will be withdrawn from the AlleDiscount campaign only if command is processed successfully. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#jak-wycofac-oferte-z-kampanii\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#how-to-withdraw-an-offer-from-a-campaign\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Command has been created.
     * <p><b>400</b> - Bad request. Example error codes:   - CommandIdNotValidUuid   - ParticipationIdMustBeUuid   - InputParticipationIdFieldMissing   - InputParticipationIdDoesNotExist
     * <p><b>401</b> - Unauthorized.
     * <p><b>409</b> - Provided UUID is already being used.
     * @param alleDiscountWithdrawCommandRequest  (required)
     * @return AlleDiscountWithdrawCommandResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public AlleDiscountWithdrawCommandResponse withdrawOfferFromAlleDiscountCommands(AlleDiscountWithdrawCommandRequest alleDiscountWithdrawCommandRequest) throws RestClientException {
        return withdrawOfferFromAlleDiscountCommandsWithHttpInfo(alleDiscountWithdrawCommandRequest).getBody();
    }

    /**
     * Create withdraw offer command
     * Use this resource to create a command for withdrawing an offer from specific campaign. Offer will be withdrawn from the AlleDiscount campaign only if command is processed successfully. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#jak-wycofac-oferte-z-kampanii\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#how-to-withdraw-an-offer-from-a-campaign\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Command has been created.
     * <p><b>400</b> - Bad request. Example error codes:   - CommandIdNotValidUuid   - ParticipationIdMustBeUuid   - InputParticipationIdFieldMissing   - InputParticipationIdDoesNotExist
     * <p><b>401</b> - Unauthorized.
     * <p><b>409</b> - Provided UUID is already being used.
     * @param alleDiscountWithdrawCommandRequest  (required)
     * @return ResponseEntity&lt;AlleDiscountWithdrawCommandResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<AlleDiscountWithdrawCommandResponse> withdrawOfferFromAlleDiscountCommandsWithHttpInfo(AlleDiscountWithdrawCommandRequest alleDiscountWithdrawCommandRequest) throws RestClientException {
        Object localVarPostBody = alleDiscountWithdrawCommandRequest;
        
        // verify the required parameter 'alleDiscountWithdrawCommandRequest' is set
        if (alleDiscountWithdrawCommandRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'alleDiscountWithdrawCommandRequest' when calling withdrawOfferFromAlleDiscountCommands");
        }
        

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

        ParameterizedTypeReference<AlleDiscountWithdrawCommandResponse> localReturnType = new ParameterizedTypeReference<AlleDiscountWithdrawCommandResponse>() {};
        return apiClient.invokeAPI("/sale/alle-discount/withdraw-offer-commands", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
