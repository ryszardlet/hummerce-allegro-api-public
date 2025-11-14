package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.AuthError;
import com.hummerce.modules.allegroApi.model.CreateOfferBundleDTO;
import com.hummerce.modules.allegroApi.model.ErrorsHolder;
import com.hummerce.modules.allegroApi.model.OfferBundleDTO;
import com.hummerce.modules.allegroApi.model.OfferBundlesDTO;
import com.hummerce.modules.allegroApi.model.UpdateOfferBundleDiscountDTO;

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
public class OfferBundlesApi {
    private ApiClient apiClient;

    public OfferBundlesApi() {
        this(new ApiClient());
    }

    public OfferBundlesApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Create a new offer bundle
     * You can create &lt;a href&#x3D;\&quot;https://help.allegro.com/sell/en/a/how-to-create-offer-bundles-rj9eAL2XnhK?marketplaceId&#x3D;allegro-pl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;offer bundle&lt;/a&gt; using this endpoint. Bundle has to contain at least two offers and at least one of them has to be set as an entry point. Bundle will be shown on offers&#39; pages which are marked as entry points. You can also specify how many units of each offer will be in bundle using &#x60;requiredQuantity&#x60; property. &lt;br&gt; Additionally, discount can be specified for each marketplace separately. If you do not want to set discount, set &#x60;discounts&#x60; property to &#x60;null&#x60; or empty array. Also, you do not have to specify discount on all marketplaces. Fill marketplaces in &#39;discounts&#39; array accordingly to your needs. &lt;br&gt; Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#utworz-zestaw-ofert\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#create-an-offer-bundle\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Successfully created the requested offer bundle. Once bundle is created it can be in one of two statuses on each marketplace separately: &lt;ul&gt; &lt;li&gt; &#x60;ACTIVE&#x60; means that bundle will be displayed on offer page; &lt;li&gt; &#x60;SUSPENDED&#x60; means that bundle will NOT be displayed on offer page. &lt;/ul&gt; Bundle is SUSPENDED on all marketplaces when at least one of offers is ended or out of stock. Bundle is SUSPENDED on specific marketplace when at least one of offers: &lt;ul&gt; &lt;li&gt; is not visible on that marketplace;&lt;/li&gt; &lt;li&gt; is in campaign which lowers its price on that marketplace;&lt;/li&gt; &lt;/ul&gt; or when discount cannot be spread across offers considering their current prices on that marketplace.
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthenticated action
     * <p><b>403</b> - Forbidden action
     * <p><b>422</b> - Validation failed – request had correct syntax, but violated validation rules
     * @param createOfferBundleDTO  (required)
     * @return OfferBundleDTO
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public OfferBundleDTO createOfferBundleUsingPOST(CreateOfferBundleDTO createOfferBundleDTO) throws RestClientException {
        return createOfferBundleUsingPOSTWithHttpInfo(createOfferBundleDTO).getBody();
    }

