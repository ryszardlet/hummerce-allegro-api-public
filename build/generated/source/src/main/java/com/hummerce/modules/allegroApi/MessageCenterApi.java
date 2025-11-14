package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import java.io.File;
import com.hummerce.modules.allegroApi.model.Message;
import com.hummerce.modules.allegroApi.model.MessageAttachmentId;
import com.hummerce.modules.allegroApi.model.MessagesList;
import com.hummerce.modules.allegroApi.model.NewAttachmentDeclaration;
import com.hummerce.modules.allegroApi.model.NewMessage;
import com.hummerce.modules.allegroApi.model.NewMessageInThread;
import java.time.OffsetDateTime;
import com.hummerce.modules.allegroApi.model.Thread;
import com.hummerce.modules.allegroApi.model.ThreadReadFlag;
import com.hummerce.modules.allegroApi.model.ThreadsList;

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
public class MessageCenterApi {
    private ApiClient apiClient;

    public MessageCenterApi() {
        this(new ApiClient());
    }

    public MessageCenterApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Mark a particular thread as read
     * Use this resource to mark thread with provided identifier as read. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#szczegolowe-informacje-o-wiadomosci\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#information-about-a-particular-message\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Thread marked as read successfully
     * <p><b>401</b> - User not authorized
     * <p><b>403</b> - User not allowed to update thread read flag
     * <p><b>404</b> - Thread not found
     * <p><b>422</b> - Validation errors - missing flag in the request body
     * @param threadId Identifier of thread to be marked. (required)
     * @param threadReadFlag Updated read flag (required)
     * @return Thread
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public Thread changeReadFlagOnThreadPUT(String threadId, ThreadReadFlag threadReadFlag) throws RestClientException {
        return changeReadFlagOnThreadPUTWithHttpInfo(threadId, threadReadFlag).getBody();
    }

