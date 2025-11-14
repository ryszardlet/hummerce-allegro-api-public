package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.AdditionalServiceGroupTranslationPatchResponse;
import com.hummerce.modules.allegroApi.model.AdditionalServiceGroupTranslationResponse;
import com.hummerce.modules.allegroApi.model.AdditionalServicesGroupTranslationRequest;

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
public class AdditionalServicesTranslationsApi {
    private ApiClient apiClient;

    public AdditionalServicesTranslationsApi() {
        this(new ApiClient());
    }

    public AdditionalServicesTranslationsApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Delete a translation for a specified group and language
     * Use this resource to delete the translation for specified additional service group and language. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#tlumaczenia-uslug-dodatkowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#additional-services-translations\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>204</b> - Translation deleted successfully
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Additional service group or translation not found
     * @param groupId Additional service group ID. (required)
     * @param language IETF Language tag. (required)
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public void deleteAdditionalServiceGroupTranslation(String groupId, String language) throws RestClientException {
        deleteAdditionalServiceGroupTranslationWithHttpInfo(groupId, language);
    }

    /**
     * Delete a translation for a specified group and language
     * Use this resource to delete the translation for specified additional service group and language. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#tlumaczenia-uslug-dodatkowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#additional-services-translations\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>204</b> - Translation deleted successfully
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Additional service group or translation not found
     * @param groupId Additional service group ID. (required)
     * @param language IETF Language tag. (required)
     * @return ResponseEntity&lt;Void&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Void> deleteAdditionalServiceGroupTranslationWithHttpInfo(String groupId, String language) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'groupId' is set
        if (groupId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'groupId' when calling deleteAdditionalServiceGroupTranslation");
        }
        
        // verify the required parameter 'language' is set
        if (language == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'language' when calling deleteAdditionalServiceGroupTranslation");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("groupId", groupId);
        uriVariables.put("language", language);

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
        return apiClient.invokeAPI("/sale/offer-additional-services/groups/{groupId}/translations/{language}", HttpMethod.DELETE, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get translations for specified group
     * Use this resource to get translations for additional service group. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#tlumaczenia-uslug-dodatkowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#additional-services-translations\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - Not Found
     * @param groupId Additional Service Group ID. (required)
     * @param language IETF language tag. When provided, the response will contain translations in only that language (if exists). (optional)
     * @return AdditionalServiceGroupTranslationResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public AdditionalServiceGroupTranslationResponse getAdditionalServiceGroupTranslations(String groupId, String language) throws RestClientException {
        return getAdditionalServiceGroupTranslationsWithHttpInfo(groupId, language).getBody();
    }

    /**
     * Get translations for specified group
     * Use this resource to get translations for additional service group. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#tlumaczenia-uslug-dodatkowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#additional-services-translations\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - Not Found
     * @param groupId Additional Service Group ID. (required)
     * @param language IETF language tag. When provided, the response will contain translations in only that language (if exists). (optional)
     * @return ResponseEntity&lt;AdditionalServiceGroupTranslationResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<AdditionalServiceGroupTranslationResponse> getAdditionalServiceGroupTranslationsWithHttpInfo(String groupId, String language) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'groupId' is set
        if (groupId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'groupId' when calling getAdditionalServiceGroupTranslations");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("groupId", groupId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "language", language));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<AdditionalServiceGroupTranslationResponse> localReturnType = new ParameterizedTypeReference<AdditionalServiceGroupTranslationResponse>() {};
        return apiClient.invokeAPI("/sale/offer-additional-services/groups/{groupId}/translations", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Create/Update translations for specified group and language
     * Use this resource to create/update translation for additional service group and specified language. It is allowed to provide an incomplete list of services that belong to the group. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#tlumaczenia-uslug-dodatkowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#additional-services-translations\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Translation created/updated for group and language.
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - Not Found
     * @param groupId Additional Service Group ID. (required)
     * @param language IETF Language tag. (required)
     * @param additionalServicesGroupTranslationRequest Additonal service group translation. (required)
     * @return AdditionalServiceGroupTranslationPatchResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public AdditionalServiceGroupTranslationPatchResponse updateAdditionalServiceGroupTranslation(String groupId, String language, AdditionalServicesGroupTranslationRequest additionalServicesGroupTranslationRequest) throws RestClientException {
        return updateAdditionalServiceGroupTranslationWithHttpInfo(groupId, language, additionalServicesGroupTranslationRequest).getBody();
    }

    /**
     * Create/Update translations for specified group and language
     * Use this resource to create/update translation for additional service group and specified language. It is allowed to provide an incomplete list of services that belong to the group. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#tlumaczenia-uslug-dodatkowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#additional-services-translations\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Translation created/updated for group and language.
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - Not Found
     * @param groupId Additional Service Group ID. (required)
     * @param language IETF Language tag. (required)
     * @param additionalServicesGroupTranslationRequest Additonal service group translation. (required)
     * @return ResponseEntity&lt;AdditionalServiceGroupTranslationPatchResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<AdditionalServiceGroupTranslationPatchResponse> updateAdditionalServiceGroupTranslationWithHttpInfo(String groupId, String language, AdditionalServicesGroupTranslationRequest additionalServicesGroupTranslationRequest) throws RestClientException {
        Object localVarPostBody = additionalServicesGroupTranslationRequest;
        
        // verify the required parameter 'groupId' is set
        if (groupId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'groupId' when calling updateAdditionalServiceGroupTranslation");
        }
        
        // verify the required parameter 'language' is set
        if (language == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'language' when calling updateAdditionalServiceGroupTranslation");
        }
        
        // verify the required parameter 'additionalServicesGroupTranslationRequest' is set
        if (additionalServicesGroupTranslationRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'additionalServicesGroupTranslationRequest' when calling updateAdditionalServiceGroupTranslation");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("groupId", groupId);
        uriVariables.put("language", language);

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

        ParameterizedTypeReference<AdditionalServiceGroupTranslationPatchResponse> localReturnType = new ParameterizedTypeReference<AdditionalServiceGroupTranslationPatchResponse>() {};
        return apiClient.invokeAPI("/sale/offer-additional-services/groups/{groupId}/translations/{language}", HttpMethod.PATCH, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
