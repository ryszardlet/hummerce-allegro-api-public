package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.AuthError;
import com.hummerce.modules.allegroApi.model.CategoryProductParameterList;
import com.hummerce.modules.allegroApi.model.ErrorsHolder;
import com.hummerce.modules.allegroApi.model.GetSaleProductsResponse;
import com.hummerce.modules.allegroApi.model.ProductChangeProposalDto;
import com.hummerce.modules.allegroApi.model.ProductChangeProposalRequest;
import com.hummerce.modules.allegroApi.model.ProductProposalsRequest;
import com.hummerce.modules.allegroApi.model.ProductProposalsResponse;
import com.hummerce.modules.allegroApi.model.SaleProductDto;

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
public class ProductsApi {
    private ApiClient apiClient;

    public ProductsApi() {
        this(new ApiClient());
    }

    public ProductsApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Get product parameters available in given category
     * Use this resource to get the list of product parameters available in given category. You can use these parameters to create a new product. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#jak-utworzyc-nowy-produkt\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#how-to-create-a-product\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - The list of product parameters for the category returned successfully.
     * <p><b>404</b> - The category with the given ID does not exist.
     * @param categoryId The category ID. (required)
     * @return CategoryProductParameterList
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public CategoryProductParameterList getFlatProductParametersUsingGET(String categoryId) throws RestClientException {
        return getFlatProductParametersUsingGETWithHttpInfo(categoryId).getBody();
    }

