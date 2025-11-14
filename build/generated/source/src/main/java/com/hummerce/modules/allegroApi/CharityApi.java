package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.FundraisingCampaigns;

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
public class CharityApi {
    private ApiClient apiClient;

    public CharityApi() {
        this(new ApiClient());
    }

    public CharityApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Search fundraising campaigns
     * Use this resource to search fundraising campaigns. Read more: &lt;a href&#x3D;\&quot;../../news/wystaw-oferte-charytatywna-na-allegro-MR87PBxZySY\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/list-a-charity-offer-on-allegro-LRV0572GOhr\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - The request successfully returns the search result.
     * <p><b>400</b> - Invalid or missing query parameters.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * @param limit Maximum number of returned results. (required)
     * @param phrase Fundraising campaign name or it&#39;s Organization name prefix to search for. (required)
     * @return FundraisingCampaigns
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public FundraisingCampaigns searchFundraisingCampaigns(Integer limit, String phrase) throws RestClientException {
        return searchFundraisingCampaignsWithHttpInfo(limit, phrase).getBody();
    }

    /**
     * Search fundraising campaigns
     * Use this resource to search fundraising campaigns. Read more: &lt;a href&#x3D;\&quot;../../news/wystaw-oferte-charytatywna-na-allegro-MR87PBxZySY\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/list-a-charity-offer-on-allegro-LRV0572GOhr\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - The request successfully returns the search result.
     * <p><b>400</b> - Invalid or missing query parameters.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * @param limit Maximum number of returned results. (required)
     * @param phrase Fundraising campaign name or it&#39;s Organization name prefix to search for. (required)
     * @return ResponseEntity&lt;FundraisingCampaigns&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<FundraisingCampaigns> searchFundraisingCampaignsWithHttpInfo(Integer limit, String phrase) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'limit' is set
        if (limit == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'limit' when calling searchFundraisingCampaigns");
        }
        
        // verify the required parameter 'phrase' is set
        if (phrase == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'phrase' when calling searchFundraisingCampaigns");
        }
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "phrase", phrase));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.beta.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<FundraisingCampaigns> localReturnType = new ParameterizedTypeReference<FundraisingCampaigns>() {};
        return apiClient.invokeAPI("/charity/fundraising-campaigns", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
