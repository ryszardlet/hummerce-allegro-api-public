package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.AuthError;
import com.hummerce.modules.allegroApi.model.ErrorsHolder;
import com.hummerce.modules.allegroApi.model.FeePreviewResponse;
import com.hummerce.modules.allegroApi.model.OfferQuotesDto;
import com.hummerce.modules.allegroApi.model.PublicOfferPreviewRequest;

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
public class PricingApi {
    private ApiClient apiClient;

    public PricingApi() {
        this(new ApiClient());
    }

    public PricingApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Calculate fee and commission for an offer
     * Provides information about fee and commission for an offer. This resource is limited to 25 requests per second for a single user. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-sprawdzic-oplaty-nn9DOL5PASX#kalkulator-oplat\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-check-the-fees-3An6Wame3Um#fee-calculator\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Fee calculated successfully.
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized
     * <p><b>422</b> - Unprocessable Entity
     * @param publicOfferPreviewRequest  (required)
     * @return FeePreviewResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public FeePreviewResponse calculateFeePreviewUsingPOST(PublicOfferPreviewRequest publicOfferPreviewRequest) throws RestClientException {
        return calculateFeePreviewUsingPOSTWithHttpInfo(publicOfferPreviewRequest).getBody();
    }

    /**
     * Calculate fee and commission for an offer
     * Provides information about fee and commission for an offer. This resource is limited to 25 requests per second for a single user. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-sprawdzic-oplaty-nn9DOL5PASX#kalkulator-oplat\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-check-the-fees-3An6Wame3Um#fee-calculator\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Fee calculated successfully.
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized
     * <p><b>422</b> - Unprocessable Entity
     * @param publicOfferPreviewRequest  (required)
     * @return ResponseEntity&lt;FeePreviewResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<FeePreviewResponse> calculateFeePreviewUsingPOSTWithHttpInfo(PublicOfferPreviewRequest publicOfferPreviewRequest) throws RestClientException {
        Object localVarPostBody = publicOfferPreviewRequest;
        
        // verify the required parameter 'publicOfferPreviewRequest' is set
        if (publicOfferPreviewRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'publicOfferPreviewRequest' when calling calculateFeePreviewUsingPOST");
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

        ParameterizedTypeReference<FeePreviewResponse> localReturnType = new ParameterizedTypeReference<FeePreviewResponse>() {};
        return apiClient.invokeAPI("/pricing/offer-fee-preview", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the user&#39;s current offer quotes
     * This endpoint returns current offer quotes (listing and promo fees) cycles for authenticated user and list of offers. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-sprawdzic-oplaty-nn9DOL5PASX#data-naliczenia-kolejnej-oplaty\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-check-the-fees-3An6Wame3Um#check-when-a-fee-is-charged\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns current offer quotes
     * <p><b>400</b> - Invalid request.
     * <p><b>401</b> - Full authentication is required to access this resource
     * <p><b>403</b> - Forbidden
     * <p><b>503</b> - Service is currently unavailable. Please try again later.
     * @param offerId List of offer Ids, maximum 20 values. (required)
     * @return OfferQuotesDto
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public OfferQuotesDto offerQuotesPublicUsingGET(List<String> offerId) throws RestClientException {
        return offerQuotesPublicUsingGETWithHttpInfo(offerId).getBody();
    }

    /**
     * Get the user&#39;s current offer quotes
     * This endpoint returns current offer quotes (listing and promo fees) cycles for authenticated user and list of offers. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-sprawdzic-oplaty-nn9DOL5PASX#data-naliczenia-kolejnej-oplaty\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-check-the-fees-3An6Wame3Um#check-when-a-fee-is-charged\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns current offer quotes
     * <p><b>400</b> - Invalid request.
     * <p><b>401</b> - Full authentication is required to access this resource
     * <p><b>403</b> - Forbidden
     * <p><b>503</b> - Service is currently unavailable. Please try again later.
     * @param offerId List of offer Ids, maximum 20 values. (required)
     * @return ResponseEntity&lt;OfferQuotesDto&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<OfferQuotesDto> offerQuotesPublicUsingGETWithHttpInfo(List<String> offerId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'offerId' is set
        if (offerId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerId' when calling offerQuotesPublicUsingGET");
        }
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(ApiClient.CollectionFormat.valueOf("multi".toUpperCase(Locale.ROOT)), "offer.id", offerId));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<OfferQuotesDto> localReturnType = new ParameterizedTypeReference<OfferQuotesDto>() {};
        return apiClient.invokeAPI("/pricing/offer-quotes", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
