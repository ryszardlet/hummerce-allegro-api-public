package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.AuthError;
import com.hummerce.modules.allegroApi.model.ErrorsHolder;
import com.hummerce.modules.allegroApi.model.NullableTurnoverDiscountDto;
import com.hummerce.modules.allegroApi.model.SellerCreateRebateRequestDto;
import com.hummerce.modules.allegroApi.model.SellerRebateDto;
import com.hummerce.modules.allegroApi.model.SellerRebatesDto;
import com.hummerce.modules.allegroApi.model.TurnoverDiscountDto;
import com.hummerce.modules.allegroApi.model.TurnoverDiscountRequest;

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
public class RebatesAndPromotionsApi {
    private ApiClient apiClient;

    public RebatesAndPromotionsApi() {
        this(new ApiClient());
    }

    public RebatesAndPromotionsApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Create/modify turnover discount for marketplace
     * Create or modify the turnover discount for the specified marketplace. Currently, the only supported marketplace is &#x60;allegro-business-cz&#x60;. &lt;br/&gt; Turnover discount is assigned to all offers available on the given marketplace. Only B2B users will see and be eligible for this discount. In order to create a turnover discount definition, you also have to be a B2B user. &lt;br/&gt; Created turnover discount becomes visible for B2B users with the first day of the next month. Since that day, B2B users begin cumulating their spending on your offers they purchased. Turnover cumulated within the month translate into appropriate percentage of the discount for all orders of your offers in the following month. &lt;br/&gt; Turnover discount created in a given month is susceptible for change only until the end of that month. After that, as mentioned before, turnover discount becomes available for the users and can no longer be modified instantly. Modifying turnover discount in such case will result in creation of the new definition of the discount. This new definition will become available for the users on the same basis that the previously created one, with the start of the next month. Also, similarly, newly created definition can be modified only until the the end of the month. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#utworz-lub-edytuj-rabat-obrotowy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../..//tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#create-or-edit-turnover-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully created/modified turnover discount for marketplace
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized action
     * <p><b>403</b> - Forbidden action
     * <p><b>404</b> - Marketplace not supported
     * <p><b>422</b> - Validation failed – request had correct syntax, but violated validation rules
     * @param marketplaceId Marketplace identifier. (required)
     * @param turnoverDiscountRequest request (required)
     * @return TurnoverDiscountDto
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public TurnoverDiscountDto createOrModifyTurnoverDiscountUsingPUT(String marketplaceId, TurnoverDiscountRequest turnoverDiscountRequest) throws RestClientException {
        return createOrModifyTurnoverDiscountUsingPUTWithHttpInfo(marketplaceId, turnoverDiscountRequest).getBody();
    }

