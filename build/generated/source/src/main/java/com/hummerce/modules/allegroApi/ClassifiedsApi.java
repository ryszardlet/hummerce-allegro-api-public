package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.AuthError;
import com.hummerce.modules.allegroApi.model.ClassifiedPackageConfig;
import com.hummerce.modules.allegroApi.model.ClassifiedPackageConfigs;
import com.hummerce.modules.allegroApi.model.ClassifiedPackages;
import com.hummerce.modules.allegroApi.model.ClassifiedResponse;
import com.hummerce.modules.allegroApi.model.ErrorsHolder;
import com.hummerce.modules.allegroApi.model.OfferStatsResponseDto;
import java.time.OffsetDateTime;
import com.hummerce.modules.allegroApi.model.SellerOfferStatsResponseDto;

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
public class ClassifiedsApi {
    private ApiClient apiClient;

    public ClassifiedsApi() {
        this(new ApiClient());
    }

    public ClassifiedsApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Assign packages to a classified
     * Use this resource to assign classified packages to an offer. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-wystawic-i-zarzadzac-ogloszeniem-K6r3Z47dKcy#dodatkowe-opcje-promowania\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/listing-and-managing-classified-ads-5Ln0r6wkWs7#additional-promo-options\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Packages have been successfully assigned to the classified.
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Classified not found
     * <p><b>422</b> - Validation error
     * @param offerId The offer ID. (required)
     * @param classifiedPackages Packages that should be assigned to the classified. (required)
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public void assignClassifiedPackagesUsingPUT(String offerId, ClassifiedPackages classifiedPackages) throws RestClientException {
        assignClassifiedPackagesUsingPUTWithHttpInfo(offerId, classifiedPackages);
    }

