package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.AttachmentDeclaration;
import com.hummerce.modules.allegroApi.model.ClaimStatusChangeRequest;
import com.hummerce.modules.allegroApi.model.DisputeAttachmentId;
import java.io.File;
import com.hummerce.modules.allegroApi.model.MessageRequest;
import com.hummerce.modules.allegroApi.model.PostPurchaseIssue;
import com.hummerce.modules.allegroApi.model.PostPurchaseIssueChatResponse;
import com.hummerce.modules.allegroApi.model.PostPurchaseIssueListResponse;
import com.hummerce.modules.allegroApi.model.PostPurchaseIssueMessage;
import com.hummerce.modules.allegroApi.model.PostPurchaseIssueStatus;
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
public class PostPurchaseIssuesApi {
    private ApiClient apiClient;

    public PostPurchaseIssuesApi() {
        this(new ApiClient());
    }

    public PostPurchaseIssuesApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Add a message to an issue
     * Use this resource to post a message in certain issue. At least one of fields: &#39;text&#39;, &#39;attachment&#39; has to be present. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#nowa-wiadomosc-w-dyskusji-lub-reklamacji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#new-message-in-dispute-or-claim\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Created
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>409</b> - Dispute is in a state that forbids adding new messages
     * <p><b>422</b> - Unprocessable Entity
     * @param issueId Dispute or claim identifier. (required)
     * @param messageRequest Message request (required)
     * @return PostPurchaseIssueMessage
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public PostPurchaseIssueMessage addMessageToIssueUsingPOST(UUID issueId, MessageRequest messageRequest) throws RestClientException {
        return addMessageToIssueUsingPOSTWithHttpInfo(issueId, messageRequest).getBody();
    }

