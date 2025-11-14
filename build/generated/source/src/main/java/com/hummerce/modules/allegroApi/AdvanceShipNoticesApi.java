package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.AdvanceShipNotice;
import com.hummerce.modules.allegroApi.model.AdvanceShipNoticeList;
import com.hummerce.modules.allegroApi.model.AdvanceShipNoticeResponse;
import com.hummerce.modules.allegroApi.model.AdvanceShipNoticeStatus;
import com.hummerce.modules.allegroApi.model.CreateAdvanceShipNoticeRequest;
import com.hummerce.modules.allegroApi.model.CreateAdvanceShipNoticeResponse;
import com.hummerce.modules.allegroApi.model.ErrorsHolder;
import java.io.File;
import com.hummerce.modules.allegroApi.model.ReceivingState;
import com.hummerce.modules.allegroApi.model.SubmitCommand;
import java.util.UUID;
import com.hummerce.modules.allegroApi.model.UpdateSubmittedAdvanceShipNoticeRequest;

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
public class AdvanceShipNoticesApi {
    private ApiClient apiClient;

    public AdvanceShipNoticesApi() {
        this(new ApiClient());
    }

    public AdvanceShipNoticesApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Cancel Advance Ship Notice
     * Use this resource to cancel an Advance Ship Notice in IN_TRANSIT status. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#anuluj-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#cancel-advance-ship-notice\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Advance Ship Notice was cancelled.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>422</b> - ASN cannot be cancelled - it is not in IN_TRANSIT status.
     * @param id An identifier of the Advance Ship Notice to cancel. (required)
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public void cancelAdvanceShipNotice(UUID id) throws RestClientException {
        cancelAdvanceShipNoticeWithHttpInfo(id);
    }

