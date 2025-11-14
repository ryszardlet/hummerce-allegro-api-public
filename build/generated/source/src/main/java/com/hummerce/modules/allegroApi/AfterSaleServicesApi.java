package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.AfterSalesServicesAttachment;
import com.hummerce.modules.allegroApi.model.CreateAfterSalesServiceConditionsAttachmentUsingPOSTRequest;
import java.io.File;
import com.hummerce.modules.allegroApi.model.ImpliedWarrantiesListImpliedWarrantyBasic;
import com.hummerce.modules.allegroApi.model.ImpliedWarrantyRequest;
import com.hummerce.modules.allegroApi.model.ImpliedWarrantyResponse;
import com.hummerce.modules.allegroApi.model.ReturnPoliciesListReturnPolicy;
import com.hummerce.modules.allegroApi.model.ReturnPolicyRequest;
import com.hummerce.modules.allegroApi.model.ReturnPolicyResponse;
import com.hummerce.modules.allegroApi.model.WarrantiesListWarrantyBasic;
import com.hummerce.modules.allegroApi.model.WarrantyRequest;
import com.hummerce.modules.allegroApi.model.WarrantyResponse;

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
public class AfterSaleServicesApi {
    private ApiClient apiClient;

    public AfterSaleServicesApi() {
        this(new ApiClient());
    }

    public AfterSaleServicesApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Create a warranty attachment metadata
     * You can attach PDF files to warranties. Uploading attachments flow:   1. Create an attachment object to receive an upload URL (*POST /after-sales-service-conditions/attachments*),   2. Use the upload URL to submit the PDF file (*PUT /after-sales-service-conditions/attachments/{attachmentId}*),   3. Create (or update) warranty with attachment (*POST /after-sales-service-conditions/warranties*).    Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-dodac-zalacznik-do-informacji-o-gwarancjach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-add-attachment-to-warranty-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Attachment created successfully.
     * <p><b>400</b> - Syntactically incorrect request.
     * <p><b>401</b> - Invalid or missing bearer token.
     * <p><b>403</b> - Forbidden
     * <p><b>415</b> - Unsupported media type.
     * <p><b>422</b> - Unprocessable Entity.
     * @param createAfterSalesServiceConditionsAttachmentUsingPOSTRequest After sale services attachment (required)
     * @return AfterSalesServicesAttachment
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public AfterSalesServicesAttachment createAfterSalesServiceConditionsAttachmentUsingPOST(CreateAfterSalesServiceConditionsAttachmentUsingPOSTRequest createAfterSalesServiceConditionsAttachmentUsingPOSTRequest) throws RestClientException {
        return createAfterSalesServiceConditionsAttachmentUsingPOSTWithHttpInfo(createAfterSalesServiceConditionsAttachmentUsingPOSTRequest).getBody();
    }

