package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.ErrorsHolder;
import com.hummerce.modules.allegroApi.model.Pos;
import com.hummerce.modules.allegroApi.model.SearchResult;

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
public class PointsOfServiceApi {
    private ApiClient apiClient;

    public PointsOfServiceApi() {
        this(new ApiClient());
    }

    public PointsOfServiceApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Create a point of service
     * Use this resource to create a point of service. Read more: &lt;a href&#x3D;\&quot;../../news/punkty-odbioru-osobistego-8dmlj8qk7ik\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/points-of-service-Rdoz09ZE7sW\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Created
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>409</b> - Conflict - similar Point of Service already exists. Url of the existing POS is provided in the HTTP Location header field of the response.
     * <p><b>422</b> - Unprocessable Entity
     * @param pos Point of service (required)
     * @return Pos
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public Pos createPOSUsingPOST(Pos pos) throws RestClientException {
        return createPOSUsingPOSTWithHttpInfo(pos).getBody();
    }

    /**
     * Create a point of service
     * Use this resource to create a point of service. Read more: &lt;a href&#x3D;\&quot;../../news/punkty-odbioru-osobistego-8dmlj8qk7ik\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/points-of-service-Rdoz09ZE7sW\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Created
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>409</b> - Conflict - similar Point of Service already exists. Url of the existing POS is provided in the HTTP Location header field of the response.
     * <p><b>422</b> - Unprocessable Entity
     * @param pos Point of service (required)
     * @return ResponseEntity&lt;Pos&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Pos> createPOSUsingPOSTWithHttpInfo(Pos pos) throws RestClientException {
        Object localVarPostBody = pos;
        
        // verify the required parameter 'pos' is set
        if (pos == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'pos' when calling createPOSUsingPOST");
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

        ParameterizedTypeReference<Pos> localReturnType = new ParameterizedTypeReference<Pos>() {};
        return apiClient.invokeAPI("/points-of-service", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Delete a point of service
     * Use this resource to delete a point of service. Read more: &lt;a href&#x3D;\&quot;../../news/punkty-odbioru-osobistego-8dmlj8qk7ik\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/points-of-service-Rdoz09ZE7sW\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>204</b> - No content
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param id Point of service ID. (required)
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public void deletePOSUsingDELETE(String id) throws RestClientException {
        deletePOSUsingDELETEWithHttpInfo(id);
    }

    /**
     * Delete a point of service
     * Use this resource to delete a point of service. Read more: &lt;a href&#x3D;\&quot;../../news/punkty-odbioru-osobistego-8dmlj8qk7ik\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/points-of-service-Rdoz09ZE7sW\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>204</b> - No content
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param id Point of service ID. (required)
     * @return ResponseEntity&lt;Void&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Void> deletePOSUsingDELETEWithHttpInfo(String id) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'id' when calling deletePOSUsingDELETE");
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

        ParameterizedTypeReference<Void> localReturnType = new ParameterizedTypeReference<Void>() {};
        return apiClient.invokeAPI("/points-of-service/{id}", HttpMethod.DELETE, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the details of a point of service
     * Use this resource to get a details of a point of service for a given ID. Read more: &lt;a href&#x3D;\&quot;../../news/punkty-odbioru-osobistego-8dmlj8qk7ik\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/points-of-service-Rdoz09ZE7sW\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param id Point of service ID. (required)
     * @return Pos
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public Pos getPOSDataUsingGET(String id) throws RestClientException {
        return getPOSDataUsingGETWithHttpInfo(id).getBody();
    }

    /**
     * Get the details of a point of service
     * Use this resource to get a details of a point of service for a given ID. Read more: &lt;a href&#x3D;\&quot;../../news/punkty-odbioru-osobistego-8dmlj8qk7ik\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/points-of-service-Rdoz09ZE7sW\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param id Point of service ID. (required)
     * @return ResponseEntity&lt;Pos&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Pos> getPOSDataUsingGETWithHttpInfo(String id) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'id' when calling getPOSDataUsingGET");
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

        ParameterizedTypeReference<Pos> localReturnType = new ParameterizedTypeReference<Pos>() {};
        return apiClient.invokeAPI("/points-of-service/{id}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the user&#39;s points of service
     * Use this resource to get a list of points of service by seller ID. Read more: &lt;a href&#x3D;\&quot;../../news/punkty-odbioru-osobistego-8dmlj8qk7ik\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/points-of-service-Rdoz09ZE7sW\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - Not Found
     * @param sellerId User identifier. (required)
     * @param countryCode Country code identifier in ISO format. In case of incorrect or unsupported country code, empty list is returned. If missing, list of all defined points is returned. If present, correct and supported, list of all points with given country code for the user is returned. (optional)
     * @return SearchResult
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public SearchResult getPOSListUsingGET(String sellerId, String countryCode) throws RestClientException {
        return getPOSListUsingGETWithHttpInfo(sellerId, countryCode).getBody();
    }

    /**
     * Get the user&#39;s points of service
     * Use this resource to get a list of points of service by seller ID. Read more: &lt;a href&#x3D;\&quot;../../news/punkty-odbioru-osobistego-8dmlj8qk7ik\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/points-of-service-Rdoz09ZE7sW\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - Not Found
     * @param sellerId User identifier. (required)
     * @param countryCode Country code identifier in ISO format. In case of incorrect or unsupported country code, empty list is returned. If missing, list of all defined points is returned. If present, correct and supported, list of all points with given country code for the user is returned. (optional)
     * @return ResponseEntity&lt;SearchResult&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<SearchResult> getPOSListUsingGETWithHttpInfo(String sellerId, String countryCode) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'sellerId' is set
        if (sellerId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'sellerId' when calling getPOSListUsingGET");
        }
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "seller.id", sellerId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "countryCode", countryCode));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<SearchResult> localReturnType = new ParameterizedTypeReference<SearchResult>() {};
        return apiClient.invokeAPI("/points-of-service", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Modify a point of service
     * Use this resource to modify a point of service. Read more: &lt;a href&#x3D;\&quot;../../news/punkty-odbioru-osobistego-8dmlj8qk7ik\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/points-of-service-Rdoz09ZE7sW\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>409</b> - Conflict - similar Point of Service already exists. Url of the existing POS is provided in the HTTP Location header field of the response.
     * <p><b>422</b> - Unprocessable Entity
     * @param id Point of service ID. Must match values with &#39;id&#39; property from the body. (required)
     * @param pos Point of service (required)
     * @return Pos
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public Pos modifyPOSUsingPUT(String id, Pos pos) throws RestClientException {
        return modifyPOSUsingPUTWithHttpInfo(id, pos).getBody();
    }

    /**
     * Modify a point of service
     * Use this resource to modify a point of service. Read more: &lt;a href&#x3D;\&quot;../../news/punkty-odbioru-osobistego-8dmlj8qk7ik\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/points-of-service-Rdoz09ZE7sW\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>409</b> - Conflict - similar Point of Service already exists. Url of the existing POS is provided in the HTTP Location header field of the response.
     * <p><b>422</b> - Unprocessable Entity
     * @param id Point of service ID. Must match values with &#39;id&#39; property from the body. (required)
     * @param pos Point of service (required)
     * @return ResponseEntity&lt;Pos&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Pos> modifyPOSUsingPUTWithHttpInfo(String id, Pos pos) throws RestClientException {
        Object localVarPostBody = pos;
        
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'id' when calling modifyPOSUsingPUT");
        }
        
        // verify the required parameter 'pos' is set
        if (pos == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'pos' when calling modifyPOSUsingPUT");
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
        final String[] localVarContentTypes = { 
            "application/vnd.allegro.public.v1+json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<Pos> localReturnType = new ParameterizedTypeReference<Pos>() {};
        return apiClient.invokeAPI("/points-of-service/{id}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
