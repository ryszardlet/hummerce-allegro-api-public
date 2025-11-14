package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.AuthError;
import com.hummerce.modules.allegroApi.model.OfferRating;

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
public class OfferRatingApi {
    private ApiClient apiClient;

    public OfferRatingApi() {
        this(new ApiClient());
    }

    public OfferRatingApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Get offer rating
     * Use this resource to get offer rating. Read more: &lt;a href&#x3D;\&quot;../../news/nowy-zasob-do-pobrania-oceny-produktu-q018mmPe0H7\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resource-to-retrieve-product-rating-q018mmPrWUX\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK.
     * <p><b>403</b> - Offer access denied.
     * <p><b>404</b> - Offer not found.
     * <p><b>401</b> - Unauthorized action.
     * @param offerId Offer identifier. (required)
     * @return OfferRating
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public OfferRating offerRatingGET(String offerId) throws RestClientException {
        return offerRatingGETWithHttpInfo(offerId).getBody();
    }

    /**
     * Get offer rating
     * Use this resource to get offer rating. Read more: &lt;a href&#x3D;\&quot;../../news/nowy-zasob-do-pobrania-oceny-produktu-q018mmPe0H7\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resource-to-retrieve-product-rating-q018mmPrWUX\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK.
     * <p><b>403</b> - Offer access denied.
     * <p><b>404</b> - Offer not found.
     * <p><b>401</b> - Unauthorized action.
     * @param offerId Offer identifier. (required)
     * @return ResponseEntity&lt;OfferRating&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<OfferRating> offerRatingGETWithHttpInfo(String offerId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'offerId' is set
        if (offerId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerId' when calling offerRatingGET");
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

        ParameterizedTypeReference<OfferRating> localReturnType = new ParameterizedTypeReference<OfferRating>() {};
        return apiClient.invokeAPI("/sale/offers/{offerId}/rating", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
