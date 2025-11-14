package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.GeneralReport;
import com.hummerce.modules.allegroApi.model.OfferAutomaticPricingCommand;
import com.hummerce.modules.allegroApi.model.OfferChangeCommand;
import com.hummerce.modules.allegroApi.model.OfferPriceChangeCommand;
import com.hummerce.modules.allegroApi.model.OfferQuantityChangeCommand;
import com.hummerce.modules.allegroApi.model.TaskReport;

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
public class BatchOfferModificationApi {
    private ApiClient apiClient;

    public BatchOfferModificationApi() {
        this(new ApiClient());
    }

    public BatchOfferModificationApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Modification command summary
     * Use this resource to find out how many offers were edited within one {commandId}. You will receive a summary with a number of successfully edited offers. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#edycja-wielu-ofert-jednoczesnie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#editing-many-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.
     * <p><b>200</b> - report was generated and successfully returned
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Command not found
     * @param commandId Command identifier. (required)
     * @return GeneralReport
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public GeneralReport getGeneralReportUsingGET(String commandId) throws RestClientException {
        return getGeneralReportUsingGETWithHttpInfo(commandId).getBody();
    }

    /**
     * Modification command summary
     * Use this resource to find out how many offers were edited within one {commandId}. You will receive a summary with a number of successfully edited offers. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#edycja-wielu-ofert-jednoczesnie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#editing-many-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.
     * <p><b>200</b> - report was generated and successfully returned
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Command not found
     * @param commandId Command identifier. (required)
     * @return ResponseEntity&lt;GeneralReport&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<GeneralReport> getGeneralReportUsingGETWithHttpInfo(String commandId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'commandId' is set
        if (commandId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'commandId' when calling getGeneralReportUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("commandId", commandId);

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

        ParameterizedTypeReference<GeneralReport> localReturnType = new ParameterizedTypeReference<GeneralReport>() {};
        return apiClient.invokeAPI("/sale/offer-modification-commands/{commandId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Change price command summary
     * Returns status and summary of particular command execution. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#cena\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#price\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.
     * <p><b>200</b> - report was generated and successfully returned
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - Command not found
     * @param commandId Command identifier. (required)
     * @return GeneralReport
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public GeneralReport getPriceModificationCommandStatusUsingGET(String commandId) throws RestClientException {
        return getPriceModificationCommandStatusUsingGETWithHttpInfo(commandId).getBody();
    }

    /**
     * Change price command summary
     * Returns status and summary of particular command execution. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#cena\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#price\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.
     * <p><b>200</b> - report was generated and successfully returned
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - Command not found
     * @param commandId Command identifier. (required)
     * @return ResponseEntity&lt;GeneralReport&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<GeneralReport> getPriceModificationCommandStatusUsingGETWithHttpInfo(String commandId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'commandId' is set
        if (commandId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'commandId' when calling getPriceModificationCommandStatusUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("commandId", commandId);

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

        ParameterizedTypeReference<GeneralReport> localReturnType = new ParameterizedTypeReference<GeneralReport>() {};
        return apiClient.invokeAPI("/sale/offer-price-change-commands/{commandId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Change price command detailed report
     * Defaults: limit &#x3D; 100, offset &#x3D; 0. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#cena\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#price\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.
     * <p><b>200</b> - Task status successfully returned
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - Command not found
     * <p><b>422</b> - Unprocessable Entity
     * @param commandId Command identifier. (required)
     * @param limit The limit of elements in the response. (optional, default to 100)
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @return TaskReport
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public TaskReport getPriceModificationCommandTasksStatusesUsingGET(String commandId, Integer limit, Integer offset) throws RestClientException {
        return getPriceModificationCommandTasksStatusesUsingGETWithHttpInfo(commandId, limit, offset).getBody();
    }

    /**
     * Change price command detailed report
     * Defaults: limit &#x3D; 100, offset &#x3D; 0. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#cena\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#price\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.
     * <p><b>200</b> - Task status successfully returned
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - Command not found
     * <p><b>422</b> - Unprocessable Entity
     * @param commandId Command identifier. (required)
     * @param limit The limit of elements in the response. (optional, default to 100)
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @return ResponseEntity&lt;TaskReport&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<TaskReport> getPriceModificationCommandTasksStatusesUsingGETWithHttpInfo(String commandId, Integer limit, Integer offset) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'commandId' is set
        if (commandId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'commandId' when calling getPriceModificationCommandTasksStatusesUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("commandId", commandId);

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

        ParameterizedTypeReference<TaskReport> localReturnType = new ParameterizedTypeReference<TaskReport>() {};
        return apiClient.invokeAPI("/sale/offer-price-change-commands/{commandId}/tasks", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Change quantity command summary
     * Returns status and summary of the command. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#liczba-przedmiotow\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#quantity\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.
     * <p><b>200</b> - Report was generated and successfully returned
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - Command not found
     * @param commandId Command identifier. (required)
     * @return GeneralReport
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public GeneralReport getQuantityModificationCommandStatusUsingGET(String commandId) throws RestClientException {
        return getQuantityModificationCommandStatusUsingGETWithHttpInfo(commandId).getBody();
    }

    /**
     * Change quantity command summary
     * Returns status and summary of the command. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#liczba-przedmiotow\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#quantity\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.
     * <p><b>200</b> - Report was generated and successfully returned
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - Command not found
     * @param commandId Command identifier. (required)
     * @return ResponseEntity&lt;GeneralReport&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<GeneralReport> getQuantityModificationCommandStatusUsingGETWithHttpInfo(String commandId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'commandId' is set
        if (commandId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'commandId' when calling getQuantityModificationCommandStatusUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("commandId", commandId);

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

        ParameterizedTypeReference<GeneralReport> localReturnType = new ParameterizedTypeReference<GeneralReport>() {};
        return apiClient.invokeAPI("/sale/offer-quantity-change-commands/{commandId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Change quantity command detailed report
     * Defaults: limit &#x3D; 100, offset &#x3D; 0. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#liczba-przedmiotow\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#quantity\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.
     * <p><b>200</b> - Task status successfully returned
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - Command not found
     * <p><b>422</b> - Unprocessable Entity
     * @param commandId Command identifier. (required)
     * @param limit The limit of elements in the response. (optional, default to 100)
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @return TaskReport
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public TaskReport getQuantityModificationCommandTasksStatusesUsingGET(String commandId, Integer limit, Integer offset) throws RestClientException {
        return getQuantityModificationCommandTasksStatusesUsingGETWithHttpInfo(commandId, limit, offset).getBody();
    }

    /**
     * Change quantity command detailed report
     * Defaults: limit &#x3D; 100, offset &#x3D; 0. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#liczba-przedmiotow\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#quantity\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.
     * <p><b>200</b> - Task status successfully returned
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - Command not found
     * <p><b>422</b> - Unprocessable Entity
     * @param commandId Command identifier. (required)
     * @param limit The limit of elements in the response. (optional, default to 100)
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @return ResponseEntity&lt;TaskReport&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<TaskReport> getQuantityModificationCommandTasksStatusesUsingGETWithHttpInfo(String commandId, Integer limit, Integer offset) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'commandId' is set
        if (commandId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'commandId' when calling getQuantityModificationCommandTasksStatusesUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("commandId", commandId);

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

        ParameterizedTypeReference<TaskReport> localReturnType = new ParameterizedTypeReference<TaskReport>() {};
        return apiClient.invokeAPI("/sale/offer-quantity-change-commands/{commandId}/tasks", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Modification command detailed report
     * Use this resource to retrieve a detailed summary of changes introduced within one {commandId} (defaults: limit &#x3D; 100, offset &#x3D; 0). Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#edycja-wielu-ofert-jednoczesnie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#editing-many-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.
     * <p><b>200</b> - Task status successfully returned
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Command not found
     * <p><b>422</b> - Unprocessable Entity
     * @param commandId Command identifier. (required)
     * @param limit The limit of elements in the response. (optional, default to 100)
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @return TaskReport
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public TaskReport getTasksUsingGET(String commandId, Integer limit, Integer offset) throws RestClientException {
        return getTasksUsingGETWithHttpInfo(commandId, limit, offset).getBody();
    }

    /**
     * Modification command detailed report
     * Use this resource to retrieve a detailed summary of changes introduced within one {commandId} (defaults: limit &#x3D; 100, offset &#x3D; 0). Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#edycja-wielu-ofert-jednoczesnie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#editing-many-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.
     * <p><b>200</b> - Task status successfully returned
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Command not found
     * <p><b>422</b> - Unprocessable Entity
     * @param commandId Command identifier. (required)
     * @param limit The limit of elements in the response. (optional, default to 100)
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @return ResponseEntity&lt;TaskReport&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<TaskReport> getTasksUsingGETWithHttpInfo(String commandId, Integer limit, Integer offset) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'commandId' is set
        if (commandId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'commandId' when calling getTasksUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("commandId", commandId);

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

        ParameterizedTypeReference<TaskReport> localReturnType = new ParameterizedTypeReference<TaskReport>() {};
        return apiClient.invokeAPI("/sale/offer-modification-commands/{commandId}/tasks", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Automatic pricing command summary
     * Returns status and summary of the offer-price-automation-command. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#reguly-cenowe\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#pricing-rules\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.
     * <p><b>200</b> - report was generated and successfully returned
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Command not found
     * @param commandId Command identifier. (required)
     * @return GeneralReport
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public GeneralReport getofferAutomaticPricingModificationCommandStatusUsingGET(String commandId) throws RestClientException {
        return getofferAutomaticPricingModificationCommandStatusUsingGETWithHttpInfo(commandId).getBody();
    }

    /**
     * Automatic pricing command summary
     * Returns status and summary of the offer-price-automation-command. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#reguly-cenowe\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#pricing-rules\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.
     * <p><b>200</b> - report was generated and successfully returned
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Command not found
     * @param commandId Command identifier. (required)
     * @return ResponseEntity&lt;GeneralReport&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<GeneralReport> getofferAutomaticPricingModificationCommandStatusUsingGETWithHttpInfo(String commandId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'commandId' is set
        if (commandId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'commandId' when calling getofferAutomaticPricingModificationCommandStatusUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("commandId", commandId);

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

        ParameterizedTypeReference<GeneralReport> localReturnType = new ParameterizedTypeReference<GeneralReport>() {};
        return apiClient.invokeAPI("/sale/offer-price-automation-commands/{commandId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Automatic pricing command detailed report
     * Defaults: limit &#x3D; 100, offset &#x3D; 0. Returns status and report of the offer-price-automation-command. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#reguly-cenowe\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#pricing-rules\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.
     * <p><b>200</b> - Task status successfully returned
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Command not found
     * <p><b>422</b> - Unprocessable Entity
     * @param commandId Command identifier. (required)
     * @param limit The limit of elements in the response. (optional, default to 100)
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @return TaskReport
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public TaskReport getofferAutomaticPricingModificationCommandTasksStatusesUsingGET(String commandId, Integer limit, Integer offset) throws RestClientException {
        return getofferAutomaticPricingModificationCommandTasksStatusesUsingGETWithHttpInfo(commandId, limit, offset).getBody();
    }

    /**
     * Automatic pricing command detailed report
     * Defaults: limit &#x3D; 100, offset &#x3D; 0. Returns status and report of the offer-price-automation-command. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#reguly-cenowe\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#pricing-rules\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.
     * <p><b>200</b> - Task status successfully returned
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Command not found
     * <p><b>422</b> - Unprocessable Entity
     * @param commandId Command identifier. (required)
     * @param limit The limit of elements in the response. (optional, default to 100)
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @return ResponseEntity&lt;TaskReport&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<TaskReport> getofferAutomaticPricingModificationCommandTasksStatusesUsingGETWithHttpInfo(String commandId, Integer limit, Integer offset) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'commandId' is set
        if (commandId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'commandId' when calling getofferAutomaticPricingModificationCommandTasksStatusesUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("commandId", commandId);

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

        ParameterizedTypeReference<TaskReport> localReturnType = new ParameterizedTypeReference<TaskReport>() {};
        return apiClient.invokeAPI("/sale/offer-price-automation-commands/{commandId}/tasks", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Batch offer modification
     * Use this resource to modify multiple offers at once. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#edycja-wielu-ofert-jednoczesnie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#editing-many-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to 250 000 offer changes per hour or 9000 offer changes per minute - limit applies to a single user of the application.
     * <p><b>201</b> - Command was registered
     * <p><b>400</b> - Semantically incorrect request or provided conditions not correct
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>409</b> - Command id was already used
     * <p><b>422</b> - Unprocessable Entity
     * @param commandId Command identifier. (required)
     * @param offerChangeCommand offerChangeCommandDto (required)
     * @return GeneralReport
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public GeneralReport modificationCommandUsingPUT(String commandId, OfferChangeCommand offerChangeCommand) throws RestClientException {
        return modificationCommandUsingPUTWithHttpInfo(commandId, offerChangeCommand).getBody();
    }

    /**
     * Batch offer modification
     * Use this resource to modify multiple offers at once. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#edycja-wielu-ofert-jednoczesnie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#editing-many-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to 250 000 offer changes per hour or 9000 offer changes per minute - limit applies to a single user of the application.
     * <p><b>201</b> - Command was registered
     * <p><b>400</b> - Semantically incorrect request or provided conditions not correct
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>409</b> - Command id was already used
     * <p><b>422</b> - Unprocessable Entity
     * @param commandId Command identifier. (required)
     * @param offerChangeCommand offerChangeCommandDto (required)
     * @return ResponseEntity&lt;GeneralReport&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<GeneralReport> modificationCommandUsingPUTWithHttpInfo(String commandId, OfferChangeCommand offerChangeCommand) throws RestClientException {
        Object localVarPostBody = offerChangeCommand;
        
        // verify the required parameter 'commandId' is set
        if (commandId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'commandId' when calling modificationCommandUsingPUT");
        }
        
        // verify the required parameter 'offerChangeCommand' is set
        if (offerChangeCommand == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerChangeCommand' when calling modificationCommandUsingPUT");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("commandId", commandId);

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

        ParameterizedTypeReference<GeneralReport> localReturnType = new ParameterizedTypeReference<GeneralReport>() {};
        return apiClient.invokeAPI("/sale/offer-modification-commands/{commandId}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Batch offer automatic pricing rules modification
     * Use this resource to modify the automatic pricing rules of multiple offers at the same time. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#reguly-cenowe\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#pricing-rules\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to 150 000 offer changes per hour or 9000 offer changes per minute - limit applies to a single user of the application.
     * <p><b>201</b> - Command was registered
     * <p><b>400</b> - Semantically incorrect request or provided conditions not correct
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>409</b> - Command id was already used
     * <p><b>422</b> - Unprocessable Entity
     * @param offerAutomaticPricingCommand OfferAutomaticPricingCommand (required)
     * @return GeneralReport
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public GeneralReport offerAutomaticPricingModificationCommandUsingPOST(OfferAutomaticPricingCommand offerAutomaticPricingCommand) throws RestClientException {
        return offerAutomaticPricingModificationCommandUsingPOSTWithHttpInfo(offerAutomaticPricingCommand).getBody();
    }

    /**
     * Batch offer automatic pricing rules modification
     * Use this resource to modify the automatic pricing rules of multiple offers at the same time. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#reguly-cenowe\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#pricing-rules\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to 150 000 offer changes per hour or 9000 offer changes per minute - limit applies to a single user of the application.
     * <p><b>201</b> - Command was registered
     * <p><b>400</b> - Semantically incorrect request or provided conditions not correct
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>409</b> - Command id was already used
     * <p><b>422</b> - Unprocessable Entity
     * @param offerAutomaticPricingCommand OfferAutomaticPricingCommand (required)
     * @return ResponseEntity&lt;GeneralReport&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<GeneralReport> offerAutomaticPricingModificationCommandUsingPOSTWithHttpInfo(OfferAutomaticPricingCommand offerAutomaticPricingCommand) throws RestClientException {
        Object localVarPostBody = offerAutomaticPricingCommand;
        
        // verify the required parameter 'offerAutomaticPricingCommand' is set
        if (offerAutomaticPricingCommand == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerAutomaticPricingCommand' when calling offerAutomaticPricingModificationCommandUsingPOST");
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

        ParameterizedTypeReference<GeneralReport> localReturnType = new ParameterizedTypeReference<GeneralReport>() {};
        return apiClient.invokeAPI("/sale/offer-price-automation-commands", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Batch offer price modification
     * Change price of offers. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#cena\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#price\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to 150 000 offer changes per hour or 9000 offer changes per minute - limit applies to a single user of the application.
     * <p><b>201</b> - Command was registered
     * <p><b>400</b> - Semantically incorrect request or provided conditions not correct
     * <p><b>401</b> - Unauthorized
     * <p><b>409</b> - Command id was already used
     * <p><b>422</b> - Unprocessable Entity
     * @param commandId Command identifier. (required)
     * @param offerPriceChangeCommand offerPriceChangeCommandDto (required)
     * @return GeneralReport
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public GeneralReport priceModificationCommandUsingPUT(String commandId, OfferPriceChangeCommand offerPriceChangeCommand) throws RestClientException {
        return priceModificationCommandUsingPUTWithHttpInfo(commandId, offerPriceChangeCommand).getBody();
    }

    /**
     * Batch offer price modification
     * Change price of offers. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#cena\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#price\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to 150 000 offer changes per hour or 9000 offer changes per minute - limit applies to a single user of the application.
     * <p><b>201</b> - Command was registered
     * <p><b>400</b> - Semantically incorrect request or provided conditions not correct
     * <p><b>401</b> - Unauthorized
     * <p><b>409</b> - Command id was already used
     * <p><b>422</b> - Unprocessable Entity
     * @param commandId Command identifier. (required)
     * @param offerPriceChangeCommand offerPriceChangeCommandDto (required)
     * @return ResponseEntity&lt;GeneralReport&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<GeneralReport> priceModificationCommandUsingPUTWithHttpInfo(String commandId, OfferPriceChangeCommand offerPriceChangeCommand) throws RestClientException {
        Object localVarPostBody = offerPriceChangeCommand;
        
        // verify the required parameter 'commandId' is set
        if (commandId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'commandId' when calling priceModificationCommandUsingPUT");
        }
        
        // verify the required parameter 'offerPriceChangeCommand' is set
        if (offerPriceChangeCommand == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerPriceChangeCommand' when calling priceModificationCommandUsingPUT");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("commandId", commandId);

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

        ParameterizedTypeReference<GeneralReport> localReturnType = new ParameterizedTypeReference<GeneralReport>() {};
        return apiClient.invokeAPI("/sale/offer-price-change-commands/{commandId}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Batch offer quantity modification
     * Change quantity of multiple offers. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#liczba-przedmiotow\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#quantity\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to 250 000 offer changes per hour or 9000 offer changes per minute - limit applies to a single user of the application.
     * <p><b>201</b> - Command was registered
     * <p><b>400</b> - Semantically incorrect request or provided conditions not correct
     * <p><b>401</b> - Unauthorized
     * <p><b>409</b> - Command id was already used
     * <p><b>422</b> - Unprocessable Entity
     * @param commandId Command identifier. (required)
     * @param offerQuantityChangeCommand offerQuantityChangeCommandDto (required)
     * @return GeneralReport
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public GeneralReport quantityModificationCommandUsingPUT(String commandId, OfferQuantityChangeCommand offerQuantityChangeCommand) throws RestClientException {
        return quantityModificationCommandUsingPUTWithHttpInfo(commandId, offerQuantityChangeCommand).getBody();
    }

    /**
     * Batch offer quantity modification
     * Change quantity of multiple offers. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#liczba-przedmiotow\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#quantity\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to 250 000 offer changes per hour or 9000 offer changes per minute - limit applies to a single user of the application.
     * <p><b>201</b> - Command was registered
     * <p><b>400</b> - Semantically incorrect request or provided conditions not correct
     * <p><b>401</b> - Unauthorized
     * <p><b>409</b> - Command id was already used
     * <p><b>422</b> - Unprocessable Entity
     * @param commandId Command identifier. (required)
     * @param offerQuantityChangeCommand offerQuantityChangeCommandDto (required)
     * @return ResponseEntity&lt;GeneralReport&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<GeneralReport> quantityModificationCommandUsingPUTWithHttpInfo(String commandId, OfferQuantityChangeCommand offerQuantityChangeCommand) throws RestClientException {
        Object localVarPostBody = offerQuantityChangeCommand;
        
        // verify the required parameter 'commandId' is set
        if (commandId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'commandId' when calling quantityModificationCommandUsingPUT");
        }
        
        // verify the required parameter 'offerQuantityChangeCommand' is set
        if (offerQuantityChangeCommand == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerQuantityChangeCommand' when calling quantityModificationCommandUsingPUT");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("commandId", commandId);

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

        ParameterizedTypeReference<GeneralReport> localReturnType = new ParameterizedTypeReference<GeneralReport>() {};
        return apiClient.invokeAPI("/sale/offer-quantity-change-commands/{commandId}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
