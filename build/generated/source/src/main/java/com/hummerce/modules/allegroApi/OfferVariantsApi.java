package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.VariantSet;
import com.hummerce.modules.allegroApi.model.VariantSetResponse;
import com.hummerce.modules.allegroApi.model.VariantSets;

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
public class OfferVariantsApi {
    private ApiClient apiClient;

    public OfferVariantsApi() {
        this(new ApiClient());
    }

    public OfferVariantsApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Create variant set
     * Use this resource to create variant set.   A valid variant set must consist of three required elements:  - name:    - it can&#39;t be blank and must not be longer than 75 characters  - parameters:    - it should contain parameter identifiers used for offer grouping    - parameter identifiers from the offers and special &#x60;color/pattern&#x60; value (for grouping via image) are permitted    - it must contain at least one element (up to 2)  - offers:    - it must contain at least 2 offers (500 at most)    - &#x60;colorPattern&#x60; value must be set for every offer if &#x60;color/pattern&#x60; parameter is used    - &#x60;colorPattern&#x60; value can&#39;t be blank and must not be longer than 50 characters    - &#x60;colorPattern&#x60; can take arbitrary string value like &#x60;red&#x60;, &#x60;b323592c-522f-4ec1-b9ea-3764538e0ac4&#x60; (UUID), etc.    - offers having the same image should have identical &#x60;colorPattern&#x60; value    - offers must have &#x60;publication.marketplaces.base&#x60; equal to &#x60;allegro-pl&#x60;    Let&#39;s assume we have 4 offers:    - offer with id 2 having an image of a red t-shirt and S as a value of parameter with id 21    - offer with id 3 having an image of a red t-shirt and M as a value of parameter with id 21    - offer with id 4 having an image of a blue t-shirt and S as a value of parameter with id 21    - offer with id 5 having an image of a blue t-shirt and M as a value of parameter with id 21    You can build a variant set by grouping offers using combination of available parameters - examples are available in &lt;i&gt;Request samples&lt;/i&gt;.    More general information about variant sets can be found [here](https://allegro.pl/pomoc/faq/wielowariantowosc-jak-polaczyc-oferty-xGgaOByGgTb#dodatkowe-informacje). Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-utworzyc-oferte-wielowariantowa-oA6ZYBg5XFo#utworz-oferte-wielowariantowa\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-create-a-multi-variant-offer-nn9DOL3nXs2#create-a-multi-variant-offer\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Variant set created successfully
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Unprocessable Entity
     * @param variantSet  (required)
     * @return VariantSetResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public VariantSetResponse createVariantSet(VariantSet variantSet) throws RestClientException {
        return createVariantSetWithHttpInfo(variantSet).getBody();
    }

