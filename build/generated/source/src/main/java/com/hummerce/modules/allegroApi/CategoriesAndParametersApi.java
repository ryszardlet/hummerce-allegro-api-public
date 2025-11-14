package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.AuthError;
import com.hummerce.modules.allegroApi.model.CategoriesDto;
import com.hummerce.modules.allegroApi.model.CategoryDto;
import com.hummerce.modules.allegroApi.model.CategoryEventsResponse;
import com.hummerce.modules.allegroApi.model.CategoryParameterList;
import com.hummerce.modules.allegroApi.model.CategoryParametersScheduledChangesResponse;
import com.hummerce.modules.allegroApi.model.CategorySuggestionResponse;
import com.hummerce.modules.allegroApi.model.ErrorsHolder;
import java.time.OffsetDateTime;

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
public class CategoriesAndParametersApi {
    private ApiClient apiClient;

    public CategoriesAndParametersApi() {
        this(new ApiClient());
    }

    public CategoriesAndParametersApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Get categories suggestions
     * Use this resource to receive suggested categories for given phrase. This resource is rate limited to 5 requests per second. Read more: &lt;a href&#x3D;\&quot;../../news/udostepnilismy-nowy-zasob-dzieki-ktoremu-sprawdzisz-sugerowane-kategorie-dla-podanej-frazy-4RAl9jwX1FW\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/we-have-introduced-a-new-resource-that-allows-you-to-retrieve-the-suggested-categories-for-the-given-phrase-v8Wdy1EOyF0\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Category suggestion returned successfully.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>406</b> - Not Acceptable
     * <p><b>422</b> - Unprocessable Entity
     * @param name Product name for which you want to get suggested categories. (required)
     * @return CategorySuggestionResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public CategorySuggestionResponse categorySuggestionUsingGET(String name) throws RestClientException {
        return categorySuggestionUsingGETWithHttpInfo(name).getBody();
    }

