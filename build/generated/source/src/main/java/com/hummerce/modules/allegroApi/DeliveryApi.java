package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.AuthError;
import com.hummerce.modules.allegroApi.model.DeliverySettingsRequest;
import com.hummerce.modules.allegroApi.model.DeliverySettingsResponse;
import com.hummerce.modules.allegroApi.model.ErrorsHolder;
import com.hummerce.modules.allegroApi.model.GetListOfDeliveryMethodsUsingGET200Response;
import com.hummerce.modules.allegroApi.model.GetListOfShippingRatestUsingGET200Response;
import com.hummerce.modules.allegroApi.model.GetShippingRatesSetUsingGET200Response;
import com.hummerce.modules.allegroApi.model.ShippingRatesSet;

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
public class DeliveryApi {
    private ApiClient apiClient;

    public DeliveryApi() {
        this(new ApiClient());
    }

    public DeliveryApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Create a new shipping rates set
     * Use this resource to create a new seller&#39;s shipping rates set. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#jak-dodac-cennik-dostaw\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#how-to-add-shipping-rates\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - OK
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Authentication required
     * <p><b>422</b> - The user has reached the limit of shipping rates sets. Information on the limit will be returned in the error message.
     * @param shippingRatesSet Shipping rates set (required)
     * @return ShippingRatesSet
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ShippingRatesSet createShippingRatesSetUsingPOST(ShippingRatesSet shippingRatesSet) throws RestClientException {
        return createShippingRatesSetUsingPOSTWithHttpInfo(shippingRatesSet).getBody();
    }

