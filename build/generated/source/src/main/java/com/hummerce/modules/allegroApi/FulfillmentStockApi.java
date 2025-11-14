package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.ErrorsHolder;
import com.hummerce.modules.allegroApi.model.StockProductList;
import java.util.UUID;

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
public class FulfillmentStockApi {
    private ApiClient apiClient;

    public FulfillmentStockApi() {
        this(new ApiClient());
    }

    public FulfillmentStockApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Get available stock
     * Use this resource to get a list of the products belonging to the seller, which are in Allegro Warehouse. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#jak-pobrac-aktualne-stany-magazynowe\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#get-available-stock\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns available stock for the seller.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Invalid request parameters.
     * @param acceptLanguage Expected language of product name translation. (optional, default to en-US)
     * @param offset The offset of elements in the response. Ignored for text/csv content type. (optional, default to 0)
     * @param limit Maximum number of elements in response. Ignored for text/csv content type. (optional, default to 50)
     * @param phrase Filtering search results by product name. (optional)
     * @param sort Defines how elements are sorted in response. Minus sign can be added to imply descending sort order. Ignored for text/csv content type. Possible values for the \&quot;sort\&quot; parameter:   * -available - sorting by quantity of available products (descending)   * available - sorting by quantity of available products (ascending)   * -unfulfillable - sorting by quantity of unfulfillable products (descending)   * unfulfillable - sorting by quantity of unfulfillable products (ascending)   * -name - sorting by product’s name (descending)   * name - sorting by product’s name (ascending)   * lastWeekSalesAverage - sorting by product last week average sales (ascending)   * -lastWeekSalesAverage - sorting by product last week average sales (descending)   * reserve - sorting by reserve.outOfStockIn field (ascending)   * -reserve - sorting by reserve.outOfStockIn field (descending)   * lastThirtyDaysSalesSum - sorting by product last month sum sales (ascending)   * -lastThirtyDaysSalesSum - sorting by product last month sum sales (descending)   * storageFee - sorting by storage fee (ascending). The order by fee status is: NOT_APPLICABLE, then CHARGED ordered by amountGross ascending.   * -storageFee - sorting by storage fee (descending). The order by fee status is: CHARGED ordered by amountGross descending, then NOT_APPLICABLE. (optional, default to name)
     * @param productId Filtering search results by fulfillment product identifier. Ignored for text/csv content type. (optional)
     * @param productAvailability Filtering search results by availability. (optional)
     * @param productStatus Filtering search results by status. (optional)
     * @param asnStatus Filtering search results by ASN status. Following values are allowed: SUBMITTED - Advanced Ship Notice document has been submitted and it contains a particular product. Only the products that have ASN with products on it are returned. NOT_FOUND - Advanced Ship Notice that contains a particular product was not found. It has not been submitted, may be expired, or products have already been delivered to the warehouse. Only the products that don&#39;t have related ASN with products on it are returned. (optional)
     * @param outOfStockInFrom Filter by products with outOfStockIn greater than or equal. (optional)
     * @param outOfStockInTo Filter by products with outOfStockIn less than or equal. (optional)
     * @return StockProductList
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public StockProductList getFulfillmentStock(String acceptLanguage, Integer offset, Integer limit, String phrase, String sort, UUID productId, List<String> productAvailability, String productStatus, String asnStatus, Integer outOfStockInFrom, Integer outOfStockInTo) throws RestClientException {
        return getFulfillmentStockWithHttpInfo(acceptLanguage, offset, limit, phrase, sort, productId, productAvailability, productStatus, asnStatus, outOfStockInFrom, outOfStockInTo).getBody();
    }

    /**
     * Get available stock
     * Use this resource to get a list of the products belonging to the seller, which are in Allegro Warehouse. Read more: &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-0ADwgOLqWSw#jak-pobrac-aktualne-stany-magazynowe\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/one-fulfillment-by-allegro-4R9dXyMPlc9#get-available-stock\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns available stock for the seller.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Invalid request parameters.
     * @param acceptLanguage Expected language of product name translation. (optional, default to en-US)
     * @param offset The offset of elements in the response. Ignored for text/csv content type. (optional, default to 0)
     * @param limit Maximum number of elements in response. Ignored for text/csv content type. (optional, default to 50)
     * @param phrase Filtering search results by product name. (optional)
     * @param sort Defines how elements are sorted in response. Minus sign can be added to imply descending sort order. Ignored for text/csv content type. Possible values for the \&quot;sort\&quot; parameter:   * -available - sorting by quantity of available products (descending)   * available - sorting by quantity of available products (ascending)   * -unfulfillable - sorting by quantity of unfulfillable products (descending)   * unfulfillable - sorting by quantity of unfulfillable products (ascending)   * -name - sorting by product’s name (descending)   * name - sorting by product’s name (ascending)   * lastWeekSalesAverage - sorting by product last week average sales (ascending)   * -lastWeekSalesAverage - sorting by product last week average sales (descending)   * reserve - sorting by reserve.outOfStockIn field (ascending)   * -reserve - sorting by reserve.outOfStockIn field (descending)   * lastThirtyDaysSalesSum - sorting by product last month sum sales (ascending)   * -lastThirtyDaysSalesSum - sorting by product last month sum sales (descending)   * storageFee - sorting by storage fee (ascending). The order by fee status is: NOT_APPLICABLE, then CHARGED ordered by amountGross ascending.   * -storageFee - sorting by storage fee (descending). The order by fee status is: CHARGED ordered by amountGross descending, then NOT_APPLICABLE. (optional, default to name)
     * @param productId Filtering search results by fulfillment product identifier. Ignored for text/csv content type. (optional)
     * @param productAvailability Filtering search results by availability. (optional)
     * @param productStatus Filtering search results by status. (optional)
     * @param asnStatus Filtering search results by ASN status. Following values are allowed: SUBMITTED - Advanced Ship Notice document has been submitted and it contains a particular product. Only the products that have ASN with products on it are returned. NOT_FOUND - Advanced Ship Notice that contains a particular product was not found. It has not been submitted, may be expired, or products have already been delivered to the warehouse. Only the products that don&#39;t have related ASN with products on it are returned. (optional)
     * @param outOfStockInFrom Filter by products with outOfStockIn greater than or equal. (optional)
     * @param outOfStockInTo Filter by products with outOfStockIn less than or equal. (optional)
     * @return ResponseEntity&lt;StockProductList&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<StockProductList> getFulfillmentStockWithHttpInfo(String acceptLanguage, Integer offset, Integer limit, String phrase, String sort, UUID productId, List<String> productAvailability, String productStatus, String asnStatus, Integer outOfStockInFrom, Integer outOfStockInTo) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "phrase", phrase));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "sort", sort));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "productId", productId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(ApiClient.CollectionFormat.valueOf("multi".toUpperCase(Locale.ROOT)), "productAvailability", productAvailability));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "productStatus", productStatus));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "asnStatus", asnStatus));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "outOfStockInFrom", outOfStockInFrom));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "outOfStockInTo", outOfStockInTo));

        if (acceptLanguage != null)
        localVarHeaderParams.add("Accept-Language", apiClient.parameterToString(acceptLanguage));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json", "text/csv", "application/json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<StockProductList> localReturnType = new ParameterizedTypeReference<StockProductList>() {};
        return apiClient.invokeAPI("/fulfillment/stock", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