    /**
     * Get categories suggestions
     * Use this resource to receive suggested categories for given phrase. This resource is rate limited to 5 requests per second. Read more: &lt;a href&#x3D;\&quot;../../news/udostepnilismy-nowy-zasob-dzieki-ktoremu-sprawdzisz-sugerowane-kategorie-dla-podanej-frazy-4RAl9jwX1FW\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/we-have-introduced-a-new-resource-that-allows-you-to-retrieve-the-suggested-categories-for-the-given-phrase-v8Wdy1EOyF0\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Category suggestion returned successfully.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>406</b> - Not Acceptable
     * <p><b>422</b> - Unprocessable Entity
     * @param name Product name for which you want to get suggested categories. (required)
     * @return ResponseEntity&lt;CategorySuggestionResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<CategorySuggestionResponse> categorySuggestionUsingGETWithHttpInfo(String name) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'name' is set
        if (name == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'name' when calling categorySuggestionUsingGET");
        }
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "name", name));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<CategorySuggestionResponse> localReturnType = new ParameterizedTypeReference<CategorySuggestionResponse>() {};
        return apiClient.invokeAPI("/sale/matching-categories", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get IDs of Allegro categories
     * Use this resource to traverse the Allegro categories tree. It returns the list of the given category&#39;s children or a list of the main Allegro categories. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#uzupelnij-kategorie-i-parametry\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#provide-category-and-parameters\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - The list of categories returned successfully.
     * <p><b>404</b> - The category with the given ID does not exist.
     * @param parentId The ID of the category which children should be returned. If omitted, the list of main Allegro categories will be returned. (optional, default to 954b95b6-43cf-4104-8354-dea4d9b10ddf)
     * @return CategoriesDto
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public CategoriesDto getCategoriesUsingGET(String parentId) throws RestClientException {
        return getCategoriesUsingGETWithHttpInfo(parentId).getBody();
    }

    /**
     * Get IDs of Allegro categories
     * Use this resource to traverse the Allegro categories tree. It returns the list of the given category&#39;s children or a list of the main Allegro categories. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#uzupelnij-kategorie-i-parametry\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#provide-category-and-parameters\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - The list of categories returned successfully.
     * <p><b>404</b> - The category with the given ID does not exist.
     * @param parentId The ID of the category which children should be returned. If omitted, the list of main Allegro categories will be returned. (optional, default to 954b95b6-43cf-4104-8354-dea4d9b10ddf)
     * @return ResponseEntity&lt;CategoriesDto&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<CategoriesDto> getCategoriesUsingGETWithHttpInfo(String parentId) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "parent.id", parentId));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user", "bearer-token-for-application" };

        ParameterizedTypeReference<CategoriesDto> localReturnType = new ParameterizedTypeReference<CategoriesDto>() {};
        return apiClient.invokeAPI("/sale/categories", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get changes in categories
     * Use this resource to get information about changes in categories. It returns changes that occurred in the last 3 months. At present we support the following changes:   - CATEGORY_CREATED - new category was created.   - CATEGORY_RENAMED - category name has been changed.   - CATEGORY_MOVED - category has been moved to a different place in category tree, category parent id field is changed.   - CATEGORY_DELETED - category is no longer available, category from redirectCategory field should be used instead.    Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#dziennik-zmian-w-kategoriach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#event-journal-in-categories\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - The list of category changes returned successfully
     * <p><b>400</b> - Invalid parameters supplied in the request.
     * <p><b>401</b> - Unauthorized
     * @param from The ID of the last seen event. Changes that occurred after the given event will be returned. (optional)
     * @param limit The number of events that will be returned in the response. (optional, default to 100)
     * @param type The types of events that will be returned in the response. All types of events are returned by default. (optional)
     * @return CategoryEventsResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public CategoryEventsResponse getCategoryEventsUsingGET1(String from, Integer limit, List<String> type) throws RestClientException {
        return getCategoryEventsUsingGET1WithHttpInfo(from, limit, type).getBody();
    }

    /**
     * Get changes in categories
     * Use this resource to get information about changes in categories. It returns changes that occurred in the last 3 months. At present we support the following changes:   - CATEGORY_CREATED - new category was created.   - CATEGORY_RENAMED - category name has been changed.   - CATEGORY_MOVED - category has been moved to a different place in category tree, category parent id field is changed.   - CATEGORY_DELETED - category is no longer available, category from redirectCategory field should be used instead.    Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#dziennik-zmian-w-kategoriach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#event-journal-in-categories\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - The list of category changes returned successfully
     * <p><b>400</b> - Invalid parameters supplied in the request.
     * <p><b>401</b> - Unauthorized
     * @param from The ID of the last seen event. Changes that occurred after the given event will be returned. (optional)
     * @param limit The number of events that will be returned in the response. (optional, default to 100)
     * @param type The types of events that will be returned in the response. All types of events are returned by default. (optional)
     * @return ResponseEntity&lt;CategoryEventsResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<CategoryEventsResponse> getCategoryEventsUsingGET1WithHttpInfo(String from, Integer limit, List<String> type) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "from", from));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(ApiClient.CollectionFormat.valueOf("multi".toUpperCase(Locale.ROOT)), "type", type));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json", "application/json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user", "bearer-token-for-application" };

        ParameterizedTypeReference<CategoryEventsResponse> localReturnType = new ParameterizedTypeReference<CategoryEventsResponse>() {};
        return apiClient.invokeAPI("/sale/category-events", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get planned changes in category parameters
     * Use this resource to get information about planned changes in category parameters. Please note that in some cases, the returned events may finally not happen in the future. At present we support the following changes: - REQUIREMENT_CHANGE - the parameter will be required in the category. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-sprawdzic-przyszle-zmiany-w-parametrach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-check-future-changes-in-parameters\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Category parameters changes returned successfully.
     * <p><b>400</b> - Invalid parameters supplied in the request.
     * <p><b>401</b> - Unauthorized
     * @param scheduledForGte The minimum date and time from which the change will be effective from in ISO 8601 format. Should be greater than the current date time and less than 3 months from the current date. (optional)
     * @param scheduledForLte The maximum date and time from which the change will be effective from in ISO 8601 format. Should be greater than the current date time and less than 3 months from the current date. (optional)
     * @param scheduledAtGte The minimum date and time at which the change was scheduled in ISO 8601 format. (optional)
     * @param scheduledAtLte The maximum date and time at which the change was scheduled in ISO 8601 format. (optional)
     * @param type The types of changes that will be returned in the response. All types of changes are returned by default. (optional)
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @param limit The limit of elements in the response. (optional, default to 100)
     * @return CategoryParametersScheduledChangesResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public CategoryParametersScheduledChangesResponse getCategoryParametersScheduledChangesUsingGET1(OffsetDateTime scheduledForGte, OffsetDateTime scheduledForLte, OffsetDateTime scheduledAtGte, OffsetDateTime scheduledAtLte, List<String> type, Integer offset, Integer limit) throws RestClientException {
        return getCategoryParametersScheduledChangesUsingGET1WithHttpInfo(scheduledForGte, scheduledForLte, scheduledAtGte, scheduledAtLte, type, offset, limit).getBody();
    }

    /**
     * Get planned changes in category parameters
     * Use this resource to get information about planned changes in category parameters. Please note that in some cases, the returned events may finally not happen in the future. At present we support the following changes: - REQUIREMENT_CHANGE - the parameter will be required in the category. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-sprawdzic-przyszle-zmiany-w-parametrach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-check-future-changes-in-parameters\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Category parameters changes returned successfully.
     * <p><b>400</b> - Invalid parameters supplied in the request.
     * <p><b>401</b> - Unauthorized
     * @param scheduledForGte The minimum date and time from which the change will be effective from in ISO 8601 format. Should be greater than the current date time and less than 3 months from the current date. (optional)
     * @param scheduledForLte The maximum date and time from which the change will be effective from in ISO 8601 format. Should be greater than the current date time and less than 3 months from the current date. (optional)
     * @param scheduledAtGte The minimum date and time at which the change was scheduled in ISO 8601 format. (optional)
     * @param scheduledAtLte The maximum date and time at which the change was scheduled in ISO 8601 format. (optional)
     * @param type The types of changes that will be returned in the response. All types of changes are returned by default. (optional)
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @param limit The limit of elements in the response. (optional, default to 100)
     * @return ResponseEntity&lt;CategoryParametersScheduledChangesResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<CategoryParametersScheduledChangesResponse> getCategoryParametersScheduledChangesUsingGET1WithHttpInfo(OffsetDateTime scheduledForGte, OffsetDateTime scheduledForLte, OffsetDateTime scheduledAtGte, OffsetDateTime scheduledAtLte, List<String> type, Integer offset, Integer limit) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "scheduledFor.gte", scheduledForGte));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "scheduledFor.lte", scheduledForLte));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "scheduledAt.gte", scheduledAtGte));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "scheduledAt.lte", scheduledAtLte));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(ApiClient.CollectionFormat.valueOf("multi".toUpperCase(Locale.ROOT)), "type", type));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json", "application/json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user", "bearer-token-for-application" };

        ParameterizedTypeReference<CategoryParametersScheduledChangesResponse> localReturnType = new ParameterizedTypeReference<CategoryParametersScheduledChangesResponse>() {};
        return apiClient.invokeAPI("/sale/category-parameters-scheduled-changes", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get a category by ID
     * Use this resource to get the details of a specific category. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#jak-utworzyc-nowy-produkt\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#how-to-create-a-product\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - The details of a category returned successfully.
     * <p><b>404</b> - The category with the given ID does not exist.
     * @param categoryId The category ID. (required)
     * @return CategoryDto
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public CategoryDto getCategoryUsingGET1(String categoryId) throws RestClientException {
        return getCategoryUsingGET1WithHttpInfo(categoryId).getBody();
    }

    /**
     * Get a category by ID
     * Use this resource to get the details of a specific category. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#jak-utworzyc-nowy-produkt\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#how-to-create-a-product\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - The details of a category returned successfully.
     * <p><b>404</b> - The category with the given ID does not exist.
     * @param categoryId The category ID. (required)
     * @return ResponseEntity&lt;CategoryDto&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<CategoryDto> getCategoryUsingGET1WithHttpInfo(String categoryId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'categoryId' is set
        if (categoryId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'categoryId' when calling getCategoryUsingGET1");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("categoryId", categoryId);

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

        String[] localVarAuthNames = new String[] { "bearer-token-for-user", "bearer-token-for-application" };

        ParameterizedTypeReference<CategoryDto> localReturnType = new ParameterizedTypeReference<CategoryDto>() {};
        return apiClient.invokeAPI("/sale/categories/{categoryId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get parameters supported by a category
     * Use this resource to get the list of parameters that are supported by the given category. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#parametry-ofertowe\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#offer-parameters\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - The list of parameters for the category returned successfully.
     * <p><b>404</b> - The category with the given ID does not exist.
     * @param categoryId The category ID. (required)
     * @return CategoryParameterList
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public CategoryParameterList getFlatParametersUsingGET2(String categoryId) throws RestClientException {
        return getFlatParametersUsingGET2WithHttpInfo(categoryId).getBody();
    }

    /**
     * Get parameters supported by a category
     * Use this resource to get the list of parameters that are supported by the given category. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#parametry-ofertowe\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#offer-parameters\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - The list of parameters for the category returned successfully.
     * <p><b>404</b> - The category with the given ID does not exist.
     * @param categoryId The category ID. (required)
     * @return ResponseEntity&lt;CategoryParameterList&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<CategoryParameterList> getFlatParametersUsingGET2WithHttpInfo(String categoryId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'categoryId' is set
        if (categoryId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'categoryId' when calling getFlatParametersUsingGET2");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("categoryId", categoryId);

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

        String[] localVarAuthNames = new String[] { "bearer-token-for-user", "bearer-token-for-application" };

        ParameterizedTypeReference<CategoryParameterList> localReturnType = new ParameterizedTypeReference<CategoryParameterList>() {};
        return apiClient.invokeAPI("/sale/categories/{categoryId}/parameters", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
