package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.CpsConversionResponse;
import com.hummerce.modules.allegroApi.model.ErrorsHolder;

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
public class ConversionsApi {
    private ApiClient apiClient;

    public ConversionsApi() {
        this(new ApiClient());
    }

    public ConversionsApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * [BETA] List CPS conversions
     * Use this resource to find your CPS (Cost Per Sale) conversions for specific filters. The response contains a list of CPS conversions that correspond with the specified parameters. Read more: &lt;a href&#x3D;\&quot;../../tutorials/afiliacja-0A1bPnwVwUq#jak-pobrac-informacje-o-konwersji-cps\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/affiliation-8do60yLKPIq#how-to-retrieve-cps-conversion-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns the list of CPS conversions associated with a logged-in user and matched with query parameters.
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Invalid request parameters.
     * @param orderCreatedAtGte The minimum date and time of order creation in ISO 8601 format. (optional)
     * @param orderCreatedAtLte The maximum date and time of order creation in ISO 8601 format. (optional)
     * @param lastModifiedAtGte The minimum date and time of the latest conversion modification in ISO 8601 format. (optional)
     * @param lastModifiedAtLte The maximum date and time of the latest conversion modification in ISO 8601 format. (optional)
     * @param status Conversion status. The allowed values are:   * CREATED   * REJECTED   * CONFIRMED. (optional)
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @param limit Maximum number of elements in response. (optional, default to 1000)
     * @param includePublisherUrlParameters Comma-separated keys of the ‘publisherUrlParameters’ map which will be included in the response. By default the map is empty. (optional)
     * @return CpsConversionResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public CpsConversionResponse getCpsConversions(String orderCreatedAtGte, String orderCreatedAtLte, String lastModifiedAtGte, String lastModifiedAtLte, String status, Integer offset, Integer limit, Map<String, String> includePublisherUrlParameters) throws RestClientException {
        return getCpsConversionsWithHttpInfo(orderCreatedAtGte, orderCreatedAtLte, lastModifiedAtGte, lastModifiedAtLte, status, offset, limit, includePublisherUrlParameters).getBody();
    }

    /**
     * [BETA] List CPS conversions
     * Use this resource to find your CPS (Cost Per Sale) conversions for specific filters. The response contains a list of CPS conversions that correspond with the specified parameters. Read more: &lt;a href&#x3D;\&quot;../../tutorials/afiliacja-0A1bPnwVwUq#jak-pobrac-informacje-o-konwersji-cps\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/affiliation-8do60yLKPIq#how-to-retrieve-cps-conversion-information\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns the list of CPS conversions associated with a logged-in user and matched with query parameters.
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Invalid request parameters.
     * @param orderCreatedAtGte The minimum date and time of order creation in ISO 8601 format. (optional)
     * @param orderCreatedAtLte The maximum date and time of order creation in ISO 8601 format. (optional)
     * @param lastModifiedAtGte The minimum date and time of the latest conversion modification in ISO 8601 format. (optional)
     * @param lastModifiedAtLte The maximum date and time of the latest conversion modification in ISO 8601 format. (optional)
     * @param status Conversion status. The allowed values are:   * CREATED   * REJECTED   * CONFIRMED. (optional)
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @param limit Maximum number of elements in response. (optional, default to 1000)
     * @param includePublisherUrlParameters Comma-separated keys of the ‘publisherUrlParameters’ map which will be included in the response. By default the map is empty. (optional)
     * @return ResponseEntity&lt;CpsConversionResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<CpsConversionResponse> getCpsConversionsWithHttpInfo(String orderCreatedAtGte, String orderCreatedAtLte, String lastModifiedAtGte, String lastModifiedAtLte, String status, Integer offset, Integer limit, Map<String, String> includePublisherUrlParameters) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "orderCreatedAt.gte", orderCreatedAtGte));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "orderCreatedAt.lte", orderCreatedAtLte));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "lastModifiedAt.gte", lastModifiedAtGte));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "lastModifiedAt.lte", lastModifiedAtLte));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "status", status));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "includePublisherUrlParameters", includePublisherUrlParameters));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.beta.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<CpsConversionResponse> localReturnType = new ParameterizedTypeReference<CpsConversionResponse>() {};
        return apiClient.invokeAPI("/affiliate/conversions/cps", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
