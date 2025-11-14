package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.GetRefundApplications200Response;
import com.hummerce.modules.allegroApi.model.RefundClaim;
import com.hummerce.modules.allegroApi.model.RefundClaimRequest;
import com.hummerce.modules.allegroApi.model.RefundClaimResponse;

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
public class CommissionRefundsApi {
    private ApiClient apiClient;

    public CommissionRefundsApi() {
        this(new ApiClient());
    }

    public CommissionRefundsApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Cancel a refund application
     * Use this resource to cancel a refund application. This cannot be undone. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-anulowac-wniosek-o-rabat-transakcyjny\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-cancel-sale-commission-refund\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>204</b> - Refund application was cancelled successfully.
     * <p><b>400</b> - Semantically incorrect request or provided conditions not correct.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - Refund application does not belong to you.
     * <p><b>404</b> - Refund application not found.
     * <p><b>406</b> - Not Acceptable.
     * <p><b>422</b> - Refund application has already been processed.
     * @param claimId Refund application ID. (required)
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public void cancelRefundApplication(String claimId) throws RestClientException {
        cancelRefundApplicationWithHttpInfo(claimId);
    }

    /**
     * Cancel a refund application
     * Use this resource to cancel a refund application. This cannot be undone. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-anulowac-wniosek-o-rabat-transakcyjny\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-cancel-sale-commission-refund\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>204</b> - Refund application was cancelled successfully.
     * <p><b>400</b> - Semantically incorrect request or provided conditions not correct.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - Refund application does not belong to you.
     * <p><b>404</b> - Refund application not found.
     * <p><b>406</b> - Not Acceptable.
     * <p><b>422</b> - Refund application has already been processed.
     * @param claimId Refund application ID. (required)
     * @return ResponseEntity&lt;Void&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Void> cancelRefundApplicationWithHttpInfo(String claimId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'claimId' is set
        if (claimId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'claimId' when calling cancelRefundApplication");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("claimId", claimId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = {  };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<Void> localReturnType = new ParameterizedTypeReference<Void>() {};
        return apiClient.invokeAPI("/order/refund-claims/{claimId}", HttpMethod.DELETE, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Create a refund application
     * Use this resource to create a refund application. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-utworzyc-wniosek-o-rabat-transakcyjny\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-create-a-sale-commission-refund-application\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - The refund application was created successfully.
     * <p><b>400</b> - Semantically incorrect request or provided conditions not correct.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - Forbidden.
     * <p><b>406</b> - Not Acceptable.
     * <p><b>422</b> - Unprocessable Entity.
     * @param refundClaimRequest  (required)
     * @return RefundClaimResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public RefundClaimResponse createRefundApplication(RefundClaimRequest refundClaimRequest) throws RestClientException {
        return createRefundApplicationWithHttpInfo(refundClaimRequest).getBody();
    }

    /**
     * Create a refund application
     * Use this resource to create a refund application. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-utworzyc-wniosek-o-rabat-transakcyjny\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-create-a-sale-commission-refund-application\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - The refund application was created successfully.
     * <p><b>400</b> - Semantically incorrect request or provided conditions not correct.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - Forbidden.
     * <p><b>406</b> - Not Acceptable.
     * <p><b>422</b> - Unprocessable Entity.
     * @param refundClaimRequest  (required)
     * @return ResponseEntity&lt;RefundClaimResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<RefundClaimResponse> createRefundApplicationWithHttpInfo(RefundClaimRequest refundClaimRequest) throws RestClientException {
        Object localVarPostBody = refundClaimRequest;
        
        // verify the required parameter 'refundClaimRequest' is set
        if (refundClaimRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'refundClaimRequest' when calling createRefundApplication");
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

        ParameterizedTypeReference<RefundClaimResponse> localReturnType = new ParameterizedTypeReference<RefundClaimResponse>() {};
        return apiClient.invokeAPI("/order/refund-claims", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get a refund application details
     * Use this resource to get refund application details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-pobrac-pojedynczy-wniosek-o-rabat-transakcyjny\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-retrieve-single-sale-commission-refund\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully returned refund application.
     * <p><b>400</b> - Semantically incorrect request or provided conditions not correct.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - Refund application does not belong to you.
     * <p><b>404</b> - Refund application not found.
     * <p><b>406</b> - Not Acceptable.
     * <p><b>422</b> - Unprocessable Entity.
     * @param claimId Refund application ID. (required)
     * @return RefundClaim
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public RefundClaim getRefundApplication(String claimId) throws RestClientException {
        return getRefundApplicationWithHttpInfo(claimId).getBody();
    }

    /**
     * Get a refund application details
     * Use this resource to get refund application details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-pobrac-pojedynczy-wniosek-o-rabat-transakcyjny\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-retrieve-single-sale-commission-refund\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully returned refund application.
     * <p><b>400</b> - Semantically incorrect request or provided conditions not correct.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - Refund application does not belong to you.
     * <p><b>404</b> - Refund application not found.
     * <p><b>406</b> - Not Acceptable.
     * <p><b>422</b> - Unprocessable Entity.
     * @param claimId Refund application ID. (required)
     * @return ResponseEntity&lt;RefundClaim&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<RefundClaim> getRefundApplicationWithHttpInfo(String claimId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'claimId' is set
        if (claimId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'claimId' when calling getRefundApplication");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("claimId", claimId);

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

        ParameterizedTypeReference<RefundClaim> localReturnType = new ParameterizedTypeReference<RefundClaim>() {};
        return apiClient.invokeAPI("/order/refund-claims/{claimId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get a list of refund applications
     * Use this resource to get a list of refund applications based on the provided query parameters. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-pobrac-liste-utworzonych-wnioskow-o-rabat-transakcyjny\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-retrieve-list-of-sale-commission-refunds\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully returned list of refund applications.
     * <p><b>400</b> - Semantically incorrect request or provided conditions not correct.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - Refund application does not belong to you.
     * <p><b>406</b> - Not Acceptable.
     * <p><b>422</b> - Unprocessable Entity.
     * @param lineItemOfferId ID of the offer associated with the refund application. (optional)
     * @param buyerLogin Login of the buyer that made the purchase associated with the refund application. (optional)
     * @param status Status of the refund application. (optional)
     * @param limit Maximum number of returned refund applications in response. (optional, default to 25)
     * @param offset Index of the first returned refund application from all search results. (optional, default to 0)
     * @return GetRefundApplications200Response
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public GetRefundApplications200Response getRefundApplications(String lineItemOfferId, String buyerLogin, String status, Integer limit, Integer offset) throws RestClientException {
        return getRefundApplicationsWithHttpInfo(lineItemOfferId, buyerLogin, status, limit, offset).getBody();
    }

    /**
     * Get a list of refund applications
     * Use this resource to get a list of refund applications based on the provided query parameters. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-pobrac-liste-utworzonych-wnioskow-o-rabat-transakcyjny\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-retrieve-list-of-sale-commission-refunds\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully returned list of refund applications.
     * <p><b>400</b> - Semantically incorrect request or provided conditions not correct.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - Refund application does not belong to you.
     * <p><b>406</b> - Not Acceptable.
     * <p><b>422</b> - Unprocessable Entity.
     * @param lineItemOfferId ID of the offer associated with the refund application. (optional)
     * @param buyerLogin Login of the buyer that made the purchase associated with the refund application. (optional)
     * @param status Status of the refund application. (optional)
     * @param limit Maximum number of returned refund applications in response. (optional, default to 25)
     * @param offset Index of the first returned refund application from all search results. (optional, default to 0)
     * @return ResponseEntity&lt;GetRefundApplications200Response&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<GetRefundApplications200Response> getRefundApplicationsWithHttpInfo(String lineItemOfferId, String buyerLogin, String status, Integer limit, Integer offset) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "lineItem.offer.id", lineItemOfferId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "buyer.login", buyerLogin));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "status", status));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<GetRefundApplications200Response> localReturnType = new ParameterizedTypeReference<GetRefundApplications200Response>() {};
        return apiClient.invokeAPI("/order/refund-claims", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