    /**
     * Create/modify turnover discount for marketplace
     * Create or modify the turnover discount for the specified marketplace. Currently, the only supported marketplace is &#x60;allegro-business-cz&#x60;. &lt;br/&gt; Turnover discount is assigned to all offers available on the given marketplace. Only B2B users will see and be eligible for this discount. In order to create a turnover discount definition, you also have to be a B2B user. &lt;br/&gt; Created turnover discount becomes visible for B2B users with the first day of the next month. Since that day, B2B users begin cumulating their spending on your offers they purchased. Turnover cumulated within the month translate into appropriate percentage of the discount for all orders of your offers in the following month. &lt;br/&gt; Turnover discount created in a given month is susceptible for change only until the end of that month. After that, as mentioned before, turnover discount becomes available for the users and can no longer be modified instantly. Modifying turnover discount in such case will result in creation of the new definition of the discount. This new definition will become available for the users on the same basis that the previously created one, with the start of the next month. Also, similarly, newly created definition can be modified only until the the end of the month. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#utworz-lub-edytuj-rabat-obrotowy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../..//tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#create-or-edit-turnover-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully created/modified turnover discount for marketplace
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized action
     * <p><b>403</b> - Forbidden action
     * <p><b>404</b> - Marketplace not supported
     * <p><b>422</b> - Validation failed – request had correct syntax, but violated validation rules
     * @param marketplaceId Marketplace identifier. (required)
     * @param turnoverDiscountRequest request (required)
     * @return ResponseEntity&lt;TurnoverDiscountDto&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<TurnoverDiscountDto> createOrModifyTurnoverDiscountUsingPUTWithHttpInfo(String marketplaceId, TurnoverDiscountRequest turnoverDiscountRequest) throws RestClientException {
        Object localVarPostBody = turnoverDiscountRequest;
        
        // verify the required parameter 'marketplaceId' is set
        if (marketplaceId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'marketplaceId' when calling createOrModifyTurnoverDiscountUsingPUT");
        }
        
        // verify the required parameter 'turnoverDiscountRequest' is set
        if (turnoverDiscountRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'turnoverDiscountRequest' when calling createOrModifyTurnoverDiscountUsingPUT");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("marketplaceId", marketplaceId);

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

        ParameterizedTypeReference<TurnoverDiscountDto> localReturnType = new ParameterizedTypeReference<TurnoverDiscountDto>() {};
        return apiClient.invokeAPI("/sale/turnover-discount/{marketplaceId}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Create a new promotion
     * This endpoint creates a new promotion. You can create promotions only if your base marketplace is &#x60;allegro-pl&#x60;. Created promotions are visible only on the &#x60;allegro-pl&#x60; marketplace. You can define the following types of promotions: 1. Large order discount &lt;br&gt; Only company users will see and be eligible for this type of promotion. In order to create a large order discount, you also have to be a company user. Furthermore, you are allowed to have only one active order discount at a time. Define a promotion with a single benefit of type **LARGE_ORDER_DISCOUNT** and a single criterion of type **ALL_OFFERS**. The benefit specification should contain a list of order value based discount thresholds. Threshold&#39;s order value defines the minimum total value of an order for which the threshold is applicable (&#x60;lowerBound&#x60;). Threshold&#39;s discount defines the discount percentage applied when the threshold is applied. The percentage&#39;s fractional part must be equal to 0. Only the highest applicable threshold (if any) will be applied to the total value of the order. A threshold with a higher order value than another threshold in the order discount must also have a higher discount. Large order discount is assigned automatically to all seller&#39;s offers. Moreover, it will be assigned to all newly added seller&#39;s offers once activated. Please note that it may take some time to propagate this type of promotion to all of your offers. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#dodaj-rabat\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#add-large-order-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. 2. Wholesale price list &lt;br&gt; Only company users will see and be eligible for this type of promotion. In order to create a wholesale price list, you also have to be a company user. Define a promotion with a single benefit of type **WHOLESALE_PRICE_LIST** and a single criterion of type **OFFERS_ASSIGNED_EXTERNALLY**. The benefit specification should contain a name (it will be visible to you only) and a list of quantity based discount thresholds. Threshold&#39;s quantity defines the minimum number of units of an offer for which the threshold is applicable (&#x60;lowerBound&#x60;). Threshold&#39;s discount defines the discount percentage applied when the threshold is applied. The percentage&#39;s fractional part must be equal to 0. Only the highest applicable threshold (if any) will be applied to the total price of units of the offer bought. A threshold with a higher quantity than another threshold in the price list must also have a higher discount. In order to assign offers to a wholesale price list, use &#x60;discounts&#x60; field in &lt;a href&#x3D;\&quot;#operation/modificationCommandUsingPUT\&quot;&gt;batch offer modification&lt;/a&gt;. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#dodaj-cennik-hurtowy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#add-wholesale-price-list\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. 3. Multipack &lt;br&gt; In order to create a new multipack, you have to define a promotion with a single benefit of type **UNIT_PERCENTAGE_DISCOUNT** and a single criterion of type **CONTAINS_OFFERS**. The benefit specification should contain a configuration section with a percentage which indicates the specific discount for the discounted offer. This percentage should be an integer value greater than 15 for quantity 2, greater than 30 for quantity 3, greater than 40 for quantity 4, greater than 50 for quantity 5 and lower than or equal to 100. The specification should also contain a trigger section with a field forEachQuantity that defines the amount of items in the multipack which is necessary to trigger the benefit. Additionally, the discountedNumber field must be set to 1 by default as you can only discount one unit in a multipack. Finally, the offer criterion specifies the offer for which the multipack promotion will take effect. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#dodaj-rabat-ilosciowy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#add-quantitative-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt; 4. Cross-offer multipack &lt;br&gt; A cross-offer multipack is created in the same fashion as a standard multipack. The only difference is that you need to pass more than 1 offer in the offer criterion section. This group of offers is then considered as a pool from which users can pick and choose forEachQuantity offers and the cheapest of them gets a discount.
     * <p><b>201</b> - Successfully created the requested promotion
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized action
     * <p><b>403</b> - Forbidden action
     * <p><b>404</b> - Offer/Offers not found
     * <p><b>412</b> - Validation failed – request had correct syntax, but promotion properties exceeds acceptable limits
     * <p><b>422</b> - Validation failed – request had correct syntax, but violated validation rules
     * @param sellerCreateRebateRequestDto  (required)
     * @return SellerRebateDto
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public SellerRebateDto createPromotionUsingPOST1(SellerCreateRebateRequestDto sellerCreateRebateRequestDto) throws RestClientException {
        return createPromotionUsingPOST1WithHttpInfo(sellerCreateRebateRequestDto).getBody();
    }

    /**
     * Create a new promotion
     * This endpoint creates a new promotion. You can create promotions only if your base marketplace is &#x60;allegro-pl&#x60;. Created promotions are visible only on the &#x60;allegro-pl&#x60; marketplace. You can define the following types of promotions: 1. Large order discount &lt;br&gt; Only company users will see and be eligible for this type of promotion. In order to create a large order discount, you also have to be a company user. Furthermore, you are allowed to have only one active order discount at a time. Define a promotion with a single benefit of type **LARGE_ORDER_DISCOUNT** and a single criterion of type **ALL_OFFERS**. The benefit specification should contain a list of order value based discount thresholds. Threshold&#39;s order value defines the minimum total value of an order for which the threshold is applicable (&#x60;lowerBound&#x60;). Threshold&#39;s discount defines the discount percentage applied when the threshold is applied. The percentage&#39;s fractional part must be equal to 0. Only the highest applicable threshold (if any) will be applied to the total value of the order. A threshold with a higher order value than another threshold in the order discount must also have a higher discount. Large order discount is assigned automatically to all seller&#39;s offers. Moreover, it will be assigned to all newly added seller&#39;s offers once activated. Please note that it may take some time to propagate this type of promotion to all of your offers. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#dodaj-rabat\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#add-large-order-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. 2. Wholesale price list &lt;br&gt; Only company users will see and be eligible for this type of promotion. In order to create a wholesale price list, you also have to be a company user. Define a promotion with a single benefit of type **WHOLESALE_PRICE_LIST** and a single criterion of type **OFFERS_ASSIGNED_EXTERNALLY**. The benefit specification should contain a name (it will be visible to you only) and a list of quantity based discount thresholds. Threshold&#39;s quantity defines the minimum number of units of an offer for which the threshold is applicable (&#x60;lowerBound&#x60;). Threshold&#39;s discount defines the discount percentage applied when the threshold is applied. The percentage&#39;s fractional part must be equal to 0. Only the highest applicable threshold (if any) will be applied to the total price of units of the offer bought. A threshold with a higher quantity than another threshold in the price list must also have a higher discount. In order to assign offers to a wholesale price list, use &#x60;discounts&#x60; field in &lt;a href&#x3D;\&quot;#operation/modificationCommandUsingPUT\&quot;&gt;batch offer modification&lt;/a&gt;. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#dodaj-cennik-hurtowy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#add-wholesale-price-list\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. 3. Multipack &lt;br&gt; In order to create a new multipack, you have to define a promotion with a single benefit of type **UNIT_PERCENTAGE_DISCOUNT** and a single criterion of type **CONTAINS_OFFERS**. The benefit specification should contain a configuration section with a percentage which indicates the specific discount for the discounted offer. This percentage should be an integer value greater than 15 for quantity 2, greater than 30 for quantity 3, greater than 40 for quantity 4, greater than 50 for quantity 5 and lower than or equal to 100. The specification should also contain a trigger section with a field forEachQuantity that defines the amount of items in the multipack which is necessary to trigger the benefit. Additionally, the discountedNumber field must be set to 1 by default as you can only discount one unit in a multipack. Finally, the offer criterion specifies the offer for which the multipack promotion will take effect. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#dodaj-rabat-ilosciowy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#add-quantitative-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt; 4. Cross-offer multipack &lt;br&gt; A cross-offer multipack is created in the same fashion as a standard multipack. The only difference is that you need to pass more than 1 offer in the offer criterion section. This group of offers is then considered as a pool from which users can pick and choose forEachQuantity offers and the cheapest of them gets a discount.
     * <p><b>201</b> - Successfully created the requested promotion
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized action
     * <p><b>403</b> - Forbidden action
     * <p><b>404</b> - Offer/Offers not found
     * <p><b>412</b> - Validation failed – request had correct syntax, but promotion properties exceeds acceptable limits
     * <p><b>422</b> - Validation failed – request had correct syntax, but violated validation rules
     * @param sellerCreateRebateRequestDto  (required)
     * @return ResponseEntity&lt;SellerRebateDto&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<SellerRebateDto> createPromotionUsingPOST1WithHttpInfo(SellerCreateRebateRequestDto sellerCreateRebateRequestDto) throws RestClientException {
        Object localVarPostBody = sellerCreateRebateRequestDto;
        
        // verify the required parameter 'sellerCreateRebateRequestDto' is set
        if (sellerCreateRebateRequestDto == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'sellerCreateRebateRequestDto' when calling createPromotionUsingPOST1");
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

        ParameterizedTypeReference<SellerRebateDto> localReturnType = new ParameterizedTypeReference<SellerRebateDto>() {};
        return apiClient.invokeAPI("/sale/loyalty/promotions", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Deactivate a promotion by id
     * Use this resource to deactivate the requested promotion. You need to use its unique id. &lt;br&gt; Read more about: Large order discount &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#usun-rabat\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#remove-large-order-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;, Wholesale price list &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#usun-cennik\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#remove-wholesale-price-list\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;, Multipack &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#usun-rabat-ilosciowy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#remove-an-quantitative-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>204</b> - Successfully deactivated the requested promotion
     * <p><b>401</b> - Unauthorized action
     * <p><b>404</b> - Promotion not found
     * @param promotionId Promotion identifier. (required)
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public void deactivatePromotionUsingDELETE(String promotionId) throws RestClientException {
        deactivatePromotionUsingDELETEWithHttpInfo(promotionId);
    }

    /**
     * Deactivate a promotion by id
     * Use this resource to deactivate the requested promotion. You need to use its unique id. &lt;br&gt; Read more about: Large order discount &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#usun-rabat\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#remove-large-order-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;, Wholesale price list &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#usun-cennik\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#remove-wholesale-price-list\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;, Multipack &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#usun-rabat-ilosciowy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#remove-an-quantitative-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>204</b> - Successfully deactivated the requested promotion
     * <p><b>401</b> - Unauthorized action
     * <p><b>404</b> - Promotion not found
     * @param promotionId Promotion identifier. (required)
     * @return ResponseEntity&lt;Void&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Void> deactivatePromotionUsingDELETEWithHttpInfo(String promotionId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'promotionId' is set
        if (promotionId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'promotionId' when calling deactivatePromotionUsingDELETE");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("promotionId", promotionId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json", "*/*"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<Void> localReturnType = new ParameterizedTypeReference<Void>() {};
        return apiClient.invokeAPI("/sale/loyalty/promotions/{promotionId}", HttpMethod.DELETE, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Deactivate turnover discount for marketplace
     * Deactivate turnover discount for a given marketplace. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#deaktywuj-rabat-obrotowy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#deactivate-turnover-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. Currently, the only supported marketplace is &#x60;allegro-business-cz&#x60;. &lt;br/&gt; Turnover discount will stop being cumulated with the end of the current month. Discount based on cumulated turnover will stop being applied with the end of the next month. After that, the discount will be completely deactivated. &lt;br/&gt; When deactivating the discount that still has &#x60;ACTIVATING&#x60; status, turnover discount is deactivated immediately. In that case, no turnover discount will start being cumulated with the new month.
     * <p><b>200</b> - Turnover discount for marketplace after deactivation
     * <p><b>204</b> - Discount with &#x60;ACTIVATING&#x60; status was deactivated
     * <p><b>401</b> - Unauthorized action
     * <p><b>403</b> - Forbidden action
     * <p><b>404</b> - Marketplace not supported
     * @param marketplaceId Marketplace identifier. (required)
     * @return TurnoverDiscountDto
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public TurnoverDiscountDto deactivateTurnoverDiscountsUsingPUT(String marketplaceId) throws RestClientException {
        return deactivateTurnoverDiscountsUsingPUTWithHttpInfo(marketplaceId).getBody();
    }

    /**
     * Deactivate turnover discount for marketplace
     * Deactivate turnover discount for a given marketplace. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#deaktywuj-rabat-obrotowy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#deactivate-turnover-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. Currently, the only supported marketplace is &#x60;allegro-business-cz&#x60;. &lt;br/&gt; Turnover discount will stop being cumulated with the end of the current month. Discount based on cumulated turnover will stop being applied with the end of the next month. After that, the discount will be completely deactivated. &lt;br/&gt; When deactivating the discount that still has &#x60;ACTIVATING&#x60; status, turnover discount is deactivated immediately. In that case, no turnover discount will start being cumulated with the new month.
     * <p><b>200</b> - Turnover discount for marketplace after deactivation
     * <p><b>204</b> - Discount with &#x60;ACTIVATING&#x60; status was deactivated
     * <p><b>401</b> - Unauthorized action
     * <p><b>403</b> - Forbidden action
     * <p><b>404</b> - Marketplace not supported
     * @param marketplaceId Marketplace identifier. (required)
     * @return ResponseEntity&lt;TurnoverDiscountDto&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<TurnoverDiscountDto> deactivateTurnoverDiscountsUsingPUTWithHttpInfo(String marketplaceId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'marketplaceId' is set
        if (marketplaceId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'marketplaceId' when calling deactivateTurnoverDiscountsUsingPUT");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("marketplaceId", marketplaceId);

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

        ParameterizedTypeReference<TurnoverDiscountDto> localReturnType = new ParameterizedTypeReference<TurnoverDiscountDto>() {};
        return apiClient.invokeAPI("/sale/turnover-discount/{marketplaceId}/deactivate", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get a promotion data by id
     * &lt;br&gt; Use this resource to return the requested promotion. You need to use its unique id. &lt;br&gt; Read more about: Large order discount &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-informacje-o-rabacie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#retrieve-information-about-large-order-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;, Wholesale price list &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-informacje-o-cenniku\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#retrieve-information-about-wholesale-price-list\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;, Multipack &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-informacje-o-rabacie-ilosciowym\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#information-about-an-quantitative-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully returned the requested promotion
     * <p><b>401</b> - Unauthorized action
     * <p><b>404</b> - Promotion not found
     * @param promotionId Promotion identifier. (required)
     * @return SellerRebateDto
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public SellerRebateDto getPromotionUsingGET(String promotionId) throws RestClientException {
        return getPromotionUsingGETWithHttpInfo(promotionId).getBody();
    }

    /**
     * Get a promotion data by id
     * &lt;br&gt; Use this resource to return the requested promotion. You need to use its unique id. &lt;br&gt; Read more about: Large order discount &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-informacje-o-rabacie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#retrieve-information-about-large-order-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;, Wholesale price list &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-informacje-o-cenniku\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#retrieve-information-about-wholesale-price-list\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;, Multipack &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-informacje-o-rabacie-ilosciowym\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#information-about-an-quantitative-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully returned the requested promotion
     * <p><b>401</b> - Unauthorized action
     * <p><b>404</b> - Promotion not found
     * @param promotionId Promotion identifier. (required)
     * @return ResponseEntity&lt;SellerRebateDto&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<SellerRebateDto> getPromotionUsingGETWithHttpInfo(String promotionId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'promotionId' is set
        if (promotionId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'promotionId' when calling getPromotionUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("promotionId", promotionId);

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

        ParameterizedTypeReference<SellerRebateDto> localReturnType = new ParameterizedTypeReference<SellerRebateDto>() {};
        return apiClient.invokeAPI("/sale/loyalty/promotions/{promotionId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the list of turnover discounts
     * Get a list of turnover discounts for all supported marketplaces. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-liste-rabatow-obrotowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#retrieve-the-list-of-turnover-discounts\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. Currently, the only supported marketplace is &#x60;allegro-business-cz&#x60;. &lt;br/&gt; Turnover discount for the marketplace can have one of the three statuses: 1. &#x60;ACTIVATING&#x60; - neither accumulation of the turnover, nor applying of the discount has started yet. Turnover will be being accumulated from the beginning of the next month. 2. &#x60;ACTIVE&#x60; - there is ongoing accumulation of the turnover and/or applying of the discount. The latest discount definition does not have fields &#x60;cumulatingToDate&#x60; and &#x60;spendingToDate&#x60; set to a specific date. There may be multiple (up to 3) definitions of the discount returned for each marketplace. Only one definition can be accumulated against, and only one definition can be applied at the same time - appropriate periods from different definitions will not overlap. 3. &#x60;DEACTIVATING&#x60; - there is ongoing accumulation of the turnover and/or applying of the discount. Accumulation of the turnover will be continued until &#x60;cumulatingToDate&#x60; of the last definition. Applying of the discount will be continued until &#x60;spendingToDate&#x60; of the last definition.
     * <p><b>200</b> - List of turnover discounts for marketplaces
     * <p><b>401</b> - Unauthorized action
     * <p><b>403</b> - Forbidden action
     * @param marketplaceId List of marketplace identifiers. Only turnover discounts for specified marketplaces are returned. &lt;br/&gt; Currently, only &#x60;allegro-business-cz&#x60; is supported. (optional)
     * @return List&lt;NullableTurnoverDiscountDto&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public List<NullableTurnoverDiscountDto> getTurnoverDiscountsUsingGET(List<String> marketplaceId) throws RestClientException {
        return getTurnoverDiscountsUsingGETWithHttpInfo(marketplaceId).getBody();
    }

    /**
     * Get the list of turnover discounts
     * Get a list of turnover discounts for all supported marketplaces. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-liste-rabatow-obrotowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#retrieve-the-list-of-turnover-discounts\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. Currently, the only supported marketplace is &#x60;allegro-business-cz&#x60;. &lt;br/&gt; Turnover discount for the marketplace can have one of the three statuses: 1. &#x60;ACTIVATING&#x60; - neither accumulation of the turnover, nor applying of the discount has started yet. Turnover will be being accumulated from the beginning of the next month. 2. &#x60;ACTIVE&#x60; - there is ongoing accumulation of the turnover and/or applying of the discount. The latest discount definition does not have fields &#x60;cumulatingToDate&#x60; and &#x60;spendingToDate&#x60; set to a specific date. There may be multiple (up to 3) definitions of the discount returned for each marketplace. Only one definition can be accumulated against, and only one definition can be applied at the same time - appropriate periods from different definitions will not overlap. 3. &#x60;DEACTIVATING&#x60; - there is ongoing accumulation of the turnover and/or applying of the discount. Accumulation of the turnover will be continued until &#x60;cumulatingToDate&#x60; of the last definition. Applying of the discount will be continued until &#x60;spendingToDate&#x60; of the last definition.
     * <p><b>200</b> - List of turnover discounts for marketplaces
     * <p><b>401</b> - Unauthorized action
     * <p><b>403</b> - Forbidden action
     * @param marketplaceId List of marketplace identifiers. Only turnover discounts for specified marketplaces are returned. &lt;br/&gt; Currently, only &#x60;allegro-business-cz&#x60; is supported. (optional)
     * @return ResponseEntity&lt;List&lt;NullableTurnoverDiscountDto&gt;&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<List<NullableTurnoverDiscountDto>> getTurnoverDiscountsUsingGETWithHttpInfo(List<String> marketplaceId) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(ApiClient.CollectionFormat.valueOf("multi".toUpperCase(Locale.ROOT)), "marketplaceId", marketplaceId));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<List<NullableTurnoverDiscountDto>> localReturnType = new ParameterizedTypeReference<List<NullableTurnoverDiscountDto>>() {};
        return apiClient.invokeAPI("/sale/turnover-discount", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the user&#39;s list of promotions
     * Get a list of promotions defined by the authorized user and filtered by promotion type. &lt;p&gt;Restrictions:&lt;/p&gt; &lt;p&gt;Filtering by promotion type is required.&lt;/p&gt; &lt;p&gt;Sum of limit and offset must be equal to or lower than 50000. Limit must be equal to or lower than 5000.&lt;/p&gt; &lt;p&gt;Example:&lt;/p&gt; &lt;p&gt;offset &#x3D; 49950 and limit &#x3D; 50 will return promotions&lt;/p&gt; &lt;p&gt;offset &#x3D; 49950 and limit &#x3D; 51 will return 422 http error&lt;/p&gt; &lt;p&gt;offset &#x3D; 0 and limit &#x3D; 5000 will return promotions&lt;/p&gt; &lt;p&gt;offset &#x3D; 0 and limit &#x3D; 5001 will return 422 http error&lt;/p&gt; &lt;p&gt;Read more about: Large order discount &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-dostepne-rabaty\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#retrieve-large-order-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;, Wholesale price list &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-dostepne-cenniki\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#retrieve-wholesale-price-lists\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;, Multipack &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-dostepne-rabaty-ilosciowe\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#retrieve-promotional-sets\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.&lt;/p&gt;
     * <p><b>200</b> - Successfully returned the requested list of promotions
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized action
     * <p><b>422</b> - Restrictions were not satisfied
     * @param promotionType Filter by promotion type. (required)
     * @param limit Limit of promotions per page. (optional, default to 50)
     * @param offset Distance between the beginning of the document and the point from which promotions are returned. (optional, default to 0)
     * @param offerId Filter by offer id. No promotions with &#x60;OFFERS_ASSIGNED_EXTERNALLY&#x60; or &#x60;ALL_OFFERS&#x60; criteria will be returned if this parameter is present. (optional)
     * @return SellerRebatesDto
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public SellerRebatesDto listSellerPromotionsUsingGET1(String promotionType, Integer limit, Integer offset, String offerId) throws RestClientException {
        return listSellerPromotionsUsingGET1WithHttpInfo(promotionType, limit, offset, offerId).getBody();
    }

    /**
     * Get the user&#39;s list of promotions
     * Get a list of promotions defined by the authorized user and filtered by promotion type. &lt;p&gt;Restrictions:&lt;/p&gt; &lt;p&gt;Filtering by promotion type is required.&lt;/p&gt; &lt;p&gt;Sum of limit and offset must be equal to or lower than 50000. Limit must be equal to or lower than 5000.&lt;/p&gt; &lt;p&gt;Example:&lt;/p&gt; &lt;p&gt;offset &#x3D; 49950 and limit &#x3D; 50 will return promotions&lt;/p&gt; &lt;p&gt;offset &#x3D; 49950 and limit &#x3D; 51 will return 422 http error&lt;/p&gt; &lt;p&gt;offset &#x3D; 0 and limit &#x3D; 5000 will return promotions&lt;/p&gt; &lt;p&gt;offset &#x3D; 0 and limit &#x3D; 5001 will return 422 http error&lt;/p&gt; &lt;p&gt;Read more about: Large order discount &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-dostepne-rabaty\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#retrieve-large-order-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;, Wholesale price list &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-dostepne-cenniki\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#retrieve-wholesale-price-lists\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;, Multipack &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-dostepne-rabaty-ilosciowe\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#retrieve-promotional-sets\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.&lt;/p&gt;
     * <p><b>200</b> - Successfully returned the requested list of promotions
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized action
     * <p><b>422</b> - Restrictions were not satisfied
     * @param promotionType Filter by promotion type. (required)
     * @param limit Limit of promotions per page. (optional, default to 50)
     * @param offset Distance between the beginning of the document and the point from which promotions are returned. (optional, default to 0)
     * @param offerId Filter by offer id. No promotions with &#x60;OFFERS_ASSIGNED_EXTERNALLY&#x60; or &#x60;ALL_OFFERS&#x60; criteria will be returned if this parameter is present. (optional)
     * @return ResponseEntity&lt;SellerRebatesDto&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<SellerRebatesDto> listSellerPromotionsUsingGET1WithHttpInfo(String promotionType, Integer limit, Integer offset, String offerId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'promotionType' is set
        if (promotionType == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'promotionType' when calling listSellerPromotionsUsingGET1");
        }
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offer.id", offerId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "promotionType", promotionType));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<SellerRebatesDto> localReturnType = new ParameterizedTypeReference<SellerRebatesDto>() {};
        return apiClient.invokeAPI("/sale/loyalty/promotions", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Modify a promotion
     * Use this resource to update a promotion by its unique id. &lt;br&gt; It supports editing bundle&#39;s discount, wholesale price lists and large order discounts. Read more about: Large order discount &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#edytuj-progi-rabatowe\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#edit-discount-thresholds\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;, Wholesale price list &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#edytuj-cennik\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#edit-wholesale-price-list\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully updated the requested promotion
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized action
     * <p><b>403</b> - Forbidden action
     * <p><b>404</b> - Promotion not found
     * <p><b>422</b> - Validation failed – request had correct syntax, but violated validation rules
     * @param promotionId Promotion identifier. (required)
     * @param sellerCreateRebateRequestDto  (required)
     * @return SellerRebateDto
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public SellerRebateDto updatePromotionUsingPUT(String promotionId, SellerCreateRebateRequestDto sellerCreateRebateRequestDto) throws RestClientException {
        return updatePromotionUsingPUTWithHttpInfo(promotionId, sellerCreateRebateRequestDto).getBody();
    }

    /**
     * Modify a promotion
     * Use this resource to update a promotion by its unique id. &lt;br&gt; It supports editing bundle&#39;s discount, wholesale price lists and large order discounts. Read more about: Large order discount &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#edytuj-progi-rabatowe\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#edit-discount-thresholds\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;, Wholesale price list &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#edytuj-cennik\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#edit-wholesale-price-list\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully updated the requested promotion
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized action
     * <p><b>403</b> - Forbidden action
     * <p><b>404</b> - Promotion not found
     * <p><b>422</b> - Validation failed – request had correct syntax, but violated validation rules
     * @param promotionId Promotion identifier. (required)
     * @param sellerCreateRebateRequestDto  (required)
     * @return ResponseEntity&lt;SellerRebateDto&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<SellerRebateDto> updatePromotionUsingPUTWithHttpInfo(String promotionId, SellerCreateRebateRequestDto sellerCreateRebateRequestDto) throws RestClientException {
        Object localVarPostBody = sellerCreateRebateRequestDto;
        
        // verify the required parameter 'promotionId' is set
        if (promotionId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'promotionId' when calling updatePromotionUsingPUT");
        }
        
        // verify the required parameter 'sellerCreateRebateRequestDto' is set
        if (sellerCreateRebateRequestDto == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'sellerCreateRebateRequestDto' when calling updatePromotionUsingPUT");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("promotionId", promotionId);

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

        ParameterizedTypeReference<SellerRebateDto> localReturnType = new ParameterizedTypeReference<SellerRebateDto>() {};
        return apiClient.invokeAPI("/sale/loyalty/promotions/{promotionId}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