    /**
     * Assign packages to a classified
     * Use this resource to assign classified packages to an offer. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-wystawic-i-zarzadzac-ogloszeniem-K6r3Z47dKcy#dodatkowe-opcje-promowania\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/listing-and-managing-classified-ads-5Ln0r6wkWs7#additional-promo-options\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Packages have been successfully assigned to the classified.
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Classified not found
     * <p><b>422</b> - Validation error
     * @param offerId The offer ID. (required)
     * @param classifiedPackages Packages that should be assigned to the classified. (required)
     * @return ResponseEntity&lt;Void&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Void> assignClassifiedPackagesUsingPUTWithHttpInfo(String offerId, ClassifiedPackages classifiedPackages) throws RestClientException {
        Object localVarPostBody = classifiedPackages;
        
        // verify the required parameter 'offerId' is set
        if (offerId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerId' when calling assignClassifiedPackagesUsingPUT");
        }
        
        // verify the required parameter 'classifiedPackages' is set
        if (classifiedPackages == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'classifiedPackages' when calling assignClassifiedPackagesUsingPUT");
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
        return apiClient.invokeAPI("/sale/offer-classifieds-packages/{offerId}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the advertisements daily statistics
     * This endpoint returns daily statistics collected for a list of advertisements in a given date range. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-wystawic-i-zarzadzac-ogloszeniem-K6r3Z47dKcy#statystyki-wybranych-ogloszen\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/listing-and-managing-classified-ads-5Ln0r6wkWs7#statistics-of-selected-classified-ads\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns offer&#39;s statistics list
     * <p><b>400</b> - Syntactically incorrect request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>422</b> - Unprocessable Entity
     * @param offerId List of offer Ids, maximum 50 values. (required)
     * @param dateGte The maximum date and time from which the events will be fetched in ISO 8601 format. The value should be less than the current date time. The difference between date.gte and date.lte should be less than 3 months. (optional)
     * @param dateLte The minimum date and time from which the events will be fetched in ISO 8601 format. The value should be less than the current date time and greater than date.lte. The difference between date.gte and date.lte should be less than 3 months. (optional)
     * @return OfferStatsResponseDto
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public OfferStatsResponseDto classifiedOffersStatsGET(List<String> offerId, OffsetDateTime dateGte, OffsetDateTime dateLte) throws RestClientException {
        return classifiedOffersStatsGETWithHttpInfo(offerId, dateGte, dateLte).getBody();
    }

    /**
     * Get the advertisements daily statistics
     * This endpoint returns daily statistics collected for a list of advertisements in a given date range. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-wystawic-i-zarzadzac-ogloszeniem-K6r3Z47dKcy#statystyki-wybranych-ogloszen\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/listing-and-managing-classified-ads-5Ln0r6wkWs7#statistics-of-selected-classified-ads\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns offer&#39;s statistics list
     * <p><b>400</b> - Syntactically incorrect request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>422</b> - Unprocessable Entity
     * @param offerId List of offer Ids, maximum 50 values. (required)
     * @param dateGte The maximum date and time from which the events will be fetched in ISO 8601 format. The value should be less than the current date time. The difference between date.gte and date.lte should be less than 3 months. (optional)
     * @param dateLte The minimum date and time from which the events will be fetched in ISO 8601 format. The value should be less than the current date time and greater than date.lte. The difference between date.gte and date.lte should be less than 3 months. (optional)
     * @return ResponseEntity&lt;OfferStatsResponseDto&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<OfferStatsResponseDto> classifiedOffersStatsGETWithHttpInfo(List<String> offerId, OffsetDateTime dateGte, OffsetDateTime dateLte) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'offerId' is set
        if (offerId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerId' when calling classifiedOffersStatsGET");
        }
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(ApiClient.CollectionFormat.valueOf("multi".toUpperCase(Locale.ROOT)), "offer.id", offerId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "date.gte", dateGte));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "date.lte", dateLte));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<OfferStatsResponseDto> localReturnType = new ParameterizedTypeReference<OfferStatsResponseDto>() {};
        return apiClient.invokeAPI("/sale/classified-offers-stats", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the seller&#39;s advertisements daily statistics
     * This endpoint returns daily statistics collected for a list of advertisements in a given date range for logged user. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-wystawic-i-zarzadzac-ogloszeniem-K6r3Z47dKcy#statystyki-wszystkich-ogloszen-sprzedawcy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/listing-and-managing-classified-ads-5Ln0r6wkWs7#statistics-of-seller-s-classified-ads\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns offer&#39;s statistics list
     * <p><b>400</b> - Syntactically incorrect request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>422</b> - Unprocessable Entity
     * @param dateGte The maximum date and time from which the events will be fetched in ISO 8601 format. The value should be less than the current date time. The difference between date.gte and date.lte should be less than 3 months. (optional)
     * @param dateLte The minimum date and time from which the events will be fetched in ISO 8601 format. The value should be less than the current date time and greater than date.lte. The difference between date.gte and date.lte should be less than 3 months. (optional)
     * @return SellerOfferStatsResponseDto
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public SellerOfferStatsResponseDto classifiedSellerOfferStatsGET(OffsetDateTime dateGte, OffsetDateTime dateLte) throws RestClientException {
        return classifiedSellerOfferStatsGETWithHttpInfo(dateGte, dateLte).getBody();
    }

    /**
     * Get the seller&#39;s advertisements daily statistics
     * This endpoint returns daily statistics collected for a list of advertisements in a given date range for logged user. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-wystawic-i-zarzadzac-ogloszeniem-K6r3Z47dKcy#statystyki-wszystkich-ogloszen-sprzedawcy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/listing-and-managing-classified-ads-5Ln0r6wkWs7#statistics-of-seller-s-classified-ads\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns offer&#39;s statistics list
     * <p><b>400</b> - Syntactically incorrect request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>422</b> - Unprocessable Entity
     * @param dateGte The maximum date and time from which the events will be fetched in ISO 8601 format. The value should be less than the current date time. The difference between date.gte and date.lte should be less than 3 months. (optional)
     * @param dateLte The minimum date and time from which the events will be fetched in ISO 8601 format. The value should be less than the current date time and greater than date.lte. The difference between date.gte and date.lte should be less than 3 months. (optional)
     * @return ResponseEntity&lt;SellerOfferStatsResponseDto&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<SellerOfferStatsResponseDto> classifiedSellerOfferStatsGETWithHttpInfo(OffsetDateTime dateGte, OffsetDateTime dateLte) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "date.gte", dateGte));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "date.lte", dateLte));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<SellerOfferStatsResponseDto> localReturnType = new ParameterizedTypeReference<SellerOfferStatsResponseDto>() {};
        return apiClient.invokeAPI("/sale/classified-seller-stats", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the configuration of a package
     * Use this resource to retrieve the configuration of a classifieds package. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-wystawic-i-zarzadzac-ogloszeniem-K6r3Z47dKcy#lista-pakietow-i-opcji-dodatkowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/listing-and-managing-classified-ads-5Ln0r6wkWs7#list-of-promo-options\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - The package&#39;s configuration returned successfully.
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - The classifieds package not found.
     * @param packageId The classifieds package ID. (required)
     * @return ClassifiedPackageConfig
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ClassifiedPackageConfig getClassifiedPackageConfigurationUsingGET(String packageId) throws RestClientException {
        return getClassifiedPackageConfigurationUsingGETWithHttpInfo(packageId).getBody();
    }

    /**
     * Get the configuration of a package
     * Use this resource to retrieve the configuration of a classifieds package. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-wystawic-i-zarzadzac-ogloszeniem-K6r3Z47dKcy#lista-pakietow-i-opcji-dodatkowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/listing-and-managing-classified-ads-5Ln0r6wkWs7#list-of-promo-options\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - The package&#39;s configuration returned successfully.
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - The classifieds package not found.
     * @param packageId The classifieds package ID. (required)
     * @return ResponseEntity&lt;ClassifiedPackageConfig&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<ClassifiedPackageConfig> getClassifiedPackageConfigurationUsingGETWithHttpInfo(String packageId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'packageId' is set
        if (packageId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'packageId' when calling getClassifiedPackageConfigurationUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("packageId", packageId);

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

        ParameterizedTypeReference<ClassifiedPackageConfig> localReturnType = new ParameterizedTypeReference<ClassifiedPackageConfig>() {};
        return apiClient.invokeAPI("/sale/classifieds-packages/{packageId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get configurations of packages
     * Use this resource to retrieve configurations of classifieds packages for a category. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-wystawic-i-zarzadzac-ogloszeniem-K6r3Z47dKcy#lista-pakietow-i-opcji-dodatkowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/listing-and-managing-classified-ads-5Ln0r6wkWs7#list-of-promo-options\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Package configurations for the category returned successfully.
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized
     * @param categoryId The category ID. (required)
     * @return ClassifiedPackageConfigs
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ClassifiedPackageConfigs getClassifiedPackageConfigurationsForCategoryUsingGET(String categoryId) throws RestClientException {
        return getClassifiedPackageConfigurationsForCategoryUsingGETWithHttpInfo(categoryId).getBody();
    }

    /**
     * Get configurations of packages
     * Use this resource to retrieve configurations of classifieds packages for a category. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-wystawic-i-zarzadzac-ogloszeniem-K6r3Z47dKcy#lista-pakietow-i-opcji-dodatkowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/listing-and-managing-classified-ads-5Ln0r6wkWs7#list-of-promo-options\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Package configurations for the category returned successfully.
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized
     * @param categoryId The category ID. (required)
     * @return ResponseEntity&lt;ClassifiedPackageConfigs&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<ClassifiedPackageConfigs> getClassifiedPackageConfigurationsForCategoryUsingGETWithHttpInfo(String categoryId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'categoryId' is set
        if (categoryId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'categoryId' when calling getClassifiedPackageConfigurationsForCategoryUsingGET");
        }
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "category.id", categoryId));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<ClassifiedPackageConfigs> localReturnType = new ParameterizedTypeReference<ClassifiedPackageConfigs>() {};
        return apiClient.invokeAPI("/sale/classifieds-packages", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get classified packages assigned to an offer
     * Use this resource to retrieve classified packages currently assigned to an offer. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-wystawic-i-zarzadzac-ogloszeniem-K6r3Z47dKcy#dodatkowe-opcje-promowania\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/listing-and-managing-classified-ads-5Ln0r6wkWs7#additional-promo-options\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Packages returned successfully
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Classified not found
     * @param offerId Offer ID. (required)
     * @return ClassifiedResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ClassifiedResponse getClassifiedPackagesUsingGET(String offerId) throws RestClientException {
        return getClassifiedPackagesUsingGETWithHttpInfo(offerId).getBody();
    }

    /**
     * Get classified packages assigned to an offer
     * Use this resource to retrieve classified packages currently assigned to an offer. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-wystawic-i-zarzadzac-ogloszeniem-K6r3Z47dKcy#dodatkowe-opcje-promowania\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/listing-and-managing-classified-ads-5Ln0r6wkWs7#additional-promo-options\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Packages returned successfully
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Classified not found
     * @param offerId Offer ID. (required)
     * @return ResponseEntity&lt;ClassifiedResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<ClassifiedResponse> getClassifiedPackagesUsingGETWithHttpInfo(String offerId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'offerId' is set
        if (offerId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerId' when calling getClassifiedPackagesUsingGET");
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

        ParameterizedTypeReference<ClassifiedResponse> localReturnType = new ParameterizedTypeReference<ClassifiedResponse>() {};
        return apiClient.invokeAPI("/sale/offer-classifieds-packages/{offerId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