    /**
     * Create a warranty attachment metadata
     * You can attach PDF files to warranties. Uploading attachments flow:   1. Create an attachment object to receive an upload URL (*POST /after-sales-service-conditions/attachments*),   2. Use the upload URL to submit the PDF file (*PUT /after-sales-service-conditions/attachments/{attachmentId}*),   3. Create (or update) warranty with attachment (*POST /after-sales-service-conditions/warranties*).    Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-dodac-zalacznik-do-informacji-o-gwarancjach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-add-attachment-to-warranty-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Attachment created successfully.
     * <p><b>400</b> - Syntactically incorrect request.
     * <p><b>401</b> - Invalid or missing bearer token.
     * <p><b>403</b> - Forbidden
     * <p><b>415</b> - Unsupported media type.
     * <p><b>422</b> - Unprocessable Entity.
     * @param createAfterSalesServiceConditionsAttachmentUsingPOSTRequest After sale services attachment (required)
     * @return ResponseEntity&lt;AfterSalesServicesAttachment&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<AfterSalesServicesAttachment> createAfterSalesServiceConditionsAttachmentUsingPOSTWithHttpInfo(CreateAfterSalesServiceConditionsAttachmentUsingPOSTRequest createAfterSalesServiceConditionsAttachmentUsingPOSTRequest) throws RestClientException {
        Object localVarPostBody = createAfterSalesServiceConditionsAttachmentUsingPOSTRequest;
        
        // verify the required parameter 'createAfterSalesServiceConditionsAttachmentUsingPOSTRequest' is set
        if (createAfterSalesServiceConditionsAttachmentUsingPOSTRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'createAfterSalesServiceConditionsAttachmentUsingPOSTRequest' when calling createAfterSalesServiceConditionsAttachmentUsingPOST");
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

        ParameterizedTypeReference<AfterSalesServicesAttachment> localReturnType = new ParameterizedTypeReference<AfterSalesServicesAttachment>() {};
        return apiClient.invokeAPI("/after-sales-service-conditions/attachments", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Create new user&#39;s implied warranty
     * Use this resource to create an implied warranty definition. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-dodac-informacje-o-warunkach-reklamacji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-add-implied-warranty-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Created
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Unprocessable Entity
     * @param impliedWarrantyRequest Implied warranty (required)
     * @return ImpliedWarrantyResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ImpliedWarrantyResponse createAfterSalesServiceImpliedWarrantyUsingPOST(ImpliedWarrantyRequest impliedWarrantyRequest) throws RestClientException {
        return createAfterSalesServiceImpliedWarrantyUsingPOSTWithHttpInfo(impliedWarrantyRequest).getBody();
    }

    /**
     * Create new user&#39;s implied warranty
     * Use this resource to create an implied warranty definition. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-dodac-informacje-o-warunkach-reklamacji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-add-implied-warranty-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Created
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Unprocessable Entity
     * @param impliedWarrantyRequest Implied warranty (required)
     * @return ResponseEntity&lt;ImpliedWarrantyResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<ImpliedWarrantyResponse> createAfterSalesServiceImpliedWarrantyUsingPOSTWithHttpInfo(ImpliedWarrantyRequest impliedWarrantyRequest) throws RestClientException {
        Object localVarPostBody = impliedWarrantyRequest;
        
        // verify the required parameter 'impliedWarrantyRequest' is set
        if (impliedWarrantyRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'impliedWarrantyRequest' when calling createAfterSalesServiceImpliedWarrantyUsingPOST");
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

        ParameterizedTypeReference<ImpliedWarrantyResponse> localReturnType = new ParameterizedTypeReference<ImpliedWarrantyResponse>() {};
        return apiClient.invokeAPI("/after-sales-service-conditions/implied-warranties", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Create new user&#39;s return policy
     * Use this resource to create a return policy definition. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-dodac-informacje-o-warunkach-zwrotow\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-add-return-policy-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Created
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Unprocessable Entity
     * @param returnPolicyRequest Return Policy (required)
     * @return ReturnPolicyResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ReturnPolicyResponse createAfterSalesServiceReturnPolicyUsingPOST(ReturnPolicyRequest returnPolicyRequest) throws RestClientException {
        return createAfterSalesServiceReturnPolicyUsingPOSTWithHttpInfo(returnPolicyRequest).getBody();
    }

    /**
     * Create new user&#39;s return policy
     * Use this resource to create a return policy definition. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-dodac-informacje-o-warunkach-zwrotow\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-add-return-policy-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Created
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Unprocessable Entity
     * @param returnPolicyRequest Return Policy (required)
     * @return ResponseEntity&lt;ReturnPolicyResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<ReturnPolicyResponse> createAfterSalesServiceReturnPolicyUsingPOSTWithHttpInfo(ReturnPolicyRequest returnPolicyRequest) throws RestClientException {
        Object localVarPostBody = returnPolicyRequest;
        
        // verify the required parameter 'returnPolicyRequest' is set
        if (returnPolicyRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'returnPolicyRequest' when calling createAfterSalesServiceReturnPolicyUsingPOST");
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

        ParameterizedTypeReference<ReturnPolicyResponse> localReturnType = new ParameterizedTypeReference<ReturnPolicyResponse>() {};
        return apiClient.invokeAPI("/after-sales-service-conditions/return-policies", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Create new user&#39;s warranty
     * Use this resource to create a warranty definition. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-dodac-informacje-o-gwarancjach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-add-warranty-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Created
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Unprocessable Entity
     * @param warrantyRequest Warranty (required)
     * @return WarrantyResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public WarrantyResponse createAfterSalesServiceWarrantyUsingPOST(WarrantyRequest warrantyRequest) throws RestClientException {
        return createAfterSalesServiceWarrantyUsingPOSTWithHttpInfo(warrantyRequest).getBody();
    }

    /**
     * Create new user&#39;s warranty
     * Use this resource to create a warranty definition. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-dodac-informacje-o-gwarancjach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-add-warranty-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Created
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Unprocessable Entity
     * @param warrantyRequest Warranty (required)
     * @return ResponseEntity&lt;WarrantyResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<WarrantyResponse> createAfterSalesServiceWarrantyUsingPOSTWithHttpInfo(WarrantyRequest warrantyRequest) throws RestClientException {
        Object localVarPostBody = warrantyRequest;
        
        // verify the required parameter 'warrantyRequest' is set
        if (warrantyRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'warrantyRequest' when calling createAfterSalesServiceWarrantyUsingPOST");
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

        ParameterizedTypeReference<WarrantyResponse> localReturnType = new ParameterizedTypeReference<WarrantyResponse>() {};
        return apiClient.invokeAPI("/after-sales-service-conditions/warranties", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Delete the user&#39;s return policy
     * Use this resource to delete a return policy definition.
     * <p><b>204</b> - No content
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param returnPolicyId The ID of the return policy. (required)
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public void deleteAfterSalesServiceReturnPolicyUsingDELETE(String returnPolicyId) throws RestClientException {
        deleteAfterSalesServiceReturnPolicyUsingDELETEWithHttpInfo(returnPolicyId);
    }

    /**
     * Delete the user&#39;s return policy
     * Use this resource to delete a return policy definition.
     * <p><b>204</b> - No content
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param returnPolicyId The ID of the return policy. (required)
     * @return ResponseEntity&lt;Void&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Void> deleteAfterSalesServiceReturnPolicyUsingDELETEWithHttpInfo(String returnPolicyId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'returnPolicyId' is set
        if (returnPolicyId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'returnPolicyId' when calling deleteAfterSalesServiceReturnPolicyUsingDELETE");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("returnPolicyId", returnPolicyId);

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
        return apiClient.invokeAPI("/after-sales-service-conditions/return-policies/{returnPolicyId}", HttpMethod.DELETE, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the user&#39;s implied warranty
     * Use this resource to get an implied warranty details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-warunki-reklamacji-przypisane-do-konta\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-implied-warranties-assigned-to-the-account\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param impliedWarrantyId The ID of the implied warranty. (required)
     * @return ImpliedWarrantyResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ImpliedWarrantyResponse getAfterSalesServiceImpliedWarrantyUsingGET(String impliedWarrantyId) throws RestClientException {
        return getAfterSalesServiceImpliedWarrantyUsingGETWithHttpInfo(impliedWarrantyId).getBody();
    }

    /**
     * Get the user&#39;s implied warranty
     * Use this resource to get an implied warranty details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-warunki-reklamacji-przypisane-do-konta\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-implied-warranties-assigned-to-the-account\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param impliedWarrantyId The ID of the implied warranty. (required)
     * @return ResponseEntity&lt;ImpliedWarrantyResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<ImpliedWarrantyResponse> getAfterSalesServiceImpliedWarrantyUsingGETWithHttpInfo(String impliedWarrantyId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'impliedWarrantyId' is set
        if (impliedWarrantyId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'impliedWarrantyId' when calling getAfterSalesServiceImpliedWarrantyUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("impliedWarrantyId", impliedWarrantyId);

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

        ParameterizedTypeReference<ImpliedWarrantyResponse> localReturnType = new ParameterizedTypeReference<ImpliedWarrantyResponse>() {};
        return apiClient.invokeAPI("/after-sales-service-conditions/implied-warranties/{impliedWarrantyId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the user&#39;s return policy
     * Use this resource to get a return policy details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-warunki-zwrotow-przypisane-do-konta\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-return-policies-assigned-to-the-account\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param returnPolicyId The ID of the return policy. (required)
     * @return ReturnPolicyResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ReturnPolicyResponse getAfterSalesServiceReturnPolicyUsingGET(String returnPolicyId) throws RestClientException {
        return getAfterSalesServiceReturnPolicyUsingGETWithHttpInfo(returnPolicyId).getBody();
    }

    /**
     * Get the user&#39;s return policy
     * Use this resource to get a return policy details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-warunki-zwrotow-przypisane-do-konta\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-return-policies-assigned-to-the-account\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param returnPolicyId The ID of the return policy. (required)
     * @return ResponseEntity&lt;ReturnPolicyResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<ReturnPolicyResponse> getAfterSalesServiceReturnPolicyUsingGETWithHttpInfo(String returnPolicyId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'returnPolicyId' is set
        if (returnPolicyId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'returnPolicyId' when calling getAfterSalesServiceReturnPolicyUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("returnPolicyId", returnPolicyId);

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

        ParameterizedTypeReference<ReturnPolicyResponse> localReturnType = new ParameterizedTypeReference<ReturnPolicyResponse>() {};
        return apiClient.invokeAPI("/after-sales-service-conditions/return-policies/{returnPolicyId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the user&#39;s warranty
     * Use this resource to get a warranty details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-informacje-o-gwarancjach-przypisanych-do-konta\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-warranties-assigned-to-the-account\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param warrantyId The ID of the warranty. (required)
     * @return WarrantyResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public WarrantyResponse getAfterSalesServiceWarrantyUsingGET(String warrantyId) throws RestClientException {
        return getAfterSalesServiceWarrantyUsingGETWithHttpInfo(warrantyId).getBody();
    }

    /**
     * Get the user&#39;s warranty
     * Use this resource to get a warranty details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-informacje-o-gwarancjach-przypisanych-do-konta\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-warranties-assigned-to-the-account\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param warrantyId The ID of the warranty. (required)
     * @return ResponseEntity&lt;WarrantyResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<WarrantyResponse> getAfterSalesServiceWarrantyUsingGETWithHttpInfo(String warrantyId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'warrantyId' is set
        if (warrantyId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'warrantyId' when calling getAfterSalesServiceWarrantyUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("warrantyId", warrantyId);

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

        ParameterizedTypeReference<WarrantyResponse> localReturnType = new ParameterizedTypeReference<WarrantyResponse>() {};
        return apiClient.invokeAPI("/after-sales-service-conditions/warranties/{warrantyId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the user&#39;s implied warranties
     * Use this resource to get seller implied warranties listing. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-warunki-reklamacji-przypisane-do-konta\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-implied-warranties-assigned-to-the-account\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param limit The limit of elements in the response. (optional, default to 60)
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @return ImpliedWarrantiesListImpliedWarrantyBasic
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ImpliedWarrantiesListImpliedWarrantyBasic getPublicSellerListingUsingGET(Integer limit, Integer offset) throws RestClientException {
        return getPublicSellerListingUsingGETWithHttpInfo(limit, offset).getBody();
    }

    /**
     * Get the user&#39;s implied warranties
     * Use this resource to get seller implied warranties listing. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-warunki-reklamacji-przypisane-do-konta\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-implied-warranties-assigned-to-the-account\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param limit The limit of elements in the response. (optional, default to 60)
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @return ResponseEntity&lt;ImpliedWarrantiesListImpliedWarrantyBasic&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<ImpliedWarrantiesListImpliedWarrantyBasic> getPublicSellerListingUsingGETWithHttpInfo(Integer limit, Integer offset) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<ImpliedWarrantiesListImpliedWarrantyBasic> localReturnType = new ParameterizedTypeReference<ImpliedWarrantiesListImpliedWarrantyBasic>() {};
        return apiClient.invokeAPI("/after-sales-service-conditions/implied-warranties", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the user&#39;s return policies
     * Use this resource to get seller return policies listing. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-warunki-zwrotow-przypisane-do-konta\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-return-policies-assigned-to-the-account\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param limit The limit of elements in the response. (optional, default to 60)
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @return ReturnPoliciesListReturnPolicy
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ReturnPoliciesListReturnPolicy getPublicSellerListingUsingGET1(Integer limit, Integer offset) throws RestClientException {
        return getPublicSellerListingUsingGET1WithHttpInfo(limit, offset).getBody();
    }

    /**
     * Get the user&#39;s return policies
     * Use this resource to get seller return policies listing. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-warunki-zwrotow-przypisane-do-konta\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-return-policies-assigned-to-the-account\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param limit The limit of elements in the response. (optional, default to 60)
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @return ResponseEntity&lt;ReturnPoliciesListReturnPolicy&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<ReturnPoliciesListReturnPolicy> getPublicSellerListingUsingGET1WithHttpInfo(Integer limit, Integer offset) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<ReturnPoliciesListReturnPolicy> localReturnType = new ParameterizedTypeReference<ReturnPoliciesListReturnPolicy>() {};
        return apiClient.invokeAPI("/after-sales-service-conditions/return-policies", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the user&#39;s warranties
     * Use this resource to get seller warranties listing. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-informacje-o-gwarancjach-przypisanych-do-konta\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-warranties-assigned-to-the-account\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param limit The limit of elements in the response. (optional, default to 60)
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @return WarrantiesListWarrantyBasic
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public WarrantiesListWarrantyBasic getPublicSellerListingUsingGET2(Integer limit, Integer offset) throws RestClientException {
        return getPublicSellerListingUsingGET2WithHttpInfo(limit, offset).getBody();
    }

    /**
     * Get the user&#39;s warranties
     * Use this resource to get seller warranties listing. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-informacje-o-gwarancjach-przypisanych-do-konta\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-warranties-assigned-to-the-account\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param limit The limit of elements in the response. (optional, default to 60)
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @return ResponseEntity&lt;WarrantiesListWarrantyBasic&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<WarrantiesListWarrantyBasic> getPublicSellerListingUsingGET2WithHttpInfo(Integer limit, Integer offset) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<WarrantiesListWarrantyBasic> localReturnType = new ParameterizedTypeReference<WarrantiesListWarrantyBasic>() {};
        return apiClient.invokeAPI("/after-sales-service-conditions/warranties", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Change the user&#39;s implied warranty
     * Use this resource to modify the implied warranty details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-edytowac-informacje-o-warunkach-reklamacji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-update-implied-warranty-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>422</b> - Unprocessable Entity
     * @param impliedWarrantyId The ID of the implied warranty. (required)
     * @param impliedWarrantyRequest Implied warranty (required)
     * @return ImpliedWarrantyResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ImpliedWarrantyResponse updateAfterSalesServiceImpliedWarrantyUsingPUT(String impliedWarrantyId, ImpliedWarrantyRequest impliedWarrantyRequest) throws RestClientException {
        return updateAfterSalesServiceImpliedWarrantyUsingPUTWithHttpInfo(impliedWarrantyId, impliedWarrantyRequest).getBody();
    }

    /**
     * Change the user&#39;s implied warranty
     * Use this resource to modify the implied warranty details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-edytowac-informacje-o-warunkach-reklamacji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-update-implied-warranty-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>422</b> - Unprocessable Entity
     * @param impliedWarrantyId The ID of the implied warranty. (required)
     * @param impliedWarrantyRequest Implied warranty (required)
     * @return ResponseEntity&lt;ImpliedWarrantyResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<ImpliedWarrantyResponse> updateAfterSalesServiceImpliedWarrantyUsingPUTWithHttpInfo(String impliedWarrantyId, ImpliedWarrantyRequest impliedWarrantyRequest) throws RestClientException {
        Object localVarPostBody = impliedWarrantyRequest;
        
        // verify the required parameter 'impliedWarrantyId' is set
        if (impliedWarrantyId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'impliedWarrantyId' when calling updateAfterSalesServiceImpliedWarrantyUsingPUT");
        }
        
        // verify the required parameter 'impliedWarrantyRequest' is set
        if (impliedWarrantyRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'impliedWarrantyRequest' when calling updateAfterSalesServiceImpliedWarrantyUsingPUT");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("impliedWarrantyId", impliedWarrantyId);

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

        ParameterizedTypeReference<ImpliedWarrantyResponse> localReturnType = new ParameterizedTypeReference<ImpliedWarrantyResponse>() {};
        return apiClient.invokeAPI("/after-sales-service-conditions/implied-warranties/{impliedWarrantyId}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Change the user&#39;s return policy
     * Use this resource to modify the return policy details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-edytowac-informacje-o-warunkach-zwrotu\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-update-return-policy-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>422</b> - Unprocessable Entity
     * @param returnPolicyId The ID of the return policy. (required)
     * @param returnPolicyRequest Return Policy (required)
     * @return ReturnPolicyResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ReturnPolicyResponse updateAfterSalesServiceReturnPolicyUsingPUT(String returnPolicyId, ReturnPolicyRequest returnPolicyRequest) throws RestClientException {
        return updateAfterSalesServiceReturnPolicyUsingPUTWithHttpInfo(returnPolicyId, returnPolicyRequest).getBody();
    }

    /**
     * Change the user&#39;s return policy
     * Use this resource to modify the return policy details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-edytowac-informacje-o-warunkach-zwrotu\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-update-return-policy-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>422</b> - Unprocessable Entity
     * @param returnPolicyId The ID of the return policy. (required)
     * @param returnPolicyRequest Return Policy (required)
     * @return ResponseEntity&lt;ReturnPolicyResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<ReturnPolicyResponse> updateAfterSalesServiceReturnPolicyUsingPUTWithHttpInfo(String returnPolicyId, ReturnPolicyRequest returnPolicyRequest) throws RestClientException {
        Object localVarPostBody = returnPolicyRequest;
        
        // verify the required parameter 'returnPolicyId' is set
        if (returnPolicyId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'returnPolicyId' when calling updateAfterSalesServiceReturnPolicyUsingPUT");
        }
        
        // verify the required parameter 'returnPolicyRequest' is set
        if (returnPolicyRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'returnPolicyRequest' when calling updateAfterSalesServiceReturnPolicyUsingPUT");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("returnPolicyId", returnPolicyId);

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

        ParameterizedTypeReference<ReturnPolicyResponse> localReturnType = new ParameterizedTypeReference<ReturnPolicyResponse>() {};
        return apiClient.invokeAPI("/after-sales-service-conditions/return-policies/{returnPolicyId}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Change the user&#39;s warranty
     * Use this resource to modify the warranty details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-edytowac-informacje-o-gwarancjach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-update-warranty-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>422</b> - Unprocessable Entity
     * @param warrantyId The ID of the warranty. (required)
     * @param warrantyRequest Warranty (required)
     * @return WarrantyResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public WarrantyResponse updateAfterSalesServiceWarrantyUsingPUT(String warrantyId, WarrantyRequest warrantyRequest) throws RestClientException {
        return updateAfterSalesServiceWarrantyUsingPUTWithHttpInfo(warrantyId, warrantyRequest).getBody();
    }

    /**
     * Change the user&#39;s warranty
     * Use this resource to modify the warranty details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-edytowac-informacje-o-gwarancjach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-update-warranty-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>422</b> - Unprocessable Entity
     * @param warrantyId The ID of the warranty. (required)
     * @param warrantyRequest Warranty (required)
     * @return ResponseEntity&lt;WarrantyResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<WarrantyResponse> updateAfterSalesServiceWarrantyUsingPUTWithHttpInfo(String warrantyId, WarrantyRequest warrantyRequest) throws RestClientException {
        Object localVarPostBody = warrantyRequest;
        
        // verify the required parameter 'warrantyId' is set
        if (warrantyId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'warrantyId' when calling updateAfterSalesServiceWarrantyUsingPUT");
        }
        
        // verify the required parameter 'warrantyRequest' is set
        if (warrantyRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'warrantyRequest' when calling updateAfterSalesServiceWarrantyUsingPUT");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("warrantyId", warrantyId);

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

        ParameterizedTypeReference<WarrantyResponse> localReturnType = new ParameterizedTypeReference<WarrantyResponse>() {};
        return apiClient.invokeAPI("/after-sales-service-conditions/warranties/{warrantyId}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Upload an warranty attachment
     * Upload an after sale services attachment. This operation should be used after creating an offer attachment with *POST /sale/offer-attachments* **Important!** You can find the URL address to upload the file to our server in the *Location* response header of *POST /after-sales-service-conditions/attachments*. The URL is unique and one-time. As its format may change in time, you should always use the address from the header. Do not compose the address on your own. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-dodac-zalacznik-do-informacji-o-gwarancjach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-add-attachment-to-warranty-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - File uploaded correctly.
     * <p><b>400</b> - Syntactically incorrect request.
     * <p><b>401</b> - Invalid or missing bearer token.
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not found.
     * <p><b>413</b> - Payload too large.
     * <p><b>422</b> - Invalid file content.
     * @param attachmentId The ID of the attachment. (required)
     * @param body  (optional)
     * @return AfterSalesServicesAttachment
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public AfterSalesServicesAttachment uploadAfterSalesServiceConditionsAttachmentUsingPUT(String attachmentId, File body) throws RestClientException {
        return uploadAfterSalesServiceConditionsAttachmentUsingPUTWithHttpInfo(attachmentId, body).getBody();
    }

    /**
     * Upload an warranty attachment
     * Upload an after sale services attachment. This operation should be used after creating an offer attachment with *POST /sale/offer-attachments* **Important!** You can find the URL address to upload the file to our server in the *Location* response header of *POST /after-sales-service-conditions/attachments*. The URL is unique and one-time. As its format may change in time, you should always use the address from the header. Do not compose the address on your own. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-dodac-zalacznik-do-informacji-o-gwarancjach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-add-attachment-to-warranty-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - File uploaded correctly.
     * <p><b>400</b> - Syntactically incorrect request.
     * <p><b>401</b> - Invalid or missing bearer token.
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not found.
     * <p><b>413</b> - Payload too large.
     * <p><b>422</b> - Invalid file content.
     * @param attachmentId The ID of the attachment. (required)
     * @param body  (optional)
     * @return ResponseEntity&lt;AfterSalesServicesAttachment&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<AfterSalesServicesAttachment> uploadAfterSalesServiceConditionsAttachmentUsingPUTWithHttpInfo(String attachmentId, File body) throws RestClientException {
        Object localVarPostBody = body;
        
        // verify the required parameter 'attachmentId' is set
        if (attachmentId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'attachmentId' when calling uploadAfterSalesServiceConditionsAttachmentUsingPUT");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("attachmentId", attachmentId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/pdf"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<AfterSalesServicesAttachment> localReturnType = new ParameterizedTypeReference<AfterSalesServicesAttachment>() {};
        return apiClient.invokeAPI("/after-sales-service-conditions/attachments/{attachmentId}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
