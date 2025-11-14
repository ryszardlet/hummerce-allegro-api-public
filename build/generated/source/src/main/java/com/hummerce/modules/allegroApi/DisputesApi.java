package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.AttachmentDeclaration;
import com.hummerce.modules.allegroApi.model.Dispute;
import com.hummerce.modules.allegroApi.model.DisputeAttachmentId;
import com.hummerce.modules.allegroApi.model.DisputeListResponse;
import com.hummerce.modules.allegroApi.model.DisputeMessage;
import com.hummerce.modules.allegroApi.model.DisputeMessageList;
import java.io.File;
import com.hummerce.modules.allegroApi.model.MessageRequest;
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
public class DisputesApi {
    private ApiClient apiClient;

    public DisputesApi() {
        this(new ApiClient());
    }

    public DisputesApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Add a message to a dispute
     * Use this resource to post a message in certain dispute. At least one of fields: &#39;text&#39;, &#39;attachment&#39; has to be present. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#nowa-wiadomosc-w-dyskusji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#add-a-new-message-in-the-discussion\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - CREATED
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>409</b> - Dispute is in a state that forbids adding new messages
     * <p><b>422</b> - Unprocessable Entity
     * @param disputeId Dispute identifier. (required)
     * @param messageRequest Message request (required)
     * @return DisputeMessage
     * @throws RestClientException if an error occurs while attempting to invoke the API
     * @deprecated
     */
    @Deprecated
    public DisputeMessage addMessageToDisputeUsingPOST(UUID disputeId, MessageRequest messageRequest) throws RestClientException {
        return addMessageToDisputeUsingPOSTWithHttpInfo(disputeId, messageRequest).getBody();
    }