    /**
     * Mark a particular thread as read
     * Use this resource to mark thread with provided identifier as read. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#szczegolowe-informacje-o-wiadomosci\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#information-about-a-particular-message\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Thread marked as read successfully
     * <p><b>401</b> - User not authorized
     * <p><b>403</b> - User not allowed to update thread read flag
     * <p><b>404</b> - Thread not found
     * <p><b>422</b> - Validation errors - missing flag in the request body
     * @param threadId Identifier of thread to be marked. (required)
     * @param threadReadFlag Updated read flag (required)
     * @return ResponseEntity&lt;Thread&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Thread> changeReadFlagOnThreadPUTWithHttpInfo(String threadId, ThreadReadFlag threadReadFlag) throws RestClientException {
        Object localVarPostBody = threadReadFlag;
        
        // verify the required parameter 'threadId' is set
        if (threadId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'threadId' when calling changeReadFlagOnThreadPUT");
        }
        
        // verify the required parameter 'threadReadFlag' is set
        if (threadReadFlag == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'threadReadFlag' when calling changeReadFlagOnThreadPUT");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("threadId", threadId);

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

        ParameterizedTypeReference<Thread> localReturnType = new ParameterizedTypeReference<Thread>() {};
        return apiClient.invokeAPI("/messaging/threads/{threadId}/read", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Delete single message
     * Use this resource to delete message with provided identifier. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#usuniecie-wiadomosci\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#delete-a-message\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>204</b> - Message successfully deleted
     * <p><b>401</b> - User not authorized
     * <p><b>403</b> - User not allowed to delete particular message
     * <p><b>404</b> - Message not found
     * @param messageId Identifier of the message to delete. (required)
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public void deleteMessageDELETE(String messageId) throws RestClientException {
        deleteMessageDELETEWithHttpInfo(messageId);
    }

    /**
     * Delete single message
     * Use this resource to delete message with provided identifier. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#usuniecie-wiadomosci\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#delete-a-message\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>204</b> - Message successfully deleted
     * <p><b>401</b> - User not authorized
     * <p><b>403</b> - User not allowed to delete particular message
     * <p><b>404</b> - Message not found
     * @param messageId Identifier of the message to delete. (required)
     * @return ResponseEntity&lt;Void&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Void> deleteMessageDELETEWithHttpInfo(String messageId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'messageId' is set
        if (messageId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'messageId' when calling deleteMessageDELETE");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("messageId", messageId);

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
        return apiClient.invokeAPI("/messaging/messages/{messageId}", HttpMethod.DELETE, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Download attachment
     * Use this resource to download attachment with provided identifier. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#pobranie-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#attachment-related-to-the-message\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Attachment file returned successfully
     * <p><b>401</b> - User not authorized
     * <p><b>404</b> - Attachment not found
     * @param attachmentId Identifier of the attachment that will be downloaded. (required)
     * @return File
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public File downloadAttachmentGET(String attachmentId) throws RestClientException {
        return downloadAttachmentGETWithHttpInfo(attachmentId).getBody();
    }

    /**
     * Download attachment
     * Use this resource to download attachment with provided identifier. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#pobranie-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#attachment-related-to-the-message\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Attachment file returned successfully
     * <p><b>401</b> - User not authorized
     * <p><b>404</b> - Attachment not found
     * @param attachmentId Identifier of the attachment that will be downloaded. (required)
     * @return ResponseEntity&lt;File&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<File> downloadAttachmentGETWithHttpInfo(String attachmentId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'attachmentId' is set
        if (attachmentId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'attachmentId' when calling downloadAttachmentGET");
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
        return apiClient.invokeAPI("/messaging/message-attachments/{attachmentId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get single message
     * Use this resource to get message with provided identifier. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#szczegolowe-informacje-o-wiadomosci\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#information-about-a-particular-message\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Message returned successfully
     * <p><b>401</b> - User not authorized
     * <p><b>404</b> - Message not found
     * @param messageId Identifier of message to be returned. (required)
     * @return Message
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public Message getMessageGET(String messageId) throws RestClientException {
        return getMessageGETWithHttpInfo(messageId).getBody();
    }

    /**
     * Get single message
     * Use this resource to get message with provided identifier. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#szczegolowe-informacje-o-wiadomosci\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#information-about-a-particular-message\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Message returned successfully
     * <p><b>401</b> - User not authorized
     * <p><b>404</b> - Message not found
     * @param messageId Identifier of message to be returned. (required)
     * @return ResponseEntity&lt;Message&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Message> getMessageGETWithHttpInfo(String messageId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'messageId' is set
        if (messageId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'messageId' when calling getMessageGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("messageId", messageId);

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

        ParameterizedTypeReference<Message> localReturnType = new ParameterizedTypeReference<Message>() {};
        return apiClient.invokeAPI("/messaging/messages/{messageId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get user thread
     * Use this resource to get thread with provided identifier. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#szczegolowe-informacje-o-danym-watku\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#information-about-a-particular-thread\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Thread returned successfully
     * <p><b>401</b> - User not authorized
     * <p><b>404</b> - Thread not found
     * @param threadId Identifier of thread to get. (required)
     * @return Thread
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public Thread getThreadGET(String threadId) throws RestClientException {
        return getThreadGETWithHttpInfo(threadId).getBody();
    }

    /**
     * Get user thread
     * Use this resource to get thread with provided identifier. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#szczegolowe-informacje-o-danym-watku\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#information-about-a-particular-thread\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Thread returned successfully
     * <p><b>401</b> - User not authorized
     * <p><b>404</b> - Thread not found
     * @param threadId Identifier of thread to get. (required)
     * @return ResponseEntity&lt;Thread&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Thread> getThreadGETWithHttpInfo(String threadId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'threadId' is set
        if (threadId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'threadId' when calling getThreadGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("threadId", threadId);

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

        ParameterizedTypeReference<Thread> localReturnType = new ParameterizedTypeReference<Thread>() {};
        return apiClient.invokeAPI("/messaging/threads/{threadId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * List messages in thread
     * Use this resource to list messages in thread with provided identifier. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#lista-wiadomosci-dla-wybranego-watku\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#list-of-the-messages-for-the-particular-thread\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Thread message list returned successfully
     * <p><b>401</b> - User not authorized
     * <p><b>403</b> - User not allowed to list messages in selected thread
     * <p><b>404</b> - Thread not found
     * <p><b>422</b> - Incorrect limit, offset, after or before
     * @param threadId Identifier of thread to get messages from. (required)
     * @param limit The maximum number of messages returned in the response. (optional, default to 20)
     * @param offset Index of the first returned message from all results. (optional, default to 0)
     * @param before Message creation date before filter parameter (exclusive) - cannot be used with offset. (optional)
     * @param after Message creation date after filter parameter (exclusive). (optional)
     * @return MessagesList
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public MessagesList listMessagesGET(String threadId, Integer limit, Long offset, OffsetDateTime before, OffsetDateTime after) throws RestClientException {
        return listMessagesGETWithHttpInfo(threadId, limit, offset, before, after).getBody();
    }

    /**
     * List messages in thread
     * Use this resource to list messages in thread with provided identifier. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#lista-wiadomosci-dla-wybranego-watku\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#list-of-the-messages-for-the-particular-thread\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Thread message list returned successfully
     * <p><b>401</b> - User not authorized
     * <p><b>403</b> - User not allowed to list messages in selected thread
     * <p><b>404</b> - Thread not found
     * <p><b>422</b> - Incorrect limit, offset, after or before
     * @param threadId Identifier of thread to get messages from. (required)
     * @param limit The maximum number of messages returned in the response. (optional, default to 20)
     * @param offset Index of the first returned message from all results. (optional, default to 0)
     * @param before Message creation date before filter parameter (exclusive) - cannot be used with offset. (optional)
     * @param after Message creation date after filter parameter (exclusive). (optional)
     * @return ResponseEntity&lt;MessagesList&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<MessagesList> listMessagesGETWithHttpInfo(String threadId, Integer limit, Long offset, OffsetDateTime before, OffsetDateTime after) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'threadId' is set
        if (threadId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'threadId' when calling listMessagesGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("threadId", threadId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "before", before));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "after", after));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<MessagesList> localReturnType = new ParameterizedTypeReference<MessagesList>() {};
        return apiClient.invokeAPI("/messaging/threads/{threadId}/messages", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * List user threads
     * Use this resource to get the list of user threads sorted by last message date, starting from newest. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#lista-watkow-na-koncie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#list-of-threads\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - User not authorized
     * <p><b>422</b> - Incorrect limit or offset
     * @param limit The maximum number of threads returned in the response. (optional, default to 20)
     * @param offset Index of the first returned thread from all results. (optional, default to 0)
     * @return ThreadsList
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ThreadsList listThreadsGET(Integer limit, Long offset) throws RestClientException {
        return listThreadsGETWithHttpInfo(limit, offset).getBody();
    }

    /**
     * List user threads
     * Use this resource to get the list of user threads sorted by last message date, starting from newest. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#lista-watkow-na-koncie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#list-of-threads\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - User not authorized
     * <p><b>422</b> - Incorrect limit or offset
     * @param limit The maximum number of threads returned in the response. (optional, default to 20)
     * @param offset Index of the first returned thread from all results. (optional, default to 0)
     * @return ResponseEntity&lt;ThreadsList&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<ThreadsList> listThreadsGETWithHttpInfo(Integer limit, Long offset) throws RestClientException {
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

        ParameterizedTypeReference<ThreadsList> localReturnType = new ParameterizedTypeReference<ThreadsList>() {};
        return apiClient.invokeAPI("/messaging/threads", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Add attachment declaration
     * Use this resource to add attachment declaration before uploading. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#deklaracja-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#attachment-declaration\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Attachment declaration successfully added
     * <p><b>401</b> - User not authorized
     * <p><b>415</b> - Unsupported mime type
     * <p><b>422</b> - Validation errors
     * @param newAttachmentDeclaration  (required)
     * @return MessageAttachmentId
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public MessageAttachmentId newAttachmentDeclarationPOST(NewAttachmentDeclaration newAttachmentDeclaration) throws RestClientException {
        return newAttachmentDeclarationPOSTWithHttpInfo(newAttachmentDeclaration).getBody();
    }

    /**
     * Add attachment declaration
     * Use this resource to add attachment declaration before uploading. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#deklaracja-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#attachment-declaration\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Attachment declaration successfully added
     * <p><b>401</b> - User not authorized
     * <p><b>415</b> - Unsupported mime type
     * <p><b>422</b> - Validation errors
     * @param newAttachmentDeclaration  (required)
     * @return ResponseEntity&lt;MessageAttachmentId&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<MessageAttachmentId> newAttachmentDeclarationPOSTWithHttpInfo(NewAttachmentDeclaration newAttachmentDeclaration) throws RestClientException {
        Object localVarPostBody = newAttachmentDeclaration;
        
        // verify the required parameter 'newAttachmentDeclaration' is set
        if (newAttachmentDeclaration == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'newAttachmentDeclaration' when calling newAttachmentDeclarationPOST");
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

        ParameterizedTypeReference<MessageAttachmentId> localReturnType = new ParameterizedTypeReference<MessageAttachmentId>() {};
        return apiClient.invokeAPI("/messaging/message-attachments", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Write a new message in thread
     * Use this resource to write new message in existing thread. This resource is rate limited to 1 request per second for a user. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#nowa-wiadomosc\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#add-a-new-message\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Message in thread successfully written
     * <p><b>401</b> - User not authorized
     * <p><b>403</b> - User not allowed to list messages in selected thread
     * <p><b>404</b> - Thread not found
     * <p><b>422</b> - Validation errors
     * @param threadId Identifier of thread to write message to. (required)
     * @param newMessageInThread  (required)
     * @return Message
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public Message newMessageInThreadPOST(String threadId, NewMessageInThread newMessageInThread) throws RestClientException {
        return newMessageInThreadPOSTWithHttpInfo(threadId, newMessageInThread).getBody();
    }

    /**
     * Write a new message in thread
     * Use this resource to write new message in existing thread. This resource is rate limited to 1 request per second for a user. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#nowa-wiadomosc\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#add-a-new-message\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Message in thread successfully written
     * <p><b>401</b> - User not authorized
     * <p><b>403</b> - User not allowed to list messages in selected thread
     * <p><b>404</b> - Thread not found
     * <p><b>422</b> - Validation errors
     * @param threadId Identifier of thread to write message to. (required)
     * @param newMessageInThread  (required)
     * @return ResponseEntity&lt;Message&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Message> newMessageInThreadPOSTWithHttpInfo(String threadId, NewMessageInThread newMessageInThread) throws RestClientException {
        Object localVarPostBody = newMessageInThread;
        
        // verify the required parameter 'threadId' is set
        if (threadId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'threadId' when calling newMessageInThreadPOST");
        }
        
        // verify the required parameter 'newMessageInThread' is set
        if (newMessageInThread == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'newMessageInThread' when calling newMessageInThreadPOST");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("threadId", threadId);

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

        ParameterizedTypeReference<Message> localReturnType = new ParameterizedTypeReference<Message>() {};
        return apiClient.invokeAPI("/messaging/threads/{threadId}/messages", HttpMethod.POST, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Write a new message
     * Use this resource to write new message to recipient. This resource is rate limited to 1 request per second for a user. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#nowa-wiadomosc\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#add-a-new-message\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Message successfully written
     * <p><b>401</b> - Authentication required
     * <p><b>422</b> - Validation errors
     * @param newMessage Object representing new message. (required)
     * @return Message
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public Message newMessagePOST(NewMessage newMessage) throws RestClientException {
        return newMessagePOSTWithHttpInfo(newMessage).getBody();
    }

    /**
     * Write a new message
     * Use this resource to write new message to recipient. This resource is rate limited to 1 request per second for a user. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#nowa-wiadomosc\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#add-a-new-message\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Message successfully written
     * <p><b>401</b> - Authentication required
     * <p><b>422</b> - Validation errors
     * @param newMessage Object representing new message. (required)
     * @return ResponseEntity&lt;Message&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Message> newMessagePOSTWithHttpInfo(NewMessage newMessage) throws RestClientException {
        Object localVarPostBody = newMessage;
        
        // verify the required parameter 'newMessage' is set
        if (newMessage == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'newMessage' when calling newMessagePOST");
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

        ParameterizedTypeReference<Message> localReturnType = new ParameterizedTypeReference<Message>() {};
        return apiClient.invokeAPI("/messaging/messages", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Upload attachment binary data
     * Use this resource to upload attachment using identifier that was declared. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#dodanie-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#add-an-attachment\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Attachment succesfully uploaded.
     * <p><b>401</b> - User not authorized
     * <p><b>403</b> - User does not have
     * <p><b>404</b> - Attachment declaration not found
     * <p><b>413</b> - Exceeded size limit
     * <p><b>415</b> - Unsupported mime type
     * @param attachmentId The identifier of attachment that will be uploaded. (required)
     * @param body  (required)
     * @return MessageAttachmentId
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public MessageAttachmentId uploadAttachmentPUT(String attachmentId, File body) throws RestClientException {
        return uploadAttachmentPUTWithHttpInfo(attachmentId, body).getBody();
    }

    /**
     * Upload attachment binary data
     * Use this resource to upload attachment using identifier that was declared. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-centrum-wiadomosci-XxWm2K890Fk#dodanie-zalacznika\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-the-message-center-g05avyGlZUW#add-an-attachment\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Attachment succesfully uploaded.
     * <p><b>401</b> - User not authorized
     * <p><b>403</b> - User does not have
     * <p><b>404</b> - Attachment declaration not found
     * <p><b>413</b> - Exceeded size limit
     * <p><b>415</b> - Unsupported mime type
     * @param attachmentId The identifier of attachment that will be uploaded. (required)
     * @param body  (required)
     * @return ResponseEntity&lt;MessageAttachmentId&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<MessageAttachmentId> uploadAttachmentPUTWithHttpInfo(String attachmentId, File body) throws RestClientException {
        Object localVarPostBody = body;
        
        // verify the required parameter 'attachmentId' is set
        if (attachmentId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'attachmentId' when calling uploadAttachmentPUT");
        }
        
        // verify the required parameter 'body' is set
        if (body == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'body' when calling uploadAttachmentPUT");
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
            "image/png", "image/gif", "image/bmp", "image/tiff", "image/jpeg", "application/pdf"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<MessageAttachmentId> localReturnType = new ParameterizedTypeReference<MessageAttachmentId>() {};
        return apiClient.invokeAPI("/messaging/message-attachments/{attachmentId}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