    /**
     * Create a new offer bundle
     * You can create &lt;a href&#x3D;\&quot;https://help.allegro.com/sell/en/a/how-to-create-offer-bundles-rj9eAL2XnhK?marketplaceId&#x3D;allegro-pl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;offer bundle&lt;/a&gt; using this endpoint. Bundle has to contain at least two offers and at least one of them has to be set as an entry point. Bundle will be shown on offers&#39; pages which are marked as entry points. You can also specify how many units of each offer will be in bundle using &#x60;requiredQuantity&#x60; property. &lt;br&gt; Additionally, discount can be specified for each marketplace separately. If you do not want to set discount, set &#x60;discounts&#x60; property to &#x60;null&#x60; or empty array. Also, you do not have to specify discount on all marketplaces. Fill marketplaces in &#39;discounts&#39; array accordingly to your needs. &lt;br&gt; Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#utworz-zestaw-ofert\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#create-an-offer-bundle\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Successfully created the requested offer bundle. Once bundle is created it can be in one of two statuses on each marketplace separately: &lt;ul&gt; &lt;li&gt; &#x60;ACTIVE&#x60; means that bundle will be displayed on offer page; &lt;li&gt; &#x60;SUSPENDED&#x60; means that bundle will NOT be displayed on offer page. &lt;/ul&gt; Bundle is SUSPENDED on all marketplaces when at least one of offers is ended or out of stock. Bundle is SUSPENDED on specific marketplace when at least one of offers: &lt;ul&gt; &lt;li&gt; is not visible on that marketplace;&lt;/li&gt; &lt;li&gt; is in campaign which lowers its price on that marketplace;&lt;/li&gt; &lt;/ul&gt; or when discount cannot be spread across offers considering their current prices on that marketplace.
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthenticated action
     * <p><b>403</b> - Forbidden action
     * <p><b>422</b> - Validation failed – request had correct syntax, but violated validation rules
     * @param createOfferBundleDTO  (required)
     * @return ResponseEntity&lt;OfferBundleDTO&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<OfferBundleDTO> createOfferBundleUsingPOSTWithHttpInfo(CreateOfferBundleDTO createOfferBundleDTO) throws RestClientException {
        Object localVarPostBody = createOfferBundleDTO;
        
        // verify the required parameter 'createOfferBundleDTO' is set
        if (createOfferBundleDTO == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'createOfferBundleDTO' when calling createOfferBundleUsingPOST");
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

        ParameterizedTypeReference<OfferBundleDTO> localReturnType = new ParameterizedTypeReference<OfferBundleDTO>() {};
        return apiClient.invokeAPI("/sale/bundles", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Delete bundle by ID
     * Use this resource to delete offer bundle by its unique identifier. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#usun-wybrany-zestaw\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#remove-the-selected-offer-bundle\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>204</b> - Bundle successfully deleted.
     * <p><b>401</b> - Unauthenticated action
     * <p><b>404</b> - Bundle not found
     * @param bundleId Bundle ID. (required)
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public void deleteOfferBundleUsingGET(String bundleId) throws RestClientException {
        deleteOfferBundleUsingGETWithHttpInfo(bundleId);
    }

    /**
     * Delete bundle by ID
     * Use this resource to delete offer bundle by its unique identifier. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#usun-wybrany-zestaw\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#remove-the-selected-offer-bundle\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>204</b> - Bundle successfully deleted.
     * <p><b>401</b> - Unauthenticated action
     * <p><b>404</b> - Bundle not found
     * @param bundleId Bundle ID. (required)
     * @return ResponseEntity&lt;Void&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Void> deleteOfferBundleUsingGETWithHttpInfo(String bundleId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'bundleId' is set
        if (bundleId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'bundleId' when calling deleteOfferBundleUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("bundleId", bundleId);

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
        return apiClient.invokeAPI("/sale/bundles/{bundleId}", HttpMethod.DELETE, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get bundle by ID
     * Use this resource to retrieve offer bundle by its unique identifier. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-szczegoly-wybranego-zestawu\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#retrieve-details-of-the-selected-offer-bundle\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully returned the requested offer bundle
     * <p><b>401</b> - Unauthenticated action
     * <p><b>404</b> - Bundle not found
     * @param bundleId Bundle ID. (required)
     * @return OfferBundleDTO
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public OfferBundleDTO getOfferBundleUsingGET(String bundleId) throws RestClientException {
        return getOfferBundleUsingGETWithHttpInfo(bundleId).getBody();
    }

    /**
     * Get bundle by ID
     * Use this resource to retrieve offer bundle by its unique identifier. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-szczegoly-wybranego-zestawu\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#retrieve-details-of-the-selected-offer-bundle\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully returned the requested offer bundle
     * <p><b>401</b> - Unauthenticated action
     * <p><b>404</b> - Bundle not found
     * @param bundleId Bundle ID. (required)
     * @return ResponseEntity&lt;OfferBundleDTO&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<OfferBundleDTO> getOfferBundleUsingGETWithHttpInfo(String bundleId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'bundleId' is set
        if (bundleId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'bundleId' when calling getOfferBundleUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("bundleId", bundleId);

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

        ParameterizedTypeReference<OfferBundleDTO> localReturnType = new ParameterizedTypeReference<OfferBundleDTO>() {};
        return apiClient.invokeAPI("/sale/bundles/{bundleId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * List seller&#39;s bundles
     * You can fetch page of seller&#39;s offer bundles using this endpoint. &lt;br&gt; Paging: &lt;br&gt; To move to next page, specify &#x60;page.id&#x60; parameter with value obtained in response from previous request. Number of offer bundles on single page can be specified using &#x60;limit&#x60; parameter. &lt;br&gt; Filtering: &lt;br&gt; Offer bundles can be filtered to bundles which contain offer specified in &#x60;offer.id&#x60; parameter. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-liste-zestawow-ofert\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#retrieve-offer-bundles-list\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Page of seller&#39;s bundles.
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthenticated action
     * <p><b>403</b> - Forbidden action
     * <p><b>422</b> - Validation failed – request had correct syntax, but violated validation rules
     * @param limit Limit of bundles per page. (optional, default to 50)
     * @param offerId Filter bundles which contains offer. (optional)
     * @param pageId ID of page which will be retrieved. (optional)
     * @return OfferBundlesDTO
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public OfferBundlesDTO listSellersOfferBundlesUsingGET(Integer limit, String offerId, String pageId) throws RestClientException {
        return listSellersOfferBundlesUsingGETWithHttpInfo(limit, offerId, pageId).getBody();
    }

    /**
     * List seller&#39;s bundles
     * You can fetch page of seller&#39;s offer bundles using this endpoint. &lt;br&gt; Paging: &lt;br&gt; To move to next page, specify &#x60;page.id&#x60; parameter with value obtained in response from previous request. Number of offer bundles on single page can be specified using &#x60;limit&#x60; parameter. &lt;br&gt; Filtering: &lt;br&gt; Offer bundles can be filtered to bundles which contain offer specified in &#x60;offer.id&#x60; parameter. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-liste-zestawow-ofert\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#retrieve-offer-bundles-list\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Page of seller&#39;s bundles.
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthenticated action
     * <p><b>403</b> - Forbidden action
     * <p><b>422</b> - Validation failed – request had correct syntax, but violated validation rules
     * @param limit Limit of bundles per page. (optional, default to 50)
     * @param offerId Filter bundles which contains offer. (optional)
     * @param pageId ID of page which will be retrieved. (optional)
     * @return ResponseEntity&lt;OfferBundlesDTO&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<OfferBundlesDTO> listSellersOfferBundlesUsingGETWithHttpInfo(Integer limit, String offerId, String pageId) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offer.id", offerId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "page.id", pageId));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<OfferBundlesDTO> localReturnType = new ParameterizedTypeReference<OfferBundlesDTO>() {};
        return apiClient.invokeAPI("/sale/bundles", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Update discount associated with bundle
     * Use this resource to update discount per marketplaces associated with bundle specified by its unique identifier. This will override currently set discounts for all marketplaces, so the unchanged discounts also must be specified in request. In case discount for marketplace is not specified in request it will be deleted. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#zmien-rabat-przypisany-do-wybranego-zestawu\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#change-the-discount-for-the-selected-offer-bundle\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Bundle discount successfully changed.
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthenticated action
     * <p><b>403</b> - Forbidden action
     * <p><b>422</b> - Validation failed – request had correct syntax, but violated validation rules
     * @param bundleId Bundle ID. (required)
     * @param updateOfferBundleDiscountDTO  (required)
     * @return OfferBundleDTO
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public OfferBundleDTO updateOfferBundleDiscountUsingPUT(String bundleId, UpdateOfferBundleDiscountDTO updateOfferBundleDiscountDTO) throws RestClientException {
        return updateOfferBundleDiscountUsingPUTWithHttpInfo(bundleId, updateOfferBundleDiscountDTO).getBody();
    }

    /**
     * Update discount associated with bundle
     * Use this resource to update discount per marketplaces associated with bundle specified by its unique identifier. This will override currently set discounts for all marketplaces, so the unchanged discounts also must be specified in request. In case discount for marketplace is not specified in request it will be deleted. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#zmien-rabat-przypisany-do-wybranego-zestawu\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#change-the-discount-for-the-selected-offer-bundle\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Bundle discount successfully changed.
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthenticated action
     * <p><b>403</b> - Forbidden action
     * <p><b>422</b> - Validation failed – request had correct syntax, but violated validation rules
     * @param bundleId Bundle ID. (required)
     * @param updateOfferBundleDiscountDTO  (required)
     * @return ResponseEntity&lt;OfferBundleDTO&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<OfferBundleDTO> updateOfferBundleDiscountUsingPUTWithHttpInfo(String bundleId, UpdateOfferBundleDiscountDTO updateOfferBundleDiscountDTO) throws RestClientException {
        Object localVarPostBody = updateOfferBundleDiscountDTO;
        
        // verify the required parameter 'bundleId' is set
        if (bundleId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'bundleId' when calling updateOfferBundleDiscountUsingPUT");
        }
        
        // verify the required parameter 'updateOfferBundleDiscountDTO' is set
        if (updateOfferBundleDiscountDTO == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'updateOfferBundleDiscountDTO' when calling updateOfferBundleDiscountUsingPUT");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("bundleId", bundleId);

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

        ParameterizedTypeReference<OfferBundleDTO> localReturnType = new ParameterizedTypeReference<OfferBundleDTO>() {};
        return apiClient.invokeAPI("/sale/bundles/{bundleId}/discount", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