    /**
     * Create variant set
     * Use this resource to create variant set.   A valid variant set must consist of three required elements:  - name:    - it can&#39;t be blank and must not be longer than 75 characters  - parameters:    - it should contain parameter identifiers used for offer grouping    - parameter identifiers from the offers and special &#x60;color/pattern&#x60; value (for grouping via image) are permitted    - it must contain at least one element (up to 2)  - offers:    - it must contain at least 2 offers (500 at most)    - &#x60;colorPattern&#x60; value must be set for every offer if &#x60;color/pattern&#x60; parameter is used    - &#x60;colorPattern&#x60; value can&#39;t be blank and must not be longer than 50 characters    - &#x60;colorPattern&#x60; can take arbitrary string value like &#x60;red&#x60;, &#x60;b323592c-522f-4ec1-b9ea-3764538e0ac4&#x60; (UUID), etc.    - offers having the same image should have identical &#x60;colorPattern&#x60; value    - offers must have &#x60;publication.marketplaces.base&#x60; equal to &#x60;allegro-pl&#x60;    Let&#39;s assume we have 4 offers:    - offer with id 2 having an image of a red t-shirt and S as a value of parameter with id 21    - offer with id 3 having an image of a red t-shirt and M as a value of parameter with id 21    - offer with id 4 having an image of a blue t-shirt and S as a value of parameter with id 21    - offer with id 5 having an image of a blue t-shirt and M as a value of parameter with id 21    You can build a variant set by grouping offers using combination of available parameters - examples are available in &lt;i&gt;Request samples&lt;/i&gt;.    More general information about variant sets can be found [here](https://allegro.pl/pomoc/faq/wielowariantowosc-jak-polaczyc-oferty-xGgaOByGgTb#dodatkowe-informacje). Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-utworzyc-oferte-wielowariantowa-oA6ZYBg5XFo#utworz-oferte-wielowariantowa\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-create-a-multi-variant-offer-nn9DOL3nXs2#create-a-multi-variant-offer\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Variant set created successfully
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Unprocessable Entity
     * @param variantSet  (required)
     * @return ResponseEntity&lt;VariantSetResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<VariantSetResponse> createVariantSetWithHttpInfo(VariantSet variantSet) throws RestClientException {
        Object localVarPostBody = variantSet;
        
        // verify the required parameter 'variantSet' is set
        if (variantSet == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'variantSet' when calling createVariantSet");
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

        ParameterizedTypeReference<VariantSetResponse> localReturnType = new ParameterizedTypeReference<VariantSetResponse>() {};
        return apiClient.invokeAPI("/sale/offer-variants", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Delete a variant set
     * Use this resource to delete variant set by id. Offers included in variant set will not be stopped or modified by this operation. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-utworzyc-oferte-wielowariantowa-oA6ZYBg5XFo#usun-oferte-wielowariantowa\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-create-a-multi-variant-offer-nn9DOL3nXs2#remove-a-multi-variant-offer\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>204</b> - Variant set deleted successfully
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Variant set not found
     * @param setId Variant set identifier. (required)
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public void deleteVariantSet(String setId) throws RestClientException {
        deleteVariantSetWithHttpInfo(setId);
    }

    /**
     * Delete a variant set
     * Use this resource to delete variant set by id. Offers included in variant set will not be stopped or modified by this operation. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-utworzyc-oferte-wielowariantowa-oA6ZYBg5XFo#usun-oferte-wielowariantowa\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-create-a-multi-variant-offer-nn9DOL3nXs2#remove-a-multi-variant-offer\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>204</b> - Variant set deleted successfully
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Variant set not found
     * @param setId Variant set identifier. (required)
     * @return ResponseEntity&lt;Void&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Void> deleteVariantSetWithHttpInfo(String setId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'setId' is set
        if (setId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'setId' when calling deleteVariantSet");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("setId", setId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = {  };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<Void> localReturnType = new ParameterizedTypeReference<Void>() {};
        return apiClient.invokeAPI("/sale/offer-variants/{setId}", HttpMethod.DELETE, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get a variant set
     * Use this resource to get variant set by set id. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-utworzyc-oferte-wielowariantowa-oA6ZYBg5XFo#edytuj-oferte-wielowariantowa\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-create-a-multi-variant-offer-nn9DOL3nXs2#update-a-multi-variant-offer\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Variant set returned successfully
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param setId Variant set identifier. (required)
     * @return VariantSetResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public VariantSetResponse getVariantSet(String setId) throws RestClientException {
        return getVariantSetWithHttpInfo(setId).getBody();
    }

    /**
     * Get a variant set
     * Use this resource to get variant set by set id. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-utworzyc-oferte-wielowariantowa-oA6ZYBg5XFo#edytuj-oferte-wielowariantowa\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-create-a-multi-variant-offer-nn9DOL3nXs2#update-a-multi-variant-offer\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Variant set returned successfully
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param setId Variant set identifier. (required)
     * @return ResponseEntity&lt;VariantSetResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<VariantSetResponse> getVariantSetWithHttpInfo(String setId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'setId' is set
        if (setId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'setId' when calling getVariantSet");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("setId", setId);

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

        ParameterizedTypeReference<VariantSetResponse> localReturnType = new ParameterizedTypeReference<VariantSetResponse>() {};
        return apiClient.invokeAPI("/sale/offer-variants/{setId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the user&#39;s variant sets
     * Use this resource to get created variant sets. The returned variant sets are ordered by name. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-utworzyc-oferte-wielowariantowa-oA6ZYBg5XFo#pobierz-liste-ofert-wielowariantowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-create-a-multi-variant-offer-nn9DOL3nXs2#retrieve-a-multi-variant-offer\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Variant sets returned successfully
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * @param offset Index of first returned variant set. (optional, default to 0)
     * @param limit Maximum number of returned variant sets. (optional, default to 10)
     * @param query Filter variant sets by name or offer id. (optional)
     * @return VariantSets
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public VariantSets getVariantSets(Integer offset, Integer limit, String query) throws RestClientException {
        return getVariantSetsWithHttpInfo(offset, limit, query).getBody();
    }

    /**
     * Get the user&#39;s variant sets
     * Use this resource to get created variant sets. The returned variant sets are ordered by name. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-utworzyc-oferte-wielowariantowa-oA6ZYBg5XFo#pobierz-liste-ofert-wielowariantowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-create-a-multi-variant-offer-nn9DOL3nXs2#retrieve-a-multi-variant-offer\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Variant sets returned successfully
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * @param offset Index of first returned variant set. (optional, default to 0)
     * @param limit Maximum number of returned variant sets. (optional, default to 10)
     * @param query Filter variant sets by name or offer id. (optional)
     * @return ResponseEntity&lt;VariantSets&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<VariantSets> getVariantSetsWithHttpInfo(Integer offset, Integer limit, String query) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "query", query));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<VariantSets> localReturnType = new ParameterizedTypeReference<VariantSets>() {};
        return apiClient.invokeAPI("/sale/offer-variants", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Update variant set
     * Use this resource to edit variant set.   A valid variant set must consist of three required elements:  - name:    - it can&#39;t be blank and must not be longer than 75 characters  - parameters:    - it should contain parameter identifiers used for offer grouping    - parameter identifiers from the offers and special &#x60;color/pattern&#x60; value (for grouping via image) are permitted    - it must contain at least one element (up to 2)  - offers:    - it must contain at least 2 offers (500 at most)    - &#x60;colorPattern&#x60; value must be set for every offer if &#x60;color/pattern&#x60; parameter is used    - &#x60;colorPattern&#x60; value can&#39;t be blank and must not be longer than 50 characters    - &#x60;colorPattern&#x60; can take arbitrary string value like &#x60;red&#x60;, &#x60;b323592c-522f-4ec1-b9ea-3764538e0ac4&#x60; (UUID), etc.    - offers having the same image should have identical &#x60;colorPattern&#x60; value    - offers must have &#x60;publication.marketplaces.base&#x60; equal to &#x60;allegro-pl&#x60;    Let&#39;s assume we have 4 offers:    - offer with id 2 having an image of a red t-shirt and S as a value of parameter with id 21    - offer with id 3 having an image of a red t-shirt and M as a value of parameter with id 21    - offer with id 4 having an image of a blue t-shirt and S as a value of parameter with id 21    - offer with id 5 having an image of a blue t-shirt and M as a value of parameter with id 21    You can build a variant set by grouping offers using combination of available parameters - examples are available in &lt;i&gt;Request samples&lt;/i&gt;.    More general information about variant sets can be found [here](https://allegro.pl/pomoc/faq/wielowariantowosc-jak-polaczyc-oferty-xGgaOByGgTb#dodatkowe-informacje). Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-utworzyc-oferte-wielowariantowa-oA6ZYBg5XFo#edytuj-oferte-wielowariantowa\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-create-a-multi-variant-offer-nn9DOL3nXs2#update-a-multi-variant-offer\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Variant set updated successfully
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Unprocessable Entity
     * @param setId Variant set identifier. (required)
     * @param variantSet  (required)
     * @return VariantSetResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public VariantSetResponse updateVariantSet(String setId, VariantSet variantSet) throws RestClientException {
        return updateVariantSetWithHttpInfo(setId, variantSet).getBody();
    }

    /**
     * Update variant set
     * Use this resource to edit variant set.   A valid variant set must consist of three required elements:  - name:    - it can&#39;t be blank and must not be longer than 75 characters  - parameters:    - it should contain parameter identifiers used for offer grouping    - parameter identifiers from the offers and special &#x60;color/pattern&#x60; value (for grouping via image) are permitted    - it must contain at least one element (up to 2)  - offers:    - it must contain at least 2 offers (500 at most)    - &#x60;colorPattern&#x60; value must be set for every offer if &#x60;color/pattern&#x60; parameter is used    - &#x60;colorPattern&#x60; value can&#39;t be blank and must not be longer than 50 characters    - &#x60;colorPattern&#x60; can take arbitrary string value like &#x60;red&#x60;, &#x60;b323592c-522f-4ec1-b9ea-3764538e0ac4&#x60; (UUID), etc.    - offers having the same image should have identical &#x60;colorPattern&#x60; value    - offers must have &#x60;publication.marketplaces.base&#x60; equal to &#x60;allegro-pl&#x60;    Let&#39;s assume we have 4 offers:    - offer with id 2 having an image of a red t-shirt and S as a value of parameter with id 21    - offer with id 3 having an image of a red t-shirt and M as a value of parameter with id 21    - offer with id 4 having an image of a blue t-shirt and S as a value of parameter with id 21    - offer with id 5 having an image of a blue t-shirt and M as a value of parameter with id 21    You can build a variant set by grouping offers using combination of available parameters - examples are available in &lt;i&gt;Request samples&lt;/i&gt;.    More general information about variant sets can be found [here](https://allegro.pl/pomoc/faq/wielowariantowosc-jak-polaczyc-oferty-xGgaOByGgTb#dodatkowe-informacje). Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-utworzyc-oferte-wielowariantowa-oA6ZYBg5XFo#edytuj-oferte-wielowariantowa\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-create-a-multi-variant-offer-nn9DOL3nXs2#update-a-multi-variant-offer\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Variant set updated successfully
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Unprocessable Entity
     * @param setId Variant set identifier. (required)
     * @param variantSet  (required)
     * @return ResponseEntity&lt;VariantSetResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<VariantSetResponse> updateVariantSetWithHttpInfo(String setId, VariantSet variantSet) throws RestClientException {
        Object localVarPostBody = variantSet;
        
        // verify the required parameter 'setId' is set
        if (setId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'setId' when calling updateVariantSet");
        }
        
        // verify the required parameter 'variantSet' is set
        if (variantSet == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'variantSet' when calling updateVariantSet");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("setId", setId);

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

        ParameterizedTypeReference<VariantSetResponse> localReturnType = new ParameterizedTypeReference<VariantSetResponse>() {};
        return apiClient.invokeAPI("/sale/offer-variants/{setId}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
