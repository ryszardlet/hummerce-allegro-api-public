package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.AuthError;
import com.hummerce.modules.allegroApi.model.ErrorsHolder;
import com.hummerce.modules.allegroApi.model.TagId;
import com.hummerce.modules.allegroApi.model.TagIdsRequest;
import com.hummerce.modules.allegroApi.model.TagListResponse;
import com.hummerce.modules.allegroApi.model.TagRequest;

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
public class OfferTagsApi {
    private ApiClient apiClient;

    public OfferTagsApi() {
        this(new ApiClient());
    }

    public OfferTagsApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Assign tags to an offer
     * Use this resource to assign a tag to offer. Read more: &lt;a href&#x3D;\&quot;../../news/nowe-zasoby-zarzadzaj-tagami-i-zalacznikami-w-ofertach-1nzlmKLPyHl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resources-manage-tags-and-attachments-in-offers-WvGz12BXrHL\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully assigned tag to offer
     * <p><b>400</b> - Bad request
     * <p><b>403</b> - Forbidden - offer is created by someone else or user is not brandzone user or doesn&#39;t have tags subscription
     * <p><b>422</b> - Validation failed - your request was correct, but the tag could not be assigned.
     * <p><b>401</b> - Unauthorized action
     * <p><b>404</b> - Offer not found
     * @param offerId Offer identifier. (required)
     * @param tagIdsRequest request (required)
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public void assignTagToOfferPOST(String offerId, TagIdsRequest tagIdsRequest) throws RestClientException {
        assignTagToOfferPOSTWithHttpInfo(offerId, tagIdsRequest);
    }

