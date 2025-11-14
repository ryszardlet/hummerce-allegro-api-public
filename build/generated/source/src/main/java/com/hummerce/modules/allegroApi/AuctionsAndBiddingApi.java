package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.AuthError;
import com.hummerce.modules.allegroApi.model.BidRequest;
import com.hummerce.modules.allegroApi.model.ErrorsHolder;
import com.hummerce.modules.allegroApi.model.MyBidResponse;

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
public class AuctionsAndBiddingApi {
    private ApiClient apiClient;

    public AuctionsAndBiddingApi() {
        this(new ApiClient());
    }

    public AuctionsAndBiddingApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Get current user&#39;s bid information
     * Get current user&#39;s bid information. Read more: &lt;a href&#x3D;\&quot;../../news/nowe-zasoby-zloz-oferte-kupna-w-licytacji-q018m02vDT1\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resources-place-a-bid-in-an-auction-rjWwEj1e7sG\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Bid information succesfully found.
     * <p><b>404</b> - Auction not found or user did not bid in the auction.
     * @param offerId The offer ID. (required)
     * @return MyBidResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public MyBidResponse getBid(String offerId) throws RestClientException {
        return getBidWithHttpInfo(offerId).getBody();
    }

    /**
     * Get current user&#39;s bid information
     * Get current user&#39;s bid information. Read more: &lt;a href&#x3D;\&quot;../../news/nowe-zasoby-zloz-oferte-kupna-w-licytacji-q018m02vDT1\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resources-place-a-bid-in-an-auction-rjWwEj1e7sG\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Bid information succesfully found.
     * <p><b>404</b> - Auction not found or user did not bid in the auction.
     * @param offerId The offer ID. (required)
     * @return ResponseEntity&lt;MyBidResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<MyBidResponse> getBidWithHttpInfo(String offerId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'offerId' is set
        if (offerId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerId' when calling getBid");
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

        ParameterizedTypeReference<MyBidResponse> localReturnType = new ParameterizedTypeReference<MyBidResponse>() {};
        return apiClient.invokeAPI("/bidding/offers/{offerId}/bid", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Place a bid in an auction
     * Place a bid in an auction. Read more: &lt;a href&#x3D;\&quot;../../news/nowe-zasoby-zloz-oferte-kupna-w-licytacji-q018m02vDT1\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resources-place-a-bid-in-an-auction-rjWwEj1e7sG\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Bid succesfully placed
     * <p><b>400</b> - Bad request.
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - Auction not found.
     * <p><b>422</b> - If bidding was not allowed (see message for explanation).
     * @param offerId The offer ID. (required)
     * @param bidRequest  (optional)
     * @return MyBidResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public MyBidResponse placeBid(String offerId, BidRequest bidRequest) throws RestClientException {
        return placeBidWithHttpInfo(offerId, bidRequest).getBody();
    }

    /**
     * Place a bid in an auction
     * Place a bid in an auction. Read more: &lt;a href&#x3D;\&quot;../../news/nowe-zasoby-zloz-oferte-kupna-w-licytacji-q018m02vDT1\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resources-place-a-bid-in-an-auction-rjWwEj1e7sG\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Bid succesfully placed
     * <p><b>400</b> - Bad request.
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - Auction not found.
     * <p><b>422</b> - If bidding was not allowed (see message for explanation).
     * @param offerId The offer ID. (required)
     * @param bidRequest  (optional)
     * @return ResponseEntity&lt;MyBidResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<MyBidResponse> placeBidWithHttpInfo(String offerId, BidRequest bidRequest) throws RestClientException {
        Object localVarPostBody = bidRequest;
        
        // verify the required parameter 'offerId' is set
        if (offerId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerId' when calling placeBid");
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

        ParameterizedTypeReference<MyBidResponse> localReturnType = new ParameterizedTypeReference<MyBidResponse>() {};
        return apiClient.invokeAPI("/bidding/offers/{offerId}/bid", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