    /**
     * Add a message to an issue
     * Use this resource to post a message in certain issue. At least one of fields: &#39;text&#39;, &#39;attachment&#39; has to be present. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#nowa-wiadomosc-w-dyskusji-lub-reklamacji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#new-message-in-dispute-or-claim\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Created
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>409</b> - Dispute is in a state that forbids adding new messages
     * <p><b>422</b> - Unprocessable Entity
     * @param issueId Dispute or claim identifier. (required)
     * @param messageRequest Message request (required)
     * @return ResponseEntity&lt;PostPurchaseIssueMessage&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<PostPurchaseIssueMessage> addMessageToIssueUsingPOSTWithHttpInfo(UUID issueId, MessageRequest messageRequest) throws RestClientException {
        Object localVarPostBody = messageRequest;
        
        // verify the required parameter 'issueId' is set
        if (issueId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'issueId' when calling addMessageToIssueUsingPOST");
        }
        
        // verify the required parameter 'messageRequest' is set
        if (messageRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'messageRequest' when calling addMessageToIssueUsingPOST");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("issueId", issueId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/vnd.allegro.beta.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/vnd.allegro.beta.v1+json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<PostPurchaseIssueMessage> localReturnType = new ParameterizedTypeReference<PostPurchaseIssueMessage>() {};
        return apiClient.invokeAPI("/sale/issues/{issueId}/message", HttpMethod.POST, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Change status of a claim
     * Change the formal status of a claim, for example accept or reject it. Not a valid operation for disputes. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#zmien-status-reklamacji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#change-claim-status\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Status changed correctly
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param issueId Dispute or claim identifier. (required)
     * @param claimStatusChangeRequest Claim status change (required)
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public void changeStatusOfIssueUsingPOST(UUID issueId, ClaimStatusChangeRequest claimStatusChangeRequest) throws RestClientException {
        changeStatusOfIssueUsingPOSTWithHttpInfo(issueId, claimStatusChangeRequest);
    }

    /**
     * Change status of a claim
     * Change the formal status of a claim, for example accept or reject it. Not a valid operation for disputes. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#zmien-status-reklamacji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#change-claim-status\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Status changed correctly
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param issueId Dispute or claim identifier. (required)
     * @param claimStatusChangeRequest Claim status change (required)
     * @return ResponseEntity&lt;Void&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Void> changeStatusOfIssueUsingPOSTWithHttpInfo(UUID issueId, ClaimStatusChangeRequest claimStatusChangeRequest) throws RestClientException {
        Object localVarPostBody = claimStatusChangeRequest;
        
        // verify the required parameter 'issueId' is set
        if (issueId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'issueId' when calling changeStatusOfIssueUsingPOST");
        }
        
        // verify the required parameter 'claimStatusChangeRequest' is set
        if (claimStatusChangeRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'claimStatusChangeRequest' when calling changeStatusOfIssueUsingPOST");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("issueId", issueId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = {  };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/vnd.allegro.beta.v1+json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<Void> localReturnType = new ParameterizedTypeReference<Void>() {};
        return apiClient.invokeAPI("/sale/issues/{issueId}/status", HttpMethod.POST, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Create an attachment declaration
     * Use this resource to post an attachment declaration. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#deklaracja-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#attachment-declaration\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Created
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Unprocessable Entity
     * @param attachmentDeclaration A detailed declaration of a file to be uploaded (required)
     * @return DisputeAttachmentId
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public DisputeAttachmentId createAnIssueAttachmentUsingPOST(AttachmentDeclaration attachmentDeclaration) throws RestClientException {
        return createAnIssueAttachmentUsingPOSTWithHttpInfo(attachmentDeclaration).getBody();
    }

    /**
     * Create an attachment declaration
     * Use this resource to post an attachment declaration. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#deklaracja-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#attachment-declaration\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Created
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Unprocessable Entity
     * @param attachmentDeclaration A detailed declaration of a file to be uploaded (required)
     * @return ResponseEntity&lt;DisputeAttachmentId&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<DisputeAttachmentId> createAnIssueAttachmentUsingPOSTWithHttpInfo(AttachmentDeclaration attachmentDeclaration) throws RestClientException {
        Object localVarPostBody = attachmentDeclaration;
        
        // verify the required parameter 'attachmentDeclaration' is set
        if (attachmentDeclaration == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'attachmentDeclaration' when calling createAnIssueAttachmentUsingPOST");
        }
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/vnd.allegro.beta.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/vnd.allegro.beta.v1+json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<DisputeAttachmentId> localReturnType = new ParameterizedTypeReference<DisputeAttachmentId>() {};
        return apiClient.invokeAPI("/sale/issues/attachments", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the messages and state claim changes within a post purchase issue
     * Use this resource to get the list of messages and state changes within a dispute or claim. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#wiadomosci-z-dyskusji-i-reklamacji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#disputes-and-claims-messages\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param issueId Dispute or claim identifier. (required)
     * @param limit The maximum number of messages within issue returned in a response. (optional, default to 10)
     * @param offset Index of first returned message within issue. (optional, default to 0)
     * @return PostPurchaseIssueChatResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public PostPurchaseIssueChatResponse getChatFromIssueUsingGET(UUID issueId, Integer limit, Integer offset) throws RestClientException {
        return getChatFromIssueUsingGETWithHttpInfo(issueId, limit, offset).getBody();
    }

    /**
     * Get the messages and state claim changes within a post purchase issue
     * Use this resource to get the list of messages and state changes within a dispute or claim. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#wiadomosci-z-dyskusji-i-reklamacji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#disputes-and-claims-messages\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param issueId Dispute or claim identifier. (required)
     * @param limit The maximum number of messages within issue returned in a response. (optional, default to 10)
     * @param offset Index of first returned message within issue. (optional, default to 0)
     * @return ResponseEntity&lt;PostPurchaseIssueChatResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<PostPurchaseIssueChatResponse> getChatFromIssueUsingGETWithHttpInfo(UUID issueId, Integer limit, Integer offset) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'issueId' is set
        if (issueId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'issueId' when calling getChatFromIssueUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("issueId", issueId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.beta.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<PostPurchaseIssueChatResponse> localReturnType = new ParameterizedTypeReference<PostPurchaseIssueChatResponse>() {};
        return apiClient.invokeAPI("/sale/issues/{issueId}/chat", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get an attachment
     * Use this resource to get an attachment. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#pobranie-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#attachment-related-to-dispute-claim\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param attachmentId Attachment identifier. (required)
     * @return File
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public File getIssueAttachmentUsingGET(UUID attachmentId) throws RestClientException {
        return getIssueAttachmentUsingGETWithHttpInfo(attachmentId).getBody();
    }

    /**
     * Get an attachment
     * Use this resource to get an attachment. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#pobranie-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#attachment-related-to-dispute-claim\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param attachmentId Attachment identifier. (required)
     * @return ResponseEntity&lt;File&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<File> getIssueAttachmentUsingGETWithHttpInfo(UUID attachmentId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'attachmentId' is set
        if (attachmentId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'attachmentId' when calling getIssueAttachmentUsingGET");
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
        return apiClient.invokeAPI("/sale/issues/attachments/{attachmentId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get a single dispute or claim
     * Use this resource to get a single dispute or claim. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#szczegolowe-informacje-o-dyskusji-reklamacji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#detailed-information-about-the-dispute-claim\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param issueId Dispute or claim identifier. (required)
     * @return PostPurchaseIssue
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public PostPurchaseIssue getIssueUsingGET(UUID issueId) throws RestClientException {
        return getIssueUsingGETWithHttpInfo(issueId).getBody();
    }

    /**
     * Get a single dispute or claim
     * Use this resource to get a single dispute or claim. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#szczegolowe-informacje-o-dyskusji-reklamacji\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#detailed-information-about-the-dispute-claim\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param issueId Dispute or claim identifier. (required)
     * @return ResponseEntity&lt;PostPurchaseIssue&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<PostPurchaseIssue> getIssueUsingGETWithHttpInfo(UUID issueId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'issueId' is set
        if (issueId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'issueId' when calling getIssueUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("issueId", issueId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/vnd.allegro.beta.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<PostPurchaseIssue> localReturnType = new ParameterizedTypeReference<PostPurchaseIssue>() {};
        return apiClient.invokeAPI("/sale/issues/{issueId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the user&#39;s post purchase issues
     * Use this resource to get the list of your disputes and claims ordered by descending opened date. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#lista-dyskusji-i-reklamacji-na-koncie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#all-disputes-and-claims\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - Not Found
     * <p><b>422</b> - Unprocessable Entity
     * @param checkoutFormId Checkout form identifier. (optional)
     * @param limit The maximum number of issues in a response. (optional, default to 10)
     * @param offset Index of first returned issue. (optional, default to 0)
     * @param status Filter issues with given set of statuses. (optional)
     * @return PostPurchaseIssueListResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public PostPurchaseIssueListResponse getListOfIssuesUsingGET(UUID checkoutFormId, Integer limit, Integer offset, List<PostPurchaseIssueStatus> status) throws RestClientException {
        return getListOfIssuesUsingGETWithHttpInfo(checkoutFormId, limit, offset, status).getBody();
    }

    /**
     * Get the user&#39;s post purchase issues
     * Use this resource to get the list of your disputes and claims ordered by descending opened date. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#lista-dyskusji-i-reklamacji-na-koncie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#all-disputes-and-claims\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - Not Found
     * <p><b>422</b> - Unprocessable Entity
     * @param checkoutFormId Checkout form identifier. (optional)
     * @param limit The maximum number of issues in a response. (optional, default to 10)
     * @param offset Index of first returned issue. (optional, default to 0)
     * @param status Filter issues with given set of statuses. (optional)
     * @return ResponseEntity&lt;PostPurchaseIssueListResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<PostPurchaseIssueListResponse> getListOfIssuesUsingGETWithHttpInfo(UUID checkoutFormId, Integer limit, Integer offset, List<PostPurchaseIssueStatus> status) throws RestClientException {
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
            "application/vnd.allegro.beta.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<PostPurchaseIssueListResponse> localReturnType = new ParameterizedTypeReference<PostPurchaseIssueListResponse>() {};
        return apiClient.invokeAPI("/sale/issues", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Upload an attachment
     * Upload a post purchase issue message attachment. This operation should be used after creating an attachment declaration with *POST /sale/issues/attachments* **Important!** You can find the URL address to upload the file to our server in the *Location* response header of *POST /sale/issues/attachments*. The URL is unique and one-time. As its format may change in time, you should always use the address from the header. Do not compose the address on your own. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#dodanie-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#adding-an-attachment\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - File uploaded correctly
     * <p><b>400</b> - Syntactically incorrect request
     * <p><b>401</b> - Invalid or missing bearer token
     * <p><b>413</b> - File is too big
     * <p><b>415</b> - Unsupported media type
     * <p><b>422</b> - Unprocessable Entity
     * @param attachmentId Attachment identifier. (required)
     * @param body  (required)
     * @return DisputeAttachmentId
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public DisputeAttachmentId uploadIssueAttachmentUsingPUT(UUID attachmentId, File body) throws RestClientException {
        return uploadIssueAttachmentUsingPUTWithHttpInfo(attachmentId, body).getBody();
    }

    /**
     * Upload an attachment
     * Upload a post purchase issue message attachment. This operation should be used after creating an attachment declaration with *POST /sale/issues/attachments* **Important!** You can find the URL address to upload the file to our server in the *Location* response header of *POST /sale/issues/attachments*. The URL is unique and one-time. As its format may change in time, you should always use the address from the header. Do not compose the address on your own. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-dyskusjami-E7Zj6gK7ysE#dodanie-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-discussions-VL6Yr40e5t5#adding-an-attachment\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - File uploaded correctly
     * <p><b>400</b> - Syntactically incorrect request
     * <p><b>401</b> - Invalid or missing bearer token
     * <p><b>413</b> - File is too big
     * <p><b>415</b> - Unsupported media type
     * <p><b>422</b> - Unprocessable Entity
     * @param attachmentId Attachment identifier. (required)
     * @param body  (required)
     * @return ResponseEntity&lt;DisputeAttachmentId&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<DisputeAttachmentId> uploadIssueAttachmentUsingPUTWithHttpInfo(UUID attachmentId, File body) throws RestClientException {
        Object localVarPostBody = body;
        
        // verify the required parameter 'attachmentId' is set
        if (attachmentId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'attachmentId' when calling uploadIssueAttachmentUsingPUT");
        }
        
        // verify the required parameter 'body' is set
        if (body == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'body' when calling uploadIssueAttachmentUsingPUT");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("attachmentId", attachmentId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/vnd.allegro.beta.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "image/png", "image/gif", "image/bmp", "image/tiff", "image/jpeg", "application/pdf"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<DisputeAttachmentId> localReturnType = new ParameterizedTypeReference<DisputeAttachmentId>() {};
        return apiClient.invokeAPI("/sale/issues/attachments/{attachmentId}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