    /**
     * Cancel Advance Ship Notice
     * Use this resource to cancel an Advance Ship Notice in IN_TRANSIT status. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#anuluj-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#cancel-advance-ship-notice\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Advance Ship Notice was cancelled.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>422</b> - ASN cannot be cancelled - it is not in IN_TRANSIT status.
     * @param id An identifier of the Advance Ship Notice to cancel. (required)
     * @return ResponseEntity&lt;Void&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Void> cancelAdvanceShipNoticeWithHttpInfo(UUID id) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'id' when calling cancelAdvanceShipNotice");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("id", id);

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
        return apiClient.invokeAPI("/fulfillment/advance-ship-notices/{id}/cancel", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Create an Advance Ship Notice
     * Use this resource to create an Advance Ship Notice. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#utworz-draft-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#create-a-draft-of-the-advance-ship-notice\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Advance Ship Notice created.
     * <p><b>400</b> - Invalid request body.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Advance Ship Notice cannot be created due to improper input data.
     * @param createAdvanceShipNoticeRequest  (required)
     * @return CreateAdvanceShipNoticeResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public CreateAdvanceShipNoticeResponse createAdvanceShipNotice(CreateAdvanceShipNoticeRequest createAdvanceShipNoticeRequest) throws RestClientException {
        return createAdvanceShipNoticeWithHttpInfo(createAdvanceShipNoticeRequest).getBody();
    }

    /**
     * Create an Advance Ship Notice
     * Use this resource to create an Advance Ship Notice. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#utworz-draft-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#create-a-draft-of-the-advance-ship-notice\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Advance Ship Notice created.
     * <p><b>400</b> - Invalid request body.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Advance Ship Notice cannot be created due to improper input data.
     * @param createAdvanceShipNoticeRequest  (required)
     * @return ResponseEntity&lt;CreateAdvanceShipNoticeResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<CreateAdvanceShipNoticeResponse> createAdvanceShipNoticeWithHttpInfo(CreateAdvanceShipNoticeRequest createAdvanceShipNoticeRequest) throws RestClientException {
        Object localVarPostBody = createAdvanceShipNoticeRequest;
        
        // verify the required parameter 'createAdvanceShipNoticeRequest' is set
        if (createAdvanceShipNoticeRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'createAdvanceShipNoticeRequest' when calling createAdvanceShipNotice");
        }
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json", "application/json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/vnd.allegro.public.v1+json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<CreateAdvanceShipNoticeResponse> localReturnType = new ParameterizedTypeReference<CreateAdvanceShipNoticeResponse>() {};
        return apiClient.invokeAPI("/fulfillment/advance-ship-notices", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Delete Advance Ship Notice
     * Use this resource to delete an Advance Ship Notice. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#jak-usunac-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#how-to-delete-advance-ship-notice\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>204</b> - Advance Ship Notice was deleted.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>422</b> - ASN cannot be deleted - it is not in DRAFT status.
     * @param id An identifier of the Advance Ship Notice to delete. (required)
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public void deleteAdvanceShipNotice(UUID id) throws RestClientException {
        deleteAdvanceShipNoticeWithHttpInfo(id);
    }

    /**
     * Delete Advance Ship Notice
     * Use this resource to delete an Advance Ship Notice. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#jak-usunac-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#how-to-delete-advance-ship-notice\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>204</b> - Advance Ship Notice was deleted.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>422</b> - ASN cannot be deleted - it is not in DRAFT status.
     * @param id An identifier of the Advance Ship Notice to delete. (required)
     * @return ResponseEntity&lt;Void&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Void> deleteAdvanceShipNoticeWithHttpInfo(UUID id) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'id' when calling deleteAdvanceShipNotice");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("id", id);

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
        return apiClient.invokeAPI("/fulfillment/advance-ship-notices/{id}", HttpMethod.DELETE, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get single Advance Ship Notice
     * Use this resource to get an Advance Ship Notice. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#jak-przegladac-utworzone-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#how-to-get-created-advance-ship-notices\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns single Advance Ship Notice.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param id The identifier of returned Advance Ship Notice. (required)
     * @return AdvanceShipNoticeResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public AdvanceShipNoticeResponse getAdvanceShipNotice(UUID id) throws RestClientException {
        return getAdvanceShipNoticeWithHttpInfo(id).getBody();
    }

    /**
     * Get single Advance Ship Notice
     * Use this resource to get an Advance Ship Notice. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#jak-przegladac-utworzone-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#how-to-get-created-advance-ship-notices\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns single Advance Ship Notice.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param id The identifier of returned Advance Ship Notice. (required)
     * @return ResponseEntity&lt;AdvanceShipNoticeResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<AdvanceShipNoticeResponse> getAdvanceShipNoticeWithHttpInfo(UUID id) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'id' when calling getAdvanceShipNotice");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("id", id);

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

        ParameterizedTypeReference<AdvanceShipNoticeResponse> localReturnType = new ParameterizedTypeReference<AdvanceShipNoticeResponse>() {};
        return apiClient.invokeAPI("/fulfillment/advance-ship-notices/{id}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get labels for Advance Ship Notice
     * Use this resource to get labels for Advance Ship Notice after being created with \&quot;create labels command\&quot;. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#wygeneruj-oznaczenia-na-kartony\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#create-labels-for-boxes\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns PDF or ZPL file with labels.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param id An identifier of the Advance Ship Notice. (required)
     * @param accept Content-type of generated labels. (required)
     * @return File
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public File getAdvanceShipNoticeLabels(UUID id, String accept) throws RestClientException {
        return getAdvanceShipNoticeLabelsWithHttpInfo(id, accept).getBody();
    }

    /**
     * Get labels for Advance Ship Notice
     * Use this resource to get labels for Advance Ship Notice after being created with \&quot;create labels command\&quot;. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#wygeneruj-oznaczenia-na-kartony\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#create-labels-for-boxes\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns PDF or ZPL file with labels.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param id An identifier of the Advance Ship Notice. (required)
     * @param accept Content-type of generated labels. (required)
     * @return ResponseEntity&lt;File&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<File> getAdvanceShipNoticeLabelsWithHttpInfo(UUID id, String accept) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'id' when calling getAdvanceShipNoticeLabels");
        }
        
        // verify the required parameter 'accept' is set
        if (accept == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'accept' when calling getAdvanceShipNoticeLabels");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("id", id);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        if (accept != null)
        localVarHeaderParams.add("accept", apiClient.parameterToString(accept));

        final String[] localVarAccepts = { 
            "application/pdf", "x-application/zpl"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<File> localReturnType = new ParameterizedTypeReference<File>() {};
        return apiClient.invokeAPI("/fulfillment/advance-ship-notices/{id}/labels", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Check current state and details of Advance Ship Notice receiving
     * Use this resource to check the state of Advance Ship Notice receiving in Fulfillment Center in real time. The response contains a receiving progress and information about particular items - their quantities and conditions. While the Advance Ship Notice is in UNPACKING state, report is updated dynamically, which might result in different responses even at short time intervals. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#sprawdz-postep-odbioru-awizo-przez-magazyn\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#check-current-state-and-details-of-advance-ship-notice-receiving\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns the state of Advance Ship Notice receiving in Fulfillment Center
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found (ASN doesn&#39;t exist or is in state DRAFT or IN_TRANSIT)
     * @param id An identifier of advance ship notice. (required)
     * @return ReceivingState
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ReceivingState getAdvanceShipNoticeReceivingState(UUID id) throws RestClientException {
        return getAdvanceShipNoticeReceivingStateWithHttpInfo(id).getBody();
    }

    /**
     * Check current state and details of Advance Ship Notice receiving
     * Use this resource to check the state of Advance Ship Notice receiving in Fulfillment Center in real time. The response contains a receiving progress and information about particular items - their quantities and conditions. While the Advance Ship Notice is in UNPACKING state, report is updated dynamically, which might result in different responses even at short time intervals. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#sprawdz-postep-odbioru-awizo-przez-magazyn\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#check-current-state-and-details-of-advance-ship-notice-receiving\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns the state of Advance Ship Notice receiving in Fulfillment Center
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found (ASN doesn&#39;t exist or is in state DRAFT or IN_TRANSIT)
     * @param id An identifier of advance ship notice. (required)
     * @return ResponseEntity&lt;ReceivingState&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<ReceivingState> getAdvanceShipNoticeReceivingStateWithHttpInfo(UUID id) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'id' when calling getAdvanceShipNoticeReceivingState");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("id", id);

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

        ParameterizedTypeReference<ReceivingState> localReturnType = new ParameterizedTypeReference<ReceivingState>() {};
        return apiClient.invokeAPI("/fulfillment/advance-ship-notices/{id}/receiving-state", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get list of Advance Ship Notices
     * Use this resource to get a list of Advance Ship Notices. The list is ordered by **createdAt** property. Default **offset** is 0, default **limit** is 50. A list can be filtered by statuses. Multiple status query parameters are allowed. In such cases, filters are joined with **OR** logical operator. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#jak-przegladac-utworzone-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#how-to-get-created-advance-ship-notices\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns list of Advance Ship Notices that belong to a seller.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Invalid request parameters.
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @param limit Maximum number of elements in response. (optional, default to 50)
     * @param status A status of the Advance Ship Notices in the response. (optional)
     * @return AdvanceShipNoticeList
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public AdvanceShipNoticeList getAdvanceShipNotices(Integer offset, Integer limit, List<AdvanceShipNoticeStatus> status) throws RestClientException {
        return getAdvanceShipNoticesWithHttpInfo(offset, limit, status).getBody();
    }

    /**
     * Get list of Advance Ship Notices
     * Use this resource to get a list of Advance Ship Notices. The list is ordered by **createdAt** property. Default **offset** is 0, default **limit** is 50. A list can be filtered by statuses. Multiple status query parameters are allowed. In such cases, filters are joined with **OR** logical operator. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#jak-przegladac-utworzone-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#how-to-get-created-advance-ship-notices\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns list of Advance Ship Notices that belong to a seller.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Invalid request parameters.
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @param limit Maximum number of elements in response. (optional, default to 50)
     * @param status A status of the Advance Ship Notices in the response. (optional)
     * @return ResponseEntity&lt;AdvanceShipNoticeList&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<AdvanceShipNoticeList> getAdvanceShipNoticesWithHttpInfo(Integer offset, Integer limit, List<AdvanceShipNoticeStatus> status) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(ApiClient.CollectionFormat.valueOf("multi".toUpperCase(Locale.ROOT)), "status", status));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json", "application/json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<AdvanceShipNoticeList> localReturnType = new ParameterizedTypeReference<AdvanceShipNoticeList>() {};
        return apiClient.invokeAPI("/fulfillment/advance-ship-notices", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get submit status
     * Use this resource to get submit status of the Advance Ship Notice. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#zakoncz-edycje-i-wyslij-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#finish-editing-and-submit-the-advance-ship-notice\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns command output with status and possible errors.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Invalid request parameters.
     * @param commandId An identifier of the command. (required)
     * @return SubmitCommand
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public SubmitCommand getSubmitCommand(UUID commandId) throws RestClientException {
        return getSubmitCommandWithHttpInfo(commandId).getBody();
    }

    /**
     * Get submit status
     * Use this resource to get submit status of the Advance Ship Notice. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#zakoncz-edycje-i-wyslij-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#finish-editing-and-submit-the-advance-ship-notice\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns command output with status and possible errors.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Invalid request parameters.
     * @param commandId An identifier of the command. (required)
     * @return ResponseEntity&lt;SubmitCommand&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<SubmitCommand> getSubmitCommandWithHttpInfo(UUID commandId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'commandId' is set
        if (commandId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'commandId' when calling getSubmitCommand");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("command-id", commandId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json", "application/json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<SubmitCommand> localReturnType = new ParameterizedTypeReference<SubmitCommand>() {};
        return apiClient.invokeAPI("/fulfillment/submit-commands/{command-id}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Submit the Advance Ship Notice
     * Use this resource to submit the Advance Ship Notice. After this operation, updates of the Advance Ship Notice are limited to selected properties only. See &lt;a href&#x3D;\&quot;../../documentation#operation/updateSubmittedAdvanceShipNotice\&quot;&gt;PUT /fulfillment/advance-ship-notices/{id}/submitted&lt;/a&gt;. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#zakoncz-edycje-i-wyslij-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#finish-editing-and-submit-the-advance-ship-notice\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Returns command output with status and possible errors. The command could fail with following error codes:   * ASN_NOT_FOUND - Cannot find ASN with id given in command input.   * COMMAND_FORBIDDEN - Requester has no access to run commands on given ASN.   * INVALID_ASN_STATE - Such command cannot be run on current ASN state e.g. ASN has no shipping information.   * COMMAND_FAILED - Any other error.
     * <p><b>401</b> - Unauthorized
     * <p><b>422</b> - Invalid request parameters.
     * @param commandId The identifier of the command. (required)
     * @param submitCommand  (required)
     * @return SubmitCommand
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public SubmitCommand submitCommand(UUID commandId, SubmitCommand submitCommand) throws RestClientException {
        return submitCommandWithHttpInfo(commandId, submitCommand).getBody();
    }

    /**
     * Submit the Advance Ship Notice
     * Use this resource to submit the Advance Ship Notice. After this operation, updates of the Advance Ship Notice are limited to selected properties only. See &lt;a href&#x3D;\&quot;../../documentation#operation/updateSubmittedAdvanceShipNotice\&quot;&gt;PUT /fulfillment/advance-ship-notices/{id}/submitted&lt;/a&gt;. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#zakoncz-edycje-i-wyslij-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#finish-editing-and-submit-the-advance-ship-notice\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Returns command output with status and possible errors. The command could fail with following error codes:   * ASN_NOT_FOUND - Cannot find ASN with id given in command input.   * COMMAND_FORBIDDEN - Requester has no access to run commands on given ASN.   * INVALID_ASN_STATE - Such command cannot be run on current ASN state e.g. ASN has no shipping information.   * COMMAND_FAILED - Any other error.
     * <p><b>401</b> - Unauthorized
     * <p><b>422</b> - Invalid request parameters.
     * @param commandId The identifier of the command. (required)
     * @param submitCommand  (required)
     * @return ResponseEntity&lt;SubmitCommand&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<SubmitCommand> submitCommandWithHttpInfo(UUID commandId, SubmitCommand submitCommand) throws RestClientException {
        Object localVarPostBody = submitCommand;
        
        // verify the required parameter 'commandId' is set
        if (commandId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'commandId' when calling submitCommand");
        }
        
        // verify the required parameter 'submitCommand' is set
        if (submitCommand == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'submitCommand' when calling submitCommand");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("command-id", commandId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json", "application/json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/vnd.allegro.public.v1+json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<SubmitCommand> localReturnType = new ParameterizedTypeReference<SubmitCommand>() {};
        return apiClient.invokeAPI("/fulfillment/submit-commands/{command-id}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Update Advance Ship Notice
     * Use this resource to update an Advance Ship Notice. Any content property update will clear labels property. Use Create labels command to create new labels for provided content. If a client wants to update read-only property, an error is returned (only in cases when sent value will be different than actual on the server). Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#uzupelnij-dane-o-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../one-fulfillment-by-allegro-4R9dXyMPlc9#complete-the-data-of-advance-ship-notice\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Advance Ship Notice updated
     * <p><b>400</b> - If-match header missing
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>412</b> - Concurrent modification of ASN
     * <p><b>422</b> - ASN is invalid or attempting to update read-only property
     * @param id An identifier of Advance Ship Notice. (required)
     * @param ifMatch A current version of Advance Ship Notice (e.g. from etag header obtained via get). (required)
     * @param advanceShipNotice  (required)
     * @return AdvanceShipNoticeResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public AdvanceShipNoticeResponse updateAdvanceShipNotice(UUID id, String ifMatch, AdvanceShipNotice advanceShipNotice) throws RestClientException {
        return updateAdvanceShipNoticeWithHttpInfo(id, ifMatch, advanceShipNotice).getBody();
    }

    /**
     * Update Advance Ship Notice
     * Use this resource to update an Advance Ship Notice. Any content property update will clear labels property. Use Create labels command to create new labels for provided content. If a client wants to update read-only property, an error is returned (only in cases when sent value will be different than actual on the server). Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#uzupelnij-dane-o-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../one-fulfillment-by-allegro-4R9dXyMPlc9#complete-the-data-of-advance-ship-notice\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Advance Ship Notice updated
     * <p><b>400</b> - If-match header missing
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>412</b> - Concurrent modification of ASN
     * <p><b>422</b> - ASN is invalid or attempting to update read-only property
     * @param id An identifier of Advance Ship Notice. (required)
     * @param ifMatch A current version of Advance Ship Notice (e.g. from etag header obtained via get). (required)
     * @param advanceShipNotice  (required)
     * @return ResponseEntity&lt;AdvanceShipNoticeResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<AdvanceShipNoticeResponse> updateAdvanceShipNoticeWithHttpInfo(UUID id, String ifMatch, AdvanceShipNotice advanceShipNotice) throws RestClientException {
        Object localVarPostBody = advanceShipNotice;
        
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'id' when calling updateAdvanceShipNotice");
        }
        
        // verify the required parameter 'ifMatch' is set
        if (ifMatch == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'ifMatch' when calling updateAdvanceShipNotice");
        }
        
        // verify the required parameter 'advanceShipNotice' is set
        if (advanceShipNotice == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'advanceShipNotice' when calling updateAdvanceShipNotice");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("id", id);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        if (ifMatch != null)
        localVarHeaderParams.add("if-match", apiClient.parameterToString(ifMatch));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json", "application/json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/vnd.allegro.public.v1+json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<AdvanceShipNoticeResponse> localReturnType = new ParameterizedTypeReference<AdvanceShipNoticeResponse>() {};
        return apiClient.invokeAPI("/fulfillment/advance-ship-notices/{id}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Update submitted Advance Ship Notice
     * Use this resource to update already submitted Advance Ship Notice. Update is allowed only when Advance Ship Notice is in \&quot;IN_TRANSIT\&quot; status. Handling unit&#39;s amount property update clears labels property. Use Create labels command to create new labels for provided content. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#edytuj-zakonczone-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#edit-advance-ship-notice\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Advance Ship Notice updated
     * <p><b>400</b> - If-match header missing
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>412</b> - Concurrent modification of ASN
     * <p><b>422</b> - Validation error
     * @param id An identifier of Advance Ship Notice. (required)
     * @param ifMatch A current version of Advance Ship Notice (e.g. from etag header obtained via get). (required)
     * @param updateSubmittedAdvanceShipNoticeRequest  (required)
     * @return AdvanceShipNoticeResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public AdvanceShipNoticeResponse updateSubmittedAdvanceShipNotice(UUID id, String ifMatch, UpdateSubmittedAdvanceShipNoticeRequest updateSubmittedAdvanceShipNoticeRequest) throws RestClientException {
        return updateSubmittedAdvanceShipNoticeWithHttpInfo(id, ifMatch, updateSubmittedAdvanceShipNoticeRequest).getBody();
    }

    /**
     * Update submitted Advance Ship Notice
     * Use this resource to update already submitted Advance Ship Notice. Update is allowed only when Advance Ship Notice is in \&quot;IN_TRANSIT\&quot; status. Handling unit&#39;s amount property update clears labels property. Use Create labels command to create new labels for provided content. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#edytuj-zakonczone-awizo\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#edit-advance-ship-notice\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Advance Ship Notice updated
     * <p><b>400</b> - If-match header missing
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>412</b> - Concurrent modification of ASN
     * <p><b>422</b> - Validation error
     * @param id An identifier of Advance Ship Notice. (required)
     * @param ifMatch A current version of Advance Ship Notice (e.g. from etag header obtained via get). (required)
     * @param updateSubmittedAdvanceShipNoticeRequest  (required)
     * @return ResponseEntity&lt;AdvanceShipNoticeResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<AdvanceShipNoticeResponse> updateSubmittedAdvanceShipNoticeWithHttpInfo(UUID id, String ifMatch, UpdateSubmittedAdvanceShipNoticeRequest updateSubmittedAdvanceShipNoticeRequest) throws RestClientException {
        Object localVarPostBody = updateSubmittedAdvanceShipNoticeRequest;
        
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'id' when calling updateSubmittedAdvanceShipNotice");
        }
        
        // verify the required parameter 'ifMatch' is set
        if (ifMatch == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'ifMatch' when calling updateSubmittedAdvanceShipNotice");
        }
        
        // verify the required parameter 'updateSubmittedAdvanceShipNoticeRequest' is set
        if (updateSubmittedAdvanceShipNoticeRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'updateSubmittedAdvanceShipNoticeRequest' when calling updateSubmittedAdvanceShipNotice");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("id", id);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        if (ifMatch != null)
        localVarHeaderParams.add("if-match", apiClient.parameterToString(ifMatch));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json", "application/json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/vnd.allegro.public.v1+json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<AdvanceShipNoticeResponse> localReturnType = new ParameterizedTypeReference<AdvanceShipNoticeResponse>() {};
        return apiClient.invokeAPI("/fulfillment/advance-ship-notices/{id}/submitted", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
