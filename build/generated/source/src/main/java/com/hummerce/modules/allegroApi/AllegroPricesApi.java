package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.AllegroPricesAccountChangeRequest;
import com.hummerce.modules.allegroApi.model.AllegroPricesAccountConsentChangeResponse;
import com.hummerce.modules.allegroApi.model.AllegroPricesEligibilityResponse;
import com.hummerce.modules.allegroApi.model.AllegroPricesOfferChangeRequest;
import com.hummerce.modules.allegroApi.model.AllegroPricesOfferConsentChangeResponse;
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
public class AllegroPricesApi {
    private ApiClient apiClient;

    public AllegroPricesApi() {
        this(new ApiClient());
    }

    public AllegroPricesApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Get the current consents&#39; state for an offer
     * Use this resource to get the current Allegro Prices consent value for the offer on each of the available marketplaces. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#allegro-ceny-jak-zarzadzac-zgodami-na-uczestnictwo-w-programie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#allegro-prices-how-to-manage-program-participation-consents\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Consent value returned successfully.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - Offer does not belong to seller.
     * <p><b>404</b> - Offer not found.
     * @param offerId The offer ID. (required)
     * @return AllegroPricesOfferConsentChangeResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public AllegroPricesOfferConsentChangeResponse getAllegroPricesConsentForOffer(String offerId) throws RestClientException {
        return getAllegroPricesConsentForOfferWithHttpInfo(offerId).getBody();
    }