    /**
     * Assign tags to an offer
     * Use this resource to assign a tag to offer. Read more: &lt;a href&#x3D;\&quot;../../news/nowe-zasoby-zarzadzaj-tagami-i-zalacznikami-w-ofertach-1nzlmKLPyHl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resources-manage-tags-and-attachments-in-offers-WvGz12BXrHL\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully assigned tag to offer
     * <p><b>400</b> - Bad request
     * <p><b>403</b> - Forbidden - offer is created by someone else or user is not brandzone user or doesn&#39;t have tags subscription
     * <p><b>422</b> - Validation failed - your request was correct, but the tag could not be assigned.
     * <p><b>401</b> - Unauthorized action
     * <p><b>404</b> - Offer not found
     * @param offerId Offer identifier. (required)
     * @param tagIdsRequest request (required)
     * @return ResponseEntity&lt;Void&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Void> assignTagToOfferPOSTWithHttpInfo(String offerId, TagIdsRequest tagIdsRequest) throws RestClientException {
        Object localVarPostBody = tagIdsRequest;
        
        // verify the required parameter 'offerId' is set
        if (offerId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerId' when calling assignTagToOfferPOST");
        }
        
        // verify the required parameter 'tagIdsRequest' is set
        if (tagIdsRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'tagIdsRequest' when calling assignTagToOfferPOST");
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

        ParameterizedTypeReference<Void> localReturnType = new ParameterizedTypeReference<Void>() {};
        return apiClient.invokeAPI("/sale/offers/{offerId}/tags", HttpMethod.POST, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Create a tag
     * Use this resource to create a new tag. You can create up to 100 tags. Read more: &lt;a href&#x3D;\&quot;../../news/nowe-zasoby-zarzadzaj-tagami-i-zalacznikami-w-ofertach-1nzlmKLPyHl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resources-manage-tags-and-attachments-in-offers-WvGz12BXrHL\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully created the requested tag
     * <p><b>400</b> - Bad request
     * <p><b>422</b> - Validation failed - your request was correct, but the tag could not be created.
     * <p><b>401</b> - Unauthorized action
     * <p><b>403</b> - User is not brandzone user and doesn&#39;t have tags subscription
     * @param tagRequest request (required)
     * @return TagId
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public TagId createTagPOST1(TagRequest tagRequest) throws RestClientException {
        return createTagPOST1WithHttpInfo(tagRequest).getBody();
    }

    /**
     * Create a tag
     * Use this resource to create a new tag. You can create up to 100 tags. Read more: &lt;a href&#x3D;\&quot;../../news/nowe-zasoby-zarzadzaj-tagami-i-zalacznikami-w-ofertach-1nzlmKLPyHl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resources-manage-tags-and-attachments-in-offers-WvGz12BXrHL\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully created the requested tag
     * <p><b>400</b> - Bad request
     * <p><b>422</b> - Validation failed - your request was correct, but the tag could not be created.
     * <p><b>401</b> - Unauthorized action
     * <p><b>403</b> - User is not brandzone user and doesn&#39;t have tags subscription
     * @param tagRequest request (required)
     * @return ResponseEntity&lt;TagId&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<TagId> createTagPOST1WithHttpInfo(TagRequest tagRequest) throws RestClientException {
        Object localVarPostBody = tagRequest;
        
        // verify the required parameter 'tagRequest' is set
        if (tagRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'tagRequest' when calling createTagPOST1");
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

        ParameterizedTypeReference<TagId> localReturnType = new ParameterizedTypeReference<TagId>() {};
        return apiClient.invokeAPI("/sale/offer-tags", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Delete a tag
     * Use this resource to delete the tag. Read more: &lt;a href&#x3D;\&quot;../../news/nowe-zasoby-zarzadzaj-tagami-i-zalacznikami-w-ofertach-1nzlmKLPyHl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resources-manage-tags-and-attachments-in-offers-WvGz12BXrHL\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>204</b> - Successfully deleted tag
     * <p><b>404</b> - Tag not found
     * <p><b>401</b> - Unauthorized action
     * <p><b>403</b> - User is not brandzone user and doesn&#39;t have tags subscription
     * @param tagId Tag identifier. (required)
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public void deleteTagUsingDELETE(String tagId) throws RestClientException {
        deleteTagUsingDELETEWithHttpInfo(tagId);
    }

    /**
     * Delete a tag
     * Use this resource to delete the tag. Read more: &lt;a href&#x3D;\&quot;../../news/nowe-zasoby-zarzadzaj-tagami-i-zalacznikami-w-ofertach-1nzlmKLPyHl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resources-manage-tags-and-attachments-in-offers-WvGz12BXrHL\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>204</b> - Successfully deleted tag
     * <p><b>404</b> - Tag not found
     * <p><b>401</b> - Unauthorized action
     * <p><b>403</b> - User is not brandzone user and doesn&#39;t have tags subscription
     * @param tagId Tag identifier. (required)
     * @return ResponseEntity&lt;Void&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Void> deleteTagUsingDELETEWithHttpInfo(String tagId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'tagId' is set
        if (tagId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'tagId' when calling deleteTagUsingDELETE");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("tagId", tagId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "*/*", "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<Void> localReturnType = new ParameterizedTypeReference<Void>() {};
        return apiClient.invokeAPI("/sale/offer-tags/{tagId}", HttpMethod.DELETE, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get tags assigned to an offer
     * Use this resource to get a list of tags assigned to offer. Read more: &lt;a href&#x3D;\&quot;../../news/nowe-zasoby-zarzadzaj-tagami-i-zalacznikami-w-ofertach-1nzlmKLPyHl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resources-manage-tags-and-attachments-in-offers-WvGz12BXrHL\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully returned list of assigned tags
     * <p><b>401</b> - Unauthorized action
     * <p><b>403</b> - User is not brandzone user and doesn&#39;t have tags subscription
     * <p><b>404</b> - Not found
     * @param offerId Offer identifier. (required)
     * @return TagListResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public TagListResponse listAssignedOfferTagsGET(String offerId) throws RestClientException {
        return listAssignedOfferTagsGETWithHttpInfo(offerId).getBody();
    }

    /**
     * Get tags assigned to an offer
     * Use this resource to get a list of tags assigned to offer. Read more: &lt;a href&#x3D;\&quot;../../news/nowe-zasoby-zarzadzaj-tagami-i-zalacznikami-w-ofertach-1nzlmKLPyHl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resources-manage-tags-and-attachments-in-offers-WvGz12BXrHL\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully returned list of assigned tags
     * <p><b>401</b> - Unauthorized action
     * <p><b>403</b> - User is not brandzone user and doesn&#39;t have tags subscription
     * <p><b>404</b> - Not found
     * @param offerId Offer identifier. (required)
     * @return ResponseEntity&lt;TagListResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<TagListResponse> listAssignedOfferTagsGETWithHttpInfo(String offerId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'offerId' is set
        if (offerId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerId' when calling listAssignedOfferTagsGET");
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

        ParameterizedTypeReference<TagListResponse> localReturnType = new ParameterizedTypeReference<TagListResponse>() {};
        return apiClient.invokeAPI("/sale/offers/{offerId}/tags", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the user&#39;s tags
     * Use this resource to get a list of tags defined by the specified user (Defaults: limit &#x3D; 1000, offset &#x3D; 0). Read more: &lt;a href&#x3D;\&quot;../../news/nowe-zasoby-zarzadzaj-tagami-i-zalacznikami-w-ofertach-1nzlmKLPyHl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resources-manage-tags-and-attachments-in-offers-WvGz12BXrHL\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully returned the requested list of tags
     * <p><b>401</b> - Unauthorized action
     * <p><b>403</b> - User is not brandzone user and doesn&#39;t have tags subscription
     * @param limit The limit of elements in the response. (optional, default to 1000)
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @return TagListResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public TagListResponse listSellerTagsGET1(Integer limit, Integer offset) throws RestClientException {
        return listSellerTagsGET1WithHttpInfo(limit, offset).getBody();
    }

    /**
     * Get the user&#39;s tags
     * Use this resource to get a list of tags defined by the specified user (Defaults: limit &#x3D; 1000, offset &#x3D; 0). Read more: &lt;a href&#x3D;\&quot;../../news/nowe-zasoby-zarzadzaj-tagami-i-zalacznikami-w-ofertach-1nzlmKLPyHl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resources-manage-tags-and-attachments-in-offers-WvGz12BXrHL\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully returned the requested list of tags
     * <p><b>401</b> - Unauthorized action
     * <p><b>403</b> - User is not brandzone user and doesn&#39;t have tags subscription
     * @param limit The limit of elements in the response. (optional, default to 1000)
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @return ResponseEntity&lt;TagListResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<TagListResponse> listSellerTagsGET1WithHttpInfo(Integer limit, Integer offset) throws RestClientException {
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

        ParameterizedTypeReference<TagListResponse> localReturnType = new ParameterizedTypeReference<TagListResponse>() {};
        return apiClient.invokeAPI("/sale/offer-tags", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Modify a tag
     * Use this resource to update a tag. Read more: &lt;a href&#x3D;\&quot;../../news/nowe-zasoby-zarzadzaj-tagami-i-zalacznikami-w-ofertach-1nzlmKLPyHl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resources-manage-tags-and-attachments-in-offers-WvGz12BXrHL\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to 1 million changes per hour.
     * <p><b>200</b> - Successfully updated the requested tag
     * <p><b>422</b> - Validation failed - your request was correct, but the tag could not be updated.
     * <p><b>401</b> - Unauthorized action
     * <p><b>403</b> - User is not brandzone user and doesn&#39;t have tags subscription
     * <p><b>404</b> - Tag not found
     * @param tagId Tag identifier. (required)
     * @param tagRequest request (required)
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public void updateTagPUT(String tagId, TagRequest tagRequest) throws RestClientException {
        updateTagPUTWithHttpInfo(tagId, tagRequest);
    }

    /**
     * Modify a tag
     * Use this resource to update a tag. Read more: &lt;a href&#x3D;\&quot;../../news/nowe-zasoby-zarzadzaj-tagami-i-zalacznikami-w-ofertach-1nzlmKLPyHl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resources-manage-tags-and-attachments-in-offers-WvGz12BXrHL\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to 1 million changes per hour.
     * <p><b>200</b> - Successfully updated the requested tag
     * <p><b>422</b> - Validation failed - your request was correct, but the tag could not be updated.
     * <p><b>401</b> - Unauthorized action
     * <p><b>403</b> - User is not brandzone user and doesn&#39;t have tags subscription
     * <p><b>404</b> - Tag not found
     * @param tagId Tag identifier. (required)
     * @param tagRequest request (required)
     * @return ResponseEntity&lt;Void&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Void> updateTagPUTWithHttpInfo(String tagId, TagRequest tagRequest) throws RestClientException {
        Object localVarPostBody = tagRequest;
        
        // verify the required parameter 'tagId' is set
        if (tagId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'tagId' when calling updateTagPUT");
        }
        
        // verify the required parameter 'tagRequest' is set
        if (tagRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'tagRequest' when calling updateTagPUT");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("tagId", tagId);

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

        ParameterizedTypeReference<Void> localReturnType = new ParameterizedTypeReference<Void>() {};
        return apiClient.invokeAPI("/sale/offer-tags/{tagId}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