    /**
     * Create a new shipping rates set
     * Use this resource to create a new seller&#39;s shipping rates set. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#jak-dodac-cennik-dostaw\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#how-to-add-shipping-rates\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - OK
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Authentication required
     * <p><b>422</b> - The user has reached the limit of shipping rates sets. Information on the limit will be returned in the error message.
     * @param shippingRatesSet Shipping rates set (required)
     * @return ResponseEntity&lt;ShippingRatesSet&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<ShippingRatesSet> createShippingRatesSetUsingPOSTWithHttpInfo(ShippingRatesSet shippingRatesSet) throws RestClientException {
        Object localVarPostBody = shippingRatesSet;
        
        // verify the required parameter 'shippingRatesSet' is set
        if (shippingRatesSet == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'shippingRatesSet' when calling createShippingRatesSetUsingPOST");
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

        ParameterizedTypeReference<ShippingRatesSet> localReturnType = new ParameterizedTypeReference<ShippingRatesSet>() {};
        return apiClient.invokeAPI("/sale/shipping-rates", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the list of delivery methods
     * Use this resource to get a list of all delivery methods currently available on the platform, as well as those that have already been discontinued. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#jak-dodac-cennik-dostaw\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#how-to-add-shipping-rates\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Authentication required.
     * @param marketplace Allows to filter delivery methods by marketplace id. (optional)
     * @return GetListOfDeliveryMethodsUsingGET200Response
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public GetListOfDeliveryMethodsUsingGET200Response getListOfDeliveryMethodsUsingGET(String marketplace) throws RestClientException {
        return getListOfDeliveryMethodsUsingGETWithHttpInfo(marketplace).getBody();
    }

    /**
     * Get the list of delivery methods
     * Use this resource to get a list of all delivery methods currently available on the platform, as well as those that have already been discontinued. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#jak-dodac-cennik-dostaw\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#how-to-add-shipping-rates\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Authentication required.
     * @param marketplace Allows to filter delivery methods by marketplace id. (optional)
     * @return ResponseEntity&lt;GetListOfDeliveryMethodsUsingGET200Response&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<GetListOfDeliveryMethodsUsingGET200Response> getListOfDeliveryMethodsUsingGETWithHttpInfo(String marketplace) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "marketplace", marketplace));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user", "bearer-token-for-application" };

        ParameterizedTypeReference<GetListOfDeliveryMethodsUsingGET200Response> localReturnType = new ParameterizedTypeReference<GetListOfDeliveryMethodsUsingGET200Response>() {};
        return apiClient.invokeAPI("/sale/delivery-methods", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the user&#39;s shipping rates
     * Use this resource to get a list of seller&#39;s shipping rates. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#jak-pobrac-cennik-dostaw\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#how-to-retrieve-shipping-rates\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Authentication required
     * <p><b>403</b> - Unauthorized
     * @param marketplace Allows to filter shipping rates by marketplace that they are qualified for. (optional)
     * @return GetListOfShippingRatestUsingGET200Response
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public GetListOfShippingRatestUsingGET200Response getListOfShippingRatestUsingGET(String marketplace) throws RestClientException {
        return getListOfShippingRatestUsingGETWithHttpInfo(marketplace).getBody();
    }

    /**
     * Get the user&#39;s shipping rates
     * Use this resource to get a list of seller&#39;s shipping rates. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#jak-pobrac-cennik-dostaw\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#how-to-retrieve-shipping-rates\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Authentication required
     * <p><b>403</b> - Unauthorized
     * @param marketplace Allows to filter shipping rates by marketplace that they are qualified for. (optional)
     * @return ResponseEntity&lt;GetListOfShippingRatestUsingGET200Response&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<GetListOfShippingRatestUsingGET200Response> getListOfShippingRatestUsingGETWithHttpInfo(String marketplace) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "marketplace", marketplace));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<GetListOfShippingRatestUsingGET200Response> localReturnType = new ParameterizedTypeReference<GetListOfShippingRatestUsingGET200Response>() {};
        return apiClient.invokeAPI("/sale/shipping-rates", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the user&#39;s delivery settings
     * Use this resource to get the delivery settings declared by the seller. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#jak-pobrac-ustawienia-dostawy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#how-to-get-delivery-settings\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Authentication required.
     * <p><b>403</b> - Forbidden - not allowed to access user data.
     * <p><b>422</b> - Unprocessable Entity - not supported marketplace.
     * @param marketplaceId Marketplace for which delivery settings will be returned. By default (if the marketplace parameter is not set) the marketplace on which the seller has registered is used. However, we recommend that the marketplace.id query parameter should always be explicitly set. (optional)
     * @return DeliverySettingsResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public DeliverySettingsResponse getSaleDeliverySettings(String marketplaceId) throws RestClientException {
        return getSaleDeliverySettingsWithHttpInfo(marketplaceId).getBody();
    }

    /**
     * Get the user&#39;s delivery settings
     * Use this resource to get the delivery settings declared by the seller. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#jak-pobrac-ustawienia-dostawy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#how-to-get-delivery-settings\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Authentication required.
     * <p><b>403</b> - Forbidden - not allowed to access user data.
     * <p><b>422</b> - Unprocessable Entity - not supported marketplace.
     * @param marketplaceId Marketplace for which delivery settings will be returned. By default (if the marketplace parameter is not set) the marketplace on which the seller has registered is used. However, we recommend that the marketplace.id query parameter should always be explicitly set. (optional)
     * @return ResponseEntity&lt;DeliverySettingsResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<DeliverySettingsResponse> getSaleDeliverySettingsWithHttpInfo(String marketplaceId) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "marketplace.id", marketplaceId));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<DeliverySettingsResponse> localReturnType = new ParameterizedTypeReference<DeliverySettingsResponse>() {};
        return apiClient.invokeAPI("/sale/delivery-settings", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the details of a shipping rates set
     * Use this resource to get details of the given shipping rates set. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#jak-pobrac-cennik-dostaw\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#how-to-retrieve-shipping-rates\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Authentication required
     * <p><b>403</b> - Unauthorized
     * <p><b>404</b> - Shipping rates set with given ID not found
     * @param id Shipping rates set identifier. (required)
     * @return GetShippingRatesSetUsingGET200Response
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public GetShippingRatesSetUsingGET200Response getShippingRatesSetUsingGET(String id) throws RestClientException {
        return getShippingRatesSetUsingGETWithHttpInfo(id).getBody();
    }

    /**
     * Get the details of a shipping rates set
     * Use this resource to get details of the given shipping rates set. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#jak-pobrac-cennik-dostaw\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#how-to-retrieve-shipping-rates\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Authentication required
     * <p><b>403</b> - Unauthorized
     * <p><b>404</b> - Shipping rates set with given ID not found
     * @param id Shipping rates set identifier. (required)
     * @return ResponseEntity&lt;GetShippingRatesSetUsingGET200Response&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<GetShippingRatesSetUsingGET200Response> getShippingRatesSetUsingGETWithHttpInfo(String id) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'id' when calling getShippingRatesSetUsingGET");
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

        ParameterizedTypeReference<GetShippingRatesSetUsingGET200Response> localReturnType = new ParameterizedTypeReference<GetShippingRatesSetUsingGET200Response>() {};
        return apiClient.invokeAPI("/sale/shipping-rates/{id}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Edit a user&#39;s shipping rates set
     * Use this resource to edit a new seller&#39;s shipping rates set. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#jak-edytowac-cennik-dostaw\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#how-to-modify-shipping-rates\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Authentication required
     * <p><b>403</b> - Unauthorized
     * <p><b>404</b> - Set with given id does not exist
     * <p><b>422</b> - Unprocessable Entity.
     * @param id Shipping rates set identifier. (required)
     * @param shippingRatesSet Shipping rates set (required)
     * @return ShippingRatesSet
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ShippingRatesSet modifyShippingRatesSetUsingPUT(String id, ShippingRatesSet shippingRatesSet) throws RestClientException {
        return modifyShippingRatesSetUsingPUTWithHttpInfo(id, shippingRatesSet).getBody();
    }

    /**
     * Edit a user&#39;s shipping rates set
     * Use this resource to edit a new seller&#39;s shipping rates set. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#jak-edytowac-cennik-dostaw\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#how-to-modify-shipping-rates\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Authentication required
     * <p><b>403</b> - Unauthorized
     * <p><b>404</b> - Set with given id does not exist
     * <p><b>422</b> - Unprocessable Entity.
     * @param id Shipping rates set identifier. (required)
     * @param shippingRatesSet Shipping rates set (required)
     * @return ResponseEntity&lt;ShippingRatesSet&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<ShippingRatesSet> modifyShippingRatesSetUsingPUTWithHttpInfo(String id, ShippingRatesSet shippingRatesSet) throws RestClientException {
        Object localVarPostBody = shippingRatesSet;
        
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'id' when calling modifyShippingRatesSetUsingPUT");
        }
        
        // verify the required parameter 'shippingRatesSet' is set
        if (shippingRatesSet == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'shippingRatesSet' when calling modifyShippingRatesSetUsingPUT");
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

        ParameterizedTypeReference<ShippingRatesSet> localReturnType = new ParameterizedTypeReference<ShippingRatesSet>() {};
        return apiClient.invokeAPI("/sale/shipping-rates/{id}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Modify the user&#39;s delivery settings
     * Use this resource to modify the delivery settings declared by the seller. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#jak-edytowac-ustawienia-dostawy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#how-to-edit-delivery-settings\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Authentication required.
     * <p><b>403</b> - Forbidden - not allowed to access user data.
     * <p><b>422</b> - Unprocessable Entity - wrong amount, wrong currency, wrong join policy strategy, unsupported marketplace, attempt to modify marketplace allegro-business-* - modifying the settings for such a marketplace should be done by modifying the allegro-* marketplace.
     * @param deliverySettingsRequest Delivery settings set (required)
     * @return DeliverySettingsResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public DeliverySettingsResponse putSaleDeliverySettings(DeliverySettingsRequest deliverySettingsRequest) throws RestClientException {
        return putSaleDeliverySettingsWithHttpInfo(deliverySettingsRequest).getBody();
    }

    /**
     * Modify the user&#39;s delivery settings
     * Use this resource to modify the delivery settings declared by the seller. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#jak-edytowac-ustawienia-dostawy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#how-to-edit-delivery-settings\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Authentication required.
     * <p><b>403</b> - Forbidden - not allowed to access user data.
     * <p><b>422</b> - Unprocessable Entity - wrong amount, wrong currency, wrong join policy strategy, unsupported marketplace, attempt to modify marketplace allegro-business-* - modifying the settings for such a marketplace should be done by modifying the allegro-* marketplace.
     * @param deliverySettingsRequest Delivery settings set (required)
     * @return ResponseEntity&lt;DeliverySettingsResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<DeliverySettingsResponse> putSaleDeliverySettingsWithHttpInfo(DeliverySettingsRequest deliverySettingsRequest) throws RestClientException {
        Object localVarPostBody = deliverySettingsRequest;
        
        // verify the required parameter 'deliverySettingsRequest' is set
        if (deliverySettingsRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'deliverySettingsRequest' when calling putSaleDeliverySettings");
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

        ParameterizedTypeReference<DeliverySettingsResponse> localReturnType = new ParameterizedTypeReference<DeliverySettingsResponse>() {};
        return apiClient.invokeAPI("/sale/delivery-settings", HttpMethod.PUT, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