    /**
     * Add a message to a dispute
     * Use this resource to post a message in certain dispute. At least one of fields: &#39;text&#39;, &#39;attachment&#39; has to be present. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#nowa-wiadomosc-w-dyskusji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#add-a-new-message-in-the-discussion\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - CREATED
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>409</b> - Dispute is in a state that forbids adding new messages
     * <p><b>422</b> - Unprocessable Entity
     * @param disputeId Dispute identifier. (required)
     * @param messageRequest Message request (required)
     * @return ResponseEntity&lt;DisputeMessage&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     * @deprecated
     */
    @Deprecated
    public ResponseEntity<DisputeMessage> addMessageToDisputeUsingPOSTWithHttpInfo(UUID disputeId, MessageRequest messageRequest) throws RestClientException {
        Object localVarPostBody = messageRequest;
        
        // verify the required parameter 'disputeId' is set
        if (disputeId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'disputeId' when calling addMessageToDisputeUsingPOST");
        }
        
        // verify the required parameter 'messageRequest' is set
        if (messageRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'messageRequest' when calling addMessageToDisputeUsingPOST");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("disputeId", disputeId);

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

        ParameterizedTypeReference<DisputeMessage> localReturnType = new ParameterizedTypeReference<DisputeMessage>() {};
        return apiClient.invokeAPI("/sale/disputes/{disputeId}/messages", HttpMethod.POST, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Create an attachment declaration. Use the Post Purchase Issues API instead
     * Use this resource to post an attachment declaration. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#deklaracja-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#attachment-declaration\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - CREATED
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Unprocessable Entity
     * @param attachmentDeclaration A detailed declaration of a file to be uploaded (required)
     * @return DisputeAttachmentId
     * @throws RestClientException if an error occurs while attempting to invoke the API
     * @deprecated
     */
    @Deprecated
    public DisputeAttachmentId createAnAttachmentUsingPOST(AttachmentDeclaration attachmentDeclaration) throws RestClientException {
        return createAnAttachmentUsingPOSTWithHttpInfo(attachmentDeclaration).getBody();
    }

    /**
     * Create an attachment declaration. Use the Post Purchase Issues API instead
     * Use this resource to post an attachment declaration. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#deklaracja-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#attachment-declaration\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - CREATED
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Unprocessable Entity
     * @param attachmentDeclaration A detailed declaration of a file to be uploaded (required)
     * @return ResponseEntity&lt;DisputeAttachmentId&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     * @deprecated
     */
    @Deprecated
    public ResponseEntity<DisputeAttachmentId> createAnAttachmentUsingPOSTWithHttpInfo(AttachmentDeclaration attachmentDeclaration) throws RestClientException {
        Object localVarPostBody = attachmentDeclaration;
        
        // verify the required parameter 'attachmentDeclaration' is set
        if (attachmentDeclaration == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'attachmentDeclaration' when calling createAnAttachmentUsingPOST");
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

        ParameterizedTypeReference<DisputeAttachmentId> localReturnType = new ParameterizedTypeReference<DisputeAttachmentId>() {};
        return apiClient.invokeAPI("/sale/dispute-attachments", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get an attachment
     * Use this resource to get an attachment. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#pobranie-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#attachment-related-to-the-discussion\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param attachmentId Attachment identifier. (required)
     * @return File
     * @throws RestClientException if an error occurs while attempting to invoke the API
     * @deprecated
     */
    @Deprecated
    public File getAttachmentUsingGET(UUID attachmentId) throws RestClientException {
        return getAttachmentUsingGETWithHttpInfo(attachmentId).getBody();
    }

    /**
     * Get an attachment
     * Use this resource to get an attachment. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#pobranie-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#attachment-related-to-the-discussion\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param attachmentId Attachment identifier. (required)
     * @return ResponseEntity&lt;File&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     * @deprecated
     */
    @Deprecated
    public ResponseEntity<File> getAttachmentUsingGETWithHttpInfo(UUID attachmentId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'attachmentId' is set
        if (attachmentId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'attachmentId' when calling getAttachmentUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("attachmentId", attachmentId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "*/*"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<File> localReturnType = new ParameterizedTypeReference<File>() {};
        return apiClient.invokeAPI("/sale/dispute-attachments/{attachmentId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get a single dispute. Use the Post Purchase Issues API instead
     * Use this resource to get a single dispute. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#szczegolowe-informacje-o-dyskusji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#information-about-a-particular-discussion\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param disputeId Dispute identifier. (required)
     * @return Dispute
     * @throws RestClientException if an error occurs while attempting to invoke the API
     * @deprecated
     */
    @Deprecated
    public Dispute getDisputeUsingGET(UUID disputeId) throws RestClientException {
        return getDisputeUsingGETWithHttpInfo(disputeId).getBody();
    }

    /**
     * Get a single dispute. Use the Post Purchase Issues API instead
     * Use this resource to get a single dispute. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#szczegolowe-informacje-o-dyskusji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#information-about-a-particular-discussion\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param disputeId Dispute identifier. (required)
     * @return ResponseEntity&lt;Dispute&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     * @deprecated
     */
    @Deprecated
    public ResponseEntity<Dispute> getDisputeUsingGETWithHttpInfo(UUID disputeId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'disputeId' is set
        if (disputeId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'disputeId' when calling getDisputeUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("disputeId", disputeId);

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

        ParameterizedTypeReference<Dispute> localReturnType = new ParameterizedTypeReference<Dispute>() {};
        return apiClient.invokeAPI("/sale/disputes/{disputeId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the user&#39;s disputes. Use the Post Purchase Issues API instead
     * Use this resource to get the list of your disputes ordered by descending opened date. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#dyskusje-na-koncie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#all-discussions\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - Not Found
     * <p><b>422</b> - Unprocessable Entity
     * @param checkoutFormId Checkout form identifier. (optional)
     * @param limit The maximum number of disputes in a response. (optional, default to 10)
     * @param offset Index of first returned dispute. (optional, default to 0)
     * @param status Filter disputes with given set of statuses. (optional)
     * @return DisputeListResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     * @deprecated
     */
    @Deprecated
    public DisputeListResponse getListOfDisputesUsingGET(UUID checkoutFormId, Integer limit, Integer offset, List<String> status) throws RestClientException {
        return getListOfDisputesUsingGETWithHttpInfo(checkoutFormId, limit, offset, status).getBody();
    }

    /**
     * Get the user&#39;s disputes. Use the Post Purchase Issues API instead
     * Use this resource to get the list of your disputes ordered by descending opened date. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#dyskusje-na-koncie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#all-discussions\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - Not Found
     * <p><b>422</b> - Unprocessable Entity
     * @param checkoutFormId Checkout form identifier. (optional)
     * @param limit The maximum number of disputes in a response. (optional, default to 10)
     * @param offset Index of first returned dispute. (optional, default to 0)
     * @param status Filter disputes with given set of statuses. (optional)
     * @return ResponseEntity&lt;DisputeListResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     * @deprecated
     */
    @Deprecated
    public ResponseEntity<DisputeListResponse> getListOfDisputesUsingGETWithHttpInfo(UUID checkoutFormId, Integer limit, Integer offset, List<String> status) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "checkoutForm.id", checkoutFormId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(ApiClient.CollectionFormat.valueOf("multi".toUpperCase(Locale.ROOT)), "status", status));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<DisputeListResponse> localReturnType = new ParameterizedTypeReference<DisputeListResponse>() {};
        return apiClient.invokeAPI("/sale/disputes", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the messages within a dispute. Use the Post Purchase Issues API instead
     * Use this resource to get the list of messages within dispute. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#wiadomosci-z-dyskusji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#all-messages-within-a-discussion\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param disputeId Dispute identifier. (required)
     * @param limit The maximum number of messages within dispute returned in a response. (optional, default to 10)
     * @param offset Index of first returned message within dispute. (optional, default to 0)
     * @return DisputeMessageList
     * @throws RestClientException if an error occurs while attempting to invoke the API
     * @deprecated
     */
    @Deprecated
    public DisputeMessageList getMessagesFromDisputeUsingGET(UUID disputeId, Integer limit, Integer offset) throws RestClientException {
        return getMessagesFromDisputeUsingGETWithHttpInfo(disputeId, limit, offset).getBody();
    }

    /**
     * Get the messages within a dispute. Use the Post Purchase Issues API instead
     * Use this resource to get the list of messages within dispute. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#wiadomosci-z-dyskusji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#all-messages-within-a-discussion\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param disputeId Dispute identifier. (required)
     * @param limit The maximum number of messages within dispute returned in a response. (optional, default to 10)
     * @param offset Index of first returned message within dispute. (optional, default to 0)
     * @return ResponseEntity&lt;DisputeMessageList&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     * @deprecated
     */
    @Deprecated
    public ResponseEntity<DisputeMessageList> getMessagesFromDisputeUsingGETWithHttpInfo(UUID disputeId, Integer limit, Integer offset) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'disputeId' is set
        if (disputeId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'disputeId' when calling getMessagesFromDisputeUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("disputeId", disputeId);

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

        ParameterizedTypeReference<DisputeMessageList> localReturnType = new ParameterizedTypeReference<DisputeMessageList>() {};
        return apiClient.invokeAPI("/sale/disputes/{disputeId}/messages", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Upload a dispute message attachment. Use the Post Purchase Issues API instead
     * Upload a dispute message attachment. This operation should be used after creating an attachment declaration with *POST /sale/dispute-attachments* **Important!** You can find the URL address to upload the file to our server in the *Location* response header of *POST /sale/dispute-attachments*. The URL is unique and one-time. As its format may change in time, you should always use the address from the header. Do not compose the address on your own. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#dodanie-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#adding-an-attachment\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - File uploaded correctly
     * <p><b>400</b> - Syntactically incorrect request
     * <p><b>401</b> - Invalid or missing bearer token
     * <p><b>413</b> - File is too big
     * <p><b>415</b> - Unsupported media type
     * <p><b>422</b> - Unprocessable Entity
     * @param attachmentId Attachment identifier. (required)
     * @param body  (required)
     * @throws RestClientException if an error occurs while attempting to invoke the API
     * @deprecated
     */
    @Deprecated
    public void uploadDisputeAttachmentUsingPUT(UUID attachmentId, File body) throws RestClientException {
        uploadDisputeAttachmentUsingPUTWithHttpInfo(attachmentId, body);
    }

    /**
     * Upload a dispute message attachment. Use the Post Purchase Issues API instead
     * Upload a dispute message attachment. This operation should be used after creating an attachment declaration with *POST /sale/dispute-attachments* **Important!** You can find the URL address to upload the file to our server in the *Location* response header of *POST /sale/dispute-attachments*. The URL is unique and one-time. As its format may change in time, you should always use the address from the header. Do not compose the address on your own. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#dodanie-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#adding-an-attachment\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - File uploaded correctly
     * <p><b>400</b> - Syntactically incorrect request
     * <p><b>401</b> - Invalid or missing bearer token
     * <p><b>413</b> - File is too big
     * <p><b>415</b> - Unsupported media type
     * <p><b>422</b> - Unprocessable Entity
     * @param attachmentId Attachment identifier. (required)
     * @param body  (required)
     * @return ResponseEntity&lt;Void&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     * @deprecated
     */
    @Deprecated
    public ResponseEntity<Void> uploadDisputeAttachmentUsingPUTWithHttpInfo(UUID attachmentId, File body) throws RestClientException {
        Object localVarPostBody = body;
        
        // verify the required parameter 'attachmentId' is set
        if (attachmentId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'attachmentId' when calling uploadDisputeAttachmentUsingPUT");
        }
        
        // verify the required parameter 'body' is set
        if (body == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'body' when calling uploadDisputeAttachmentUsingPUT");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("attachmentId", attachmentId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = {  };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "image/png", "image/gif", "image/bmp", "image/tiff", "image/jpeg", "application/pdf"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<Void> localReturnType = new ParameterizedTypeReference<Void>() {};
        return apiClient.invokeAPI("/sale/dispute-attachments/{attachmentId}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