    /**
     * Get product parameters available in given category
     * Use this resource to get the list of product parameters available in given category. You can use these parameters to create a new product. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#jak-utworzyc-nowy-produkt\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#how-to-create-a-product\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - The list of product parameters for the category returned successfully.
     * <p><b>404</b> - The category with the given ID does not exist.
     * @param categoryId The category ID. (required)
     * @return ResponseEntity&lt;CategoryProductParameterList&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<CategoryProductParameterList> getFlatProductParametersUsingGETWithHttpInfo(String categoryId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'categoryId' is set
        if (categoryId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'categoryId' when calling getFlatProductParametersUsingGET");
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

        ParameterizedTypeReference<CategoryProductParameterList> localReturnType = new ParameterizedTypeReference<CategoryProductParameterList>() {};
        return apiClient.invokeAPI("/sale/categories/{categoryId}/product-parameters", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get all data of the particular product changes proposal
     * Use this resource to retrieve all data of the particular product changes proposal. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#jak-zglosic-blad-w-produkcie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#how-to-report-incorrect-data-in-a-product\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Product changes proposal returned successfully.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - You do not have permission to access change proposal that not belong to you
     * <p><b>404</b> - Not Found.
     * @param changeProposalId The product changes proposal identifier. (required)
     * @param acceptLanguage Expected language of messages. (optional)
     * @return ProductChangeProposalDto
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ProductChangeProposalDto getProductChangeProposal(String changeProposalId, String acceptLanguage) throws RestClientException {
        return getProductChangeProposalWithHttpInfo(changeProposalId, acceptLanguage).getBody();
    }

    /**
     * Get all data of the particular product changes proposal
     * Use this resource to retrieve all data of the particular product changes proposal. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#jak-zglosic-blad-w-produkcie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#how-to-report-incorrect-data-in-a-product\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Product changes proposal returned successfully.
     * <p><b>401</b> - Unauthorized.
     * <p><b>403</b> - You do not have permission to access change proposal that not belong to you
     * <p><b>404</b> - Not Found.
     * @param changeProposalId The product changes proposal identifier. (required)
     * @param acceptLanguage Expected language of messages. (optional)
     * @return ResponseEntity&lt;ProductChangeProposalDto&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<ProductChangeProposalDto> getProductChangeProposalWithHttpInfo(String changeProposalId, String acceptLanguage) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'changeProposalId' is set
        if (changeProposalId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'changeProposalId' when calling getProductChangeProposal");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("changeProposalId", changeProposalId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        if (acceptLanguage != null)
        localVarHeaderParams.add("Accept-Language", apiClient.parameterToString(acceptLanguage));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<ProductChangeProposalDto> localReturnType = new ParameterizedTypeReference<ProductChangeProposalDto>() {};
        return apiClient.invokeAPI("/sale/products/change-proposals/{changeProposalId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get all data of the particular product
     * Use this resource to retrieve all data of the particular product. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#jak-pobrac-pelne-dane-o-produkcie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#how-to-retrieve-product-data\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is limited with &lt;a href&#x3D;\&quot;../../tutorials/basic-information-VL6YelvVKTn#limiting-the-number-of-queries-limits\&quot; target&#x3D;\&quot;_blank\&quot;&gt;Leaky Bucket&lt;/a&gt; mechanism.
     * <p><b>200</b> - Product returned successfully
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - A product&#39;s not found or language version of the product is currently unavailable.
     * <p><b>422</b> - One of parameters have invalid value.
     * @param productId The product identifier. (required)
     * @param categoryId The similar category identifier. You can choose a category from &#39;similar categories&#39; to filter the list of parameters available in the category context. (optional)
     * @param includeDrafts Return also if product is in draft state. (optional)
     * @param language The language version of product. You can indicate the language for the returned product data. (optional)
     * @return SaleProductDto
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public SaleProductDto getSaleProduct(String productId, String categoryId, Boolean includeDrafts, String language) throws RestClientException {
        return getSaleProductWithHttpInfo(productId, categoryId, includeDrafts, language).getBody();
    }

    /**
     * Get all data of the particular product
     * Use this resource to retrieve all data of the particular product. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#jak-pobrac-pelne-dane-o-produkcie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#how-to-retrieve-product-data\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is limited with &lt;a href&#x3D;\&quot;../../tutorials/basic-information-VL6YelvVKTn#limiting-the-number-of-queries-limits\&quot; target&#x3D;\&quot;_blank\&quot;&gt;Leaky Bucket&lt;/a&gt; mechanism.
     * <p><b>200</b> - Product returned successfully
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - A product&#39;s not found or language version of the product is currently unavailable.
     * <p><b>422</b> - One of parameters have invalid value.
     * @param productId The product identifier. (required)
     * @param categoryId The similar category identifier. You can choose a category from &#39;similar categories&#39; to filter the list of parameters available in the category context. (optional)
     * @param includeDrafts Return also if product is in draft state. (optional)
     * @param language The language version of product. You can indicate the language for the returned product data. (optional)
     * @return ResponseEntity&lt;SaleProductDto&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<SaleProductDto> getSaleProductWithHttpInfo(String productId, String categoryId, Boolean includeDrafts, String language) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'productId' is set
        if (productId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'productId' when calling getSaleProduct");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("productId", productId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "category.id", categoryId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "includeDrafts", includeDrafts));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "language", language));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<SaleProductDto> localReturnType = new ParameterizedTypeReference<SaleProductDto>() {};
        return apiClient.invokeAPI("/sale/products/{productId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get search products results
     * Use this resource to get a list of products according to provided parameters. At least ean or phrase parameter is required. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#jak-znalezc-produkt\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#how-to-find-a-product\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is limited with Leaky Bucket mechanism, read more &lt;a href&#x3D;\&quot;../../tutorials/informacje-podstawowe-b21569boAI1#ograniczenie-liczby-zapytan-limity\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/basic-information-VL6YelvVKTn#limiting-the-number-of-queries-limits\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successful operation.
     * <p><b>401</b> - Unauthorized
     * <p><b>422</b> - One of parameters have invalid value.
     * @param ean The EAN values can include EAN, ISBN, and UPC identifier types. Parameter is depracated and will be removed in the future. Please use combination of phrase and mode (&#x60;GTIN&#x60;) parameters instead. (optional)
     * @param phrase Search phrase. (optional)
     * @param mode Search mode. If not specified, we are searching by GTIN, MPN, product&#39;s name, parameters, etc.  - &#x60;GTIN&#x60; - restricts the search filtering to GTINs (Global Trade Item Number), e.g. EAN, ISBN, UPC.  - &#x60;MPN&#x60; - restricts the search filtering to MPNs (Manufacturer Part Number). (optional)
     * @param language Language indicates the language for searching products. Allows to specify the language of the given phrase. (optional)
     * @param categoryId The category identifier to filter results. This can only be used when searching by phrase. (optional)
     * @param dynamicFilters You can filter and customize your search results to find exactly what you need by applying filters ids and their dictionary values to query according to the flowing pattern: id&#x3D;value. When the filter definition looks like:   &#x60;&#x60;&#x60;&#x60;   {     \&quot;id\&quot;: \&quot;127448\&quot;,     \&quot;name\&quot;: \&quot;Kolor\&quot;,     \&quot;type\&quot;: \&quot;SINGLE\&quot;,     \&quot;values\&quot;: [       {         \&quot;name\&quot;: \&quot;biały\&quot;,         \&quot;value\&quot;: \&quot;127448_2\&quot;       },       {         \&quot;name\&quot;: \&quot;czarny\&quot;,         \&quot;value\&quot;: \&quot;127448_1\&quot;       }     ]   }   &#x60;&#x60;&#x60;&#x60; You can use &#39;Kolor&#39; filter to query results, i.e.:   * &#x60;127448&#x3D;127448_2&#x60; for \&quot;biały\&quot;   * &#x60;127448&#x3D;127448_1&#x60; for \&quot;czarny\&quot;. (optional)
     * @param pageId A \&quot;cursor\&quot; to the next set of results. (optional)
     * @param searchFeatures Enables additional search options: - *SIMILAR_CATEGORIES* - searching in the indicated category (category.id) and in &#39;similar categories&#39; (works only if category.id is a leaf category). (optional)
     * @param includeDrafts Include products in draft state. (optional)
     * @return GetSaleProductsResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public GetSaleProductsResponse getSaleProducts(String ean, String phrase, String mode, String language, String categoryId, Map<String, String> dynamicFilters, String pageId, String searchFeatures, Boolean includeDrafts) throws RestClientException {
        return getSaleProductsWithHttpInfo(ean, phrase, mode, language, categoryId, dynamicFilters, pageId, searchFeatures, includeDrafts).getBody();
    }

    /**
     * Get search products results
     * Use this resource to get a list of products according to provided parameters. At least ean or phrase parameter is required. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#jak-znalezc-produkt\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#how-to-find-a-product\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is limited with Leaky Bucket mechanism, read more &lt;a href&#x3D;\&quot;../../tutorials/informacje-podstawowe-b21569boAI1#ograniczenie-liczby-zapytan-limity\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/basic-information-VL6YelvVKTn#limiting-the-number-of-queries-limits\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successful operation.
     * <p><b>401</b> - Unauthorized
     * <p><b>422</b> - One of parameters have invalid value.
     * @param ean The EAN values can include EAN, ISBN, and UPC identifier types. Parameter is depracated and will be removed in the future. Please use combination of phrase and mode (&#x60;GTIN&#x60;) parameters instead. (optional)
     * @param phrase Search phrase. (optional)
     * @param mode Search mode. If not specified, we are searching by GTIN, MPN, product&#39;s name, parameters, etc.  - &#x60;GTIN&#x60; - restricts the search filtering to GTINs (Global Trade Item Number), e.g. EAN, ISBN, UPC.  - &#x60;MPN&#x60; - restricts the search filtering to MPNs (Manufacturer Part Number). (optional)
     * @param language Language indicates the language for searching products. Allows to specify the language of the given phrase. (optional)
     * @param categoryId The category identifier to filter results. This can only be used when searching by phrase. (optional)
     * @param dynamicFilters You can filter and customize your search results to find exactly what you need by applying filters ids and their dictionary values to query according to the flowing pattern: id&#x3D;value. When the filter definition looks like:   &#x60;&#x60;&#x60;&#x60;   {     \&quot;id\&quot;: \&quot;127448\&quot;,     \&quot;name\&quot;: \&quot;Kolor\&quot;,     \&quot;type\&quot;: \&quot;SINGLE\&quot;,     \&quot;values\&quot;: [       {         \&quot;name\&quot;: \&quot;biały\&quot;,         \&quot;value\&quot;: \&quot;127448_2\&quot;       },       {         \&quot;name\&quot;: \&quot;czarny\&quot;,         \&quot;value\&quot;: \&quot;127448_1\&quot;       }     ]   }   &#x60;&#x60;&#x60;&#x60; You can use &#39;Kolor&#39; filter to query results, i.e.:   * &#x60;127448&#x3D;127448_2&#x60; for \&quot;biały\&quot;   * &#x60;127448&#x3D;127448_1&#x60; for \&quot;czarny\&quot;. (optional)
     * @param pageId A \&quot;cursor\&quot; to the next set of results. (optional)
     * @param searchFeatures Enables additional search options: - *SIMILAR_CATEGORIES* - searching in the indicated category (category.id) and in &#39;similar categories&#39; (works only if category.id is a leaf category). (optional)
     * @param includeDrafts Include products in draft state. (optional)
     * @return ResponseEntity&lt;GetSaleProductsResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<GetSaleProductsResponse> getSaleProductsWithHttpInfo(String ean, String phrase, String mode, String language, String categoryId, Map<String, String> dynamicFilters, String pageId, String searchFeatures, Boolean includeDrafts) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "ean", ean));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "phrase", phrase));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "mode", mode));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "language", language));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "category.id", categoryId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "Dynamic filters", dynamicFilters));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "page.id", pageId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "searchFeatures", searchFeatures));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "includeDrafts", includeDrafts));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<GetSaleProductsResponse> localReturnType = new ParameterizedTypeReference<GetSaleProductsResponse>() {};
        return apiClient.invokeAPI("/sale/products", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Propose changes in product
     * Use this resource to propose changes in product. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#jak-zglosic-blad-w-produkcie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#how-to-report-incorrect-data-in-a-product\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is limited to 100 suggestions per day for a single user.
     * <p><b>201</b> - Product changes proposed successfully.
     * <p><b>400</b> - Bad request.
     * <p><b>401</b> - Unauthorized.
     * <p><b>404</b> - Product with the given Id not found.
     * <p><b>422</b> - Unprocessable Entity.
     * @param productId The product identifier. (required)
     * @param productChangeProposalRequest  (required)
     * @param acceptLanguage Expected language of messages. (optional)
     * @return ProductChangeProposalDto
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ProductChangeProposalDto productChangeProposal(String productId, ProductChangeProposalRequest productChangeProposalRequest, String acceptLanguage) throws RestClientException {
        return productChangeProposalWithHttpInfo(productId, productChangeProposalRequest, acceptLanguage).getBody();
    }

    /**
     * Propose changes in product
     * Use this resource to propose changes in product. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#jak-zglosic-blad-w-produkcie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#how-to-report-incorrect-data-in-a-product\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is limited to 100 suggestions per day for a single user.
     * <p><b>201</b> - Product changes proposed successfully.
     * <p><b>400</b> - Bad request.
     * <p><b>401</b> - Unauthorized.
     * <p><b>404</b> - Product with the given Id not found.
     * <p><b>422</b> - Unprocessable Entity.
     * @param productId The product identifier. (required)
     * @param productChangeProposalRequest  (required)
     * @param acceptLanguage Expected language of messages. (optional)
     * @return ResponseEntity&lt;ProductChangeProposalDto&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<ProductChangeProposalDto> productChangeProposalWithHttpInfo(String productId, ProductChangeProposalRequest productChangeProposalRequest, String acceptLanguage) throws RestClientException {
        Object localVarPostBody = productChangeProposalRequest;
        
        // verify the required parameter 'productId' is set
        if (productId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'productId' when calling productChangeProposal");
        }
        
        // verify the required parameter 'productChangeProposalRequest' is set
        if (productChangeProposalRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'productChangeProposalRequest' when calling productChangeProposal");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("productId", productId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        if (acceptLanguage != null)
        localVarHeaderParams.add("Accept-Language", apiClient.parameterToString(acceptLanguage));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/vnd.allegro.public.v1+json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<ProductChangeProposalDto> localReturnType = new ParameterizedTypeReference<ProductChangeProposalDto>() {};
        return apiClient.invokeAPI("/sale/products/{productId}/change-proposals", HttpMethod.POST, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Propose a product
     * Use this resource to propose a product. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#jak-utworzyc-nowy-produkt\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#how-to-create-a-product\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Product proposed successfully.
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden - not allowed to access.
     * <p><b>409</b> - Product already exists. Url of the existing product is provided in the HTTP Location header field of the response.
     * <p><b>422</b> - Unprocessable Entity
     * @param productProposalsRequest  (required)
     * @param acceptLanguage Expected language of messages. (optional)
     * @return ProductProposalsResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ProductProposalsResponse proposeSaleProduct(ProductProposalsRequest productProposalsRequest, String acceptLanguage) throws RestClientException {
        return proposeSaleProductWithHttpInfo(productProposalsRequest, acceptLanguage).getBody();
    }

    /**
     * Propose a product
     * Use this resource to propose a product. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#jak-utworzyc-nowy-produkt\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#how-to-create-a-product\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Product proposed successfully.
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden - not allowed to access.
     * <p><b>409</b> - Product already exists. Url of the existing product is provided in the HTTP Location header field of the response.
     * <p><b>422</b> - Unprocessable Entity
     * @param productProposalsRequest  (required)
     * @param acceptLanguage Expected language of messages. (optional)
     * @return ResponseEntity&lt;ProductProposalsResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<ProductProposalsResponse> proposeSaleProductWithHttpInfo(ProductProposalsRequest productProposalsRequest, String acceptLanguage) throws RestClientException {
        Object localVarPostBody = productProposalsRequest;
        
        // verify the required parameter 'productProposalsRequest' is set
        if (productProposalsRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'productProposalsRequest' when calling proposeSaleProduct");
        }
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        if (acceptLanguage != null)
        localVarHeaderParams.add("Accept-Language", apiClient.parameterToString(acceptLanguage));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/vnd.allegro.public.v1+json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<ProductProposalsResponse> localReturnType = new ParameterizedTypeReference<ProductProposalsResponse>() {};
        return apiClient.invokeAPI("/sale/product-proposals", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
