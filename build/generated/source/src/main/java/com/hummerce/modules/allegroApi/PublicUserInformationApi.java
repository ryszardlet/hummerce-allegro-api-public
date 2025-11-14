package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.ErrorsHolder;
import com.hummerce.modules.allegroApi.model.UserRatingSummaryResponseV2;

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
public class PublicUserInformationApi {
    private ApiClient apiClient;

    public PublicUserInformationApi() {
        this(new ApiClient());
    }

    public PublicUserInformationApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Get any user&#39;s ratings summary
     * Use this resource to receive feedback statistics. Read more: &lt;a href&#x3D;\&quot;../../news/nowe-zasoby-ktorymi-pobierzesz-informacje-o-ocenach-ZM9L1WPBbUb\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resources-to-download-sales-feedback-d2VYERBMRiz\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Feedback statistics returned successfully.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - User with the given ID not found or user is not a seller.
     * @param userId The ID of the user. (required)
     * @return UserRatingSummaryResponseV2
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public UserRatingSummaryResponseV2 getUserSummaryUsingGET(String userId) throws RestClientException {
        return getUserSummaryUsingGETWithHttpInfo(userId).getBody();
    }

    /**
     * Get any user&#39;s ratings summary
     * Use this resource to receive feedback statistics. Read more: &lt;a href&#x3D;\&quot;../../news/nowe-zasoby-ktorymi-pobierzesz-informacje-o-ocenach-ZM9L1WPBbUb\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resources-to-download-sales-feedback-d2VYERBMRiz\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Feedback statistics returned successfully.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - User with the given ID not found or user is not a seller.
     * @param userId The ID of the user. (required)
     * @return ResponseEntity&lt;UserRatingSummaryResponseV2&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<UserRatingSummaryResponseV2> getUserSummaryUsingGETWithHttpInfo(String userId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'userId' is set
        if (userId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'userId' when calling getUserSummaryUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("userId", userId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json", "application/vnd.allegro.beta.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<UserRatingSummaryResponseV2> localReturnType = new ParameterizedTypeReference<UserRatingSummaryResponseV2>() {};
        return apiClient.invokeAPI("/users/{userId}/ratings-summary", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