    /**
     * Get the current consents&#39; state for an offer
     * Use this resource to get the current Allegro Prices consent value for the offer on each of the available marketplaces. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#allegro-ceny-jak-zarzadzac-zgodami-na-uczestnictwo-w-programie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#allegro-prices-how-to-manage-program-participation-consents\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Consent value returned successfully.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - Offer does not belong to seller.
     * <p><b>404</b> - Offer not found.
     * @param offerId The offer ID. (required)
     * @return ResponseEntity&lt;AllegroPricesOfferConsentChangeResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<AllegroPricesOfferConsentChangeResponse> getAllegroPricesConsentForOfferWithHttpInfo(String offerId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'offerId' is set
        if (offerId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerId' when calling getAllegroPricesConsentForOffer");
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

        ParameterizedTypeReference<AllegroPricesOfferConsentChangeResponse> localReturnType = new ParameterizedTypeReference<AllegroPricesOfferConsentChangeResponse>() {};
        return apiClient.invokeAPI("/sale/allegro-prices-offer-consents/{offerId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the current eligibility information for the account
     * Use this resource to get the current Allegro Prices eligibility information for the account on each of the available marketplaces. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#allegro-ceny-jak-zarzadzac-zgodami-na-uczestnictwo-w-programie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#allegro-prices-how-to-manage-program-participation-consents\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Allegro Prices eligibility information for the account returned successfully.
     * <p><b>401</b> - Unauthorized.
     * @return AllegroPricesEligibilityResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public AllegroPricesEligibilityResponse getAllegroPricesEligibilityForAccount() throws RestClientException {
        return getAllegroPricesEligibilityForAccountWithHttpInfo().getBody();
    }

    /**
     * Get the current eligibility information for the account
     * Use this resource to get the current Allegro Prices eligibility information for the account on each of the available marketplaces. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#allegro-ceny-jak-zarzadzac-zgodami-na-uczestnictwo-w-programie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#allegro-prices-how-to-manage-program-participation-consents\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Allegro Prices eligibility information for the account returned successfully.
     * <p><b>401</b> - Unauthorized.
     * @return ResponseEntity&lt;AllegroPricesEligibilityResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<AllegroPricesEligibilityResponse> getAllegroPricesEligibilityForAccountWithHttpInfo() throws RestClientException {
        Object localVarPostBody = null;
        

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

        ParameterizedTypeReference<AllegroPricesEligibilityResponse> localReturnType = new ParameterizedTypeReference<AllegroPricesEligibilityResponse>() {};
        return apiClient.invokeAPI("/sale/allegro-prices-account-eligibility", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Update consents for the account
     * Use this resource to update the Allegro Prices consent value for the account on chosen marketplaces. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#allegro-ceny-jak-zarzadzac-zgodami-na-uczestnictwo-w-programie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#allegro-prices-how-to-manage-program-participation-consents\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Allegro Prices consents&#39; state for the account was updated successfully.
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized
     * <p><b>422</b> - Unprocessable Entity
     * @param allegroPricesAccountChangeRequest  (required)
     * @return AllegroPricesAccountConsentChangeResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public AllegroPricesAccountConsentChangeResponse updateAllegroPricesConsentForAccount(AllegroPricesAccountChangeRequest allegroPricesAccountChangeRequest) throws RestClientException {
        return updateAllegroPricesConsentForAccountWithHttpInfo(allegroPricesAccountChangeRequest).getBody();
    }

    /**
     * Update consents for the account
     * Use this resource to update the Allegro Prices consent value for the account on chosen marketplaces. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#allegro-ceny-jak-zarzadzac-zgodami-na-uczestnictwo-w-programie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#allegro-prices-how-to-manage-program-participation-consents\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Allegro Prices consents&#39; state for the account was updated successfully.
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized
     * <p><b>422</b> - Unprocessable Entity
     * @param allegroPricesAccountChangeRequest  (required)
     * @return ResponseEntity&lt;AllegroPricesAccountConsentChangeResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<AllegroPricesAccountConsentChangeResponse> updateAllegroPricesConsentForAccountWithHttpInfo(AllegroPricesAccountChangeRequest allegroPricesAccountChangeRequest) throws RestClientException {
        Object localVarPostBody = allegroPricesAccountChangeRequest;
        
        // verify the required parameter 'allegroPricesAccountChangeRequest' is set
        if (allegroPricesAccountChangeRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'allegroPricesAccountChangeRequest' when calling updateAllegroPricesConsentForAccount");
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
            "application/json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<AllegroPricesAccountConsentChangeResponse> localReturnType = new ParameterizedTypeReference<AllegroPricesAccountConsentChangeResponse>() {};
        return apiClient.invokeAPI("/sale/allegro-prices-account-consent", HttpMethod.PUT, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Update consents for an offer
     * Use this resource to update the Allegro Prices consent value for the offer on chosen marketplaces. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#allegro-ceny-jak-zarzadzac-zgodami-na-uczestnictwo-w-programie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#allegro-prices-how-to-manage-program-participation-consents\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Allegro Prices consents&#39; state for the offer updated successfully.
     * <p><b>400</b> - Bad request.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - Offer does not belong to seller.
     * <p><b>404</b> - Offer not found.
     * <p><b>422</b> - Unprocessable Entity.
     * @param offerId The offer ID. (required)
     * @param allegroPricesOfferChangeRequest  (required)
     * @return AllegroPricesOfferConsentChangeResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public AllegroPricesOfferConsentChangeResponse updateAllegroPricesConsentForOffer(String offerId, AllegroPricesOfferChangeRequest allegroPricesOfferChangeRequest) throws RestClientException {
        return updateAllegroPricesConsentForOfferWithHttpInfo(offerId, allegroPricesOfferChangeRequest).getBody();
    }

    /**
     * Update consents for an offer
     * Use this resource to update the Allegro Prices consent value for the offer on chosen marketplaces. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#allegro-ceny-jak-zarzadzac-zgodami-na-uczestnictwo-w-programie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#allegro-prices-how-to-manage-program-participation-consents\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Allegro Prices consents&#39; state for the offer updated successfully.
     * <p><b>400</b> - Bad request.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - Offer does not belong to seller.
     * <p><b>404</b> - Offer not found.
     * <p><b>422</b> - Unprocessable Entity.
     * @param offerId The offer ID. (required)
     * @param allegroPricesOfferChangeRequest  (required)
     * @return ResponseEntity&lt;AllegroPricesOfferConsentChangeResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<AllegroPricesOfferConsentChangeResponse> updateAllegroPricesConsentForOfferWithHttpInfo(String offerId, AllegroPricesOfferChangeRequest allegroPricesOfferChangeRequest) throws RestClientException {
        Object localVarPostBody = allegroPricesOfferChangeRequest;
        
        // verify the required parameter 'offerId' is set
        if (offerId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerId' when calling updateAllegroPricesConsentForOffer");
        }
        
        // verify the required parameter 'allegroPricesOfferChangeRequest' is set
        if (allegroPricesOfferChangeRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'allegroPricesOfferChangeRequest' when calling updateAllegroPricesConsentForOffer");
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
        final String[] localVarContentTypes = { 
            "application/vnd.allegro.public.v1+json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<AllegroPricesOfferConsentChangeResponse> localReturnType = new ParameterizedTypeReference<AllegroPricesOfferConsentChangeResponse>() {};
        return apiClient.invokeAPI("/sale/allegro-prices-offer-consents/{offerId}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
