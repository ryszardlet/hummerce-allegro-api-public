package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.PublicTableDto;
import com.hummerce.modules.allegroApi.model.PublicTablesDto;
import com.hummerce.modules.allegroApi.model.SizeTablePostRequest;
import com.hummerce.modules.allegroApi.model.SizeTablePutRequest;
import com.hummerce.modules.allegroApi.model.SizeTableTemplatesResponse;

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
public class SizeTablesApi {
    private ApiClient apiClient;

    public SizeTablesApi() {
        this(new ApiClient());
    }

    public SizeTablesApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Create a size table
     * Use this resource to create size table. Read more: &lt;a href&#x3D;\&quot;../../news/tabele-rozmiarow-zmieniamy-istniejacy-zasob-i-dodajemy-nowe-zasoby-do-ich-obslugi-k1nyd21A4fP\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/size-tables-we-change-the-existing-resource-and-add-new-resources-to-handle-them-jn91bynlbC9\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Size table created successfully
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param sizeTablePostRequest Size table details (required)
     * @return PublicTableDto
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public PublicTableDto createTableUsingPOST(SizeTablePostRequest sizeTablePostRequest) throws RestClientException {
        return createTableUsingPOSTWithHttpInfo(sizeTablePostRequest).getBody();
    }

    /**
     * Create a size table
     * Use this resource to create size table. Read more: &lt;a href&#x3D;\&quot;../../news/tabele-rozmiarow-zmieniamy-istniejacy-zasob-i-dodajemy-nowe-zasoby-do-ich-obslugi-k1nyd21A4fP\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/size-tables-we-change-the-existing-resource-and-add-new-resources-to-handle-them-jn91bynlbC9\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Size table created successfully
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param sizeTablePostRequest Size table details (required)
     * @return ResponseEntity&lt;PublicTableDto&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<PublicTableDto> createTableUsingPOSTWithHttpInfo(SizeTablePostRequest sizeTablePostRequest) throws RestClientException {
        Object localVarPostBody = sizeTablePostRequest;
        
        // verify the required parameter 'sizeTablePostRequest' is set
        if (sizeTablePostRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'sizeTablePostRequest' when calling createTableUsingPOST");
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

        ParameterizedTypeReference<PublicTableDto> localReturnType = new ParameterizedTypeReference<PublicTableDto>() {};
        return apiClient.invokeAPI("/sale/size-tables", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get a size table
     * Use this resource to get selected size table. Read more: &lt;a href&#x3D;\&quot;../../news/tabele-rozmiarow-w-rest-api-LRV05q2dGtV\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/size-tables-in-rest-api-D7KP4DE1BH3\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Size table returned successfully
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param tableId Table identifier. (required)
     * @return PublicTableDto
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public PublicTableDto getTableUsingGET(String tableId) throws RestClientException {
        return getTableUsingGETWithHttpInfo(tableId).getBody();
    }

    /**
     * Get a size table
     * Use this resource to get selected size table. Read more: &lt;a href&#x3D;\&quot;../../news/tabele-rozmiarow-w-rest-api-LRV05q2dGtV\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/size-tables-in-rest-api-D7KP4DE1BH3\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Size table returned successfully
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param tableId Table identifier. (required)
     * @return ResponseEntity&lt;PublicTableDto&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<PublicTableDto> getTableUsingGETWithHttpInfo(String tableId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'tableId' is set
        if (tableId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'tableId' when calling getTableUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("tableId", tableId);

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

        ParameterizedTypeReference<PublicTableDto> localReturnType = new ParameterizedTypeReference<PublicTableDto>() {};
        return apiClient.invokeAPI("/sale/size-tables/{tableId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the size tables templates
     * Use this resource to get all size tables templates. Read more: &lt;a href&#x3D;\&quot;../../news/tabele-rozmiarow-zmieniamy-istniejacy-zasob-i-dodajemy-nowe-zasoby-do-ich-obslugi-k1nyd21A4fP\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/size-tables-we-change-the-existing-resource-and-add-new-resources-to-handle-them-jn91bynlbC9\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Size tables templates returned successfully
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * @return SizeTableTemplatesResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public SizeTableTemplatesResponse getTablesTemplatesUsingGET() throws RestClientException {
        return getTablesTemplatesUsingGETWithHttpInfo().getBody();
    }

    /**
     * Get the size tables templates
     * Use this resource to get all size tables templates. Read more: &lt;a href&#x3D;\&quot;../../news/tabele-rozmiarow-zmieniamy-istniejacy-zasob-i-dodajemy-nowe-zasoby-do-ich-obslugi-k1nyd21A4fP\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/size-tables-we-change-the-existing-resource-and-add-new-resources-to-handle-them-jn91bynlbC9\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Size tables templates returned successfully
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * @return ResponseEntity&lt;SizeTableTemplatesResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<SizeTableTemplatesResponse> getTablesTemplatesUsingGETWithHttpInfo() throws RestClientException {
        Object localVarPostBody = null;
        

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

        ParameterizedTypeReference<SizeTableTemplatesResponse> localReturnType = new ParameterizedTypeReference<SizeTableTemplatesResponse>() {};
        return apiClient.invokeAPI("/sale/size-tables-templates", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the user&#39;s size tables
     * Use this resource to get all size tables assigned to a seller account. Read more: &lt;a href&#x3D;\&quot;../../news/tabele-rozmiarow-w-rest-api-LRV05q2dGtV\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/size-tables-in-rest-api-D7KP4DE1BH3\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Size tables returned successfully
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @return PublicTablesDto
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public PublicTablesDto getTablesUsingGET() throws RestClientException {
        return getTablesUsingGETWithHttpInfo().getBody();
    }

    /**
     * Get the user&#39;s size tables
     * Use this resource to get all size tables assigned to a seller account. Read more: &lt;a href&#x3D;\&quot;../../news/tabele-rozmiarow-w-rest-api-LRV05q2dGtV\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/size-tables-in-rest-api-D7KP4DE1BH3\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Size tables returned successfully
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @return ResponseEntity&lt;PublicTablesDto&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<PublicTablesDto> getTablesUsingGETWithHttpInfo() throws RestClientException {
        Object localVarPostBody = null;
        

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

        ParameterizedTypeReference<PublicTablesDto> localReturnType = new ParameterizedTypeReference<PublicTablesDto>() {};
        return apiClient.invokeAPI("/sale/size-tables", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Update a size table
     * Use this resource to update selected size table. Read more: &lt;a href&#x3D;\&quot;../../news/tabele-rozmiarow-zmieniamy-istniejacy-zasob-i-dodajemy-nowe-zasoby-do-ich-obslugi-k1nyd21A4fP\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/size-tables-we-change-the-existing-resource-and-add-new-resources-to-handle-them-jn91bynlbC9\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Size table updated successfully
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param tableId Table identifier. (required)
     * @param sizeTablePutRequest Size table details (required)
     * @return PublicTableDto
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public PublicTableDto modifyTableUsingPUT(String tableId, SizeTablePutRequest sizeTablePutRequest) throws RestClientException {
        return modifyTableUsingPUTWithHttpInfo(tableId, sizeTablePutRequest).getBody();
    }

    /**
     * Update a size table
     * Use this resource to update selected size table. Read more: &lt;a href&#x3D;\&quot;../../news/tabele-rozmiarow-zmieniamy-istniejacy-zasob-i-dodajemy-nowe-zasoby-do-ich-obslugi-k1nyd21A4fP\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/size-tables-we-change-the-existing-resource-and-add-new-resources-to-handle-them-jn91bynlbC9\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Size table updated successfully
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param tableId Table identifier. (required)
     * @param sizeTablePutRequest Size table details (required)
     * @return ResponseEntity&lt;PublicTableDto&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<PublicTableDto> modifyTableUsingPUTWithHttpInfo(String tableId, SizeTablePutRequest sizeTablePutRequest) throws RestClientException {
        Object localVarPostBody = sizeTablePutRequest;
        
        // verify the required parameter 'tableId' is set
        if (tableId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'tableId' when calling modifyTableUsingPUT");
        }
        
        // verify the required parameter 'sizeTablePutRequest' is set
        if (sizeTablePutRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'sizeTablePutRequest' when calling modifyTableUsingPUT");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("tableId", tableId);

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

        ParameterizedTypeReference<PublicTableDto> localReturnType = new ParameterizedTypeReference<PublicTableDto>() {};
        return apiClient.invokeAPI("/sale/size-tables/{tableId}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
