# RebatesAndPromotionsApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createOrModifyTurnoverDiscountUsingPUT**](RebatesAndPromotionsApi.md#createOrModifyTurnoverDiscountUsingPUT) | **PUT** /sale/turnover-discount/{marketplaceId} | Create/modify turnover discount for marketplace |
| [**createPromotionUsingPOST1**](RebatesAndPromotionsApi.md#createPromotionUsingPOST1) | **POST** /sale/loyalty/promotions | Create a new promotion |
| [**deactivatePromotionUsingDELETE**](RebatesAndPromotionsApi.md#deactivatePromotionUsingDELETE) | **DELETE** /sale/loyalty/promotions/{promotionId} | Deactivate a promotion by id |
| [**deactivateTurnoverDiscountsUsingPUT**](RebatesAndPromotionsApi.md#deactivateTurnoverDiscountsUsingPUT) | **PUT** /sale/turnover-discount/{marketplaceId}/deactivate | Deactivate turnover discount for marketplace |
| [**getPromotionUsingGET**](RebatesAndPromotionsApi.md#getPromotionUsingGET) | **GET** /sale/loyalty/promotions/{promotionId} | Get a promotion data by id |
| [**getTurnoverDiscountsUsingGET**](RebatesAndPromotionsApi.md#getTurnoverDiscountsUsingGET) | **GET** /sale/turnover-discount | Get the list of turnover discounts |
| [**listSellerPromotionsUsingGET1**](RebatesAndPromotionsApi.md#listSellerPromotionsUsingGET1) | **GET** /sale/loyalty/promotions | Get the user&#39;s list of promotions |
| [**updatePromotionUsingPUT**](RebatesAndPromotionsApi.md#updatePromotionUsingPUT) | **PUT** /sale/loyalty/promotions/{promotionId} | Modify a promotion |



## createOrModifyTurnoverDiscountUsingPUT

> TurnoverDiscountDto createOrModifyTurnoverDiscountUsingPUT(marketplaceId, turnoverDiscountRequest)

Create/modify turnover discount for marketplace

Create or modify the turnover discount for the specified marketplace. Currently, the only supported marketplace is &#x60;allegro-business-cz&#x60;. &lt;br/&gt; Turnover discount is assigned to all offers available on the given marketplace. Only B2B users will see and be eligible for this discount. In order to create a turnover discount definition, you also have to be a B2B user. &lt;br/&gt; Created turnover discount becomes visible for B2B users with the first day of the next month. Since that day, B2B users begin cumulating their spending on your offers they purchased. Turnover cumulated within the month translate into appropriate percentage of the discount for all orders of your offers in the following month. &lt;br/&gt; Turnover discount created in a given month is susceptible for change only until the end of that month. After that, as mentioned before, turnover discount becomes available for the users and can no longer be modified instantly. Modifying turnover discount in such case will result in creation of the new definition of the discount. This new definition will become available for the users on the same basis that the previously created one, with the start of the next month. Also, similarly, newly created definition can be modified only until the the end of the month. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#utworz-lub-edytuj-rabat-obrotowy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../..//tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#create-or-edit-turnover-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.RebatesAndPromotionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        RebatesAndPromotionsApi apiInstance = new RebatesAndPromotionsApi(defaultClient);
        String marketplaceId = "marketplaceId_example"; // String | Marketplace identifier.
        TurnoverDiscountRequest turnoverDiscountRequest = new TurnoverDiscountRequest(); // TurnoverDiscountRequest | request
        try {
            TurnoverDiscountDto result = apiInstance.createOrModifyTurnoverDiscountUsingPUT(marketplaceId, turnoverDiscountRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling RebatesAndPromotionsApi#createOrModifyTurnoverDiscountUsingPUT");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **marketplaceId** | **String**| Marketplace identifier. | |
| **turnoverDiscountRequest** | [**TurnoverDiscountRequest**](TurnoverDiscountRequest.md)| request | |

### Return type

[**TurnoverDiscountDto**](TurnoverDiscountDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully created/modified turnover discount for marketplace |  -  |
| **400** | Bad request |  -  |
| **401** | Unauthorized action |  -  |
| **403** | Forbidden action |  -  |
| **404** | Marketplace not supported |  -  |
| **422** | Validation failed – request had correct syntax, but violated validation rules |  -  |


## createPromotionUsingPOST1

> SellerRebateDto createPromotionUsingPOST1(sellerCreateRebateRequestDto)

Create a new promotion

This endpoint creates a new promotion. You can create promotions only if your base marketplace is &#x60;allegro-pl&#x60;. Created promotions are visible only on the &#x60;allegro-pl&#x60; marketplace. You can define the following types of promotions: 1. Large order discount &lt;br&gt; Only company users will see and be eligible for this type of promotion. In order to create a large order discount, you also have to be a company user. Furthermore, you are allowed to have only one active order discount at a time. Define a promotion with a single benefit of type **LARGE_ORDER_DISCOUNT** and a single criterion of type **ALL_OFFERS**. The benefit specification should contain a list of order value based discount thresholds. Threshold&#39;s order value defines the minimum total value of an order for which the threshold is applicable (&#x60;lowerBound&#x60;). Threshold&#39;s discount defines the discount percentage applied when the threshold is applied. The percentage&#39;s fractional part must be equal to 0. Only the highest applicable threshold (if any) will be applied to the total value of the order. A threshold with a higher order value than another threshold in the order discount must also have a higher discount. Large order discount is assigned automatically to all seller&#39;s offers. Moreover, it will be assigned to all newly added seller&#39;s offers once activated. Please note that it may take some time to propagate this type of promotion to all of your offers. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#dodaj-rabat\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#add-large-order-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. 2. Wholesale price list &lt;br&gt; Only company users will see and be eligible for this type of promotion. In order to create a wholesale price list, you also have to be a company user. Define a promotion with a single benefit of type **WHOLESALE_PRICE_LIST** and a single criterion of type **OFFERS_ASSIGNED_EXTERNALLY**. The benefit specification should contain a name (it will be visible to you only) and a list of quantity based discount thresholds. Threshold&#39;s quantity defines the minimum number of units of an offer for which the threshold is applicable (&#x60;lowerBound&#x60;). Threshold&#39;s discount defines the discount percentage applied when the threshold is applied. The percentage&#39;s fractional part must be equal to 0. Only the highest applicable threshold (if any) will be applied to the total price of units of the offer bought. A threshold with a higher quantity than another threshold in the price list must also have a higher discount. In order to assign offers to a wholesale price list, use &#x60;discounts&#x60; field in &lt;a href&#x3D;\&quot;#operation/modificationCommandUsingPUT\&quot;&gt;batch offer modification&lt;/a&gt;. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#dodaj-cennik-hurtowy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#add-wholesale-price-list\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. 3. Multipack &lt;br&gt; In order to create a new multipack, you have to define a promotion with a single benefit of type **UNIT_PERCENTAGE_DISCOUNT** and a single criterion of type **CONTAINS_OFFERS**. The benefit specification should contain a configuration section with a percentage which indicates the specific discount for the discounted offer. This percentage should be an integer value greater than 15 for quantity 2, greater than 30 for quantity 3, greater than 40 for quantity 4, greater than 50 for quantity 5 and lower than or equal to 100. The specification should also contain a trigger section with a field forEachQuantity that defines the amount of items in the multipack which is necessary to trigger the benefit. Additionally, the discountedNumber field must be set to 1 by default as you can only discount one unit in a multipack. Finally, the offer criterion specifies the offer for which the multipack promotion will take effect. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#dodaj-rabat-ilosciowy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#add-quantitative-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt; 4. Cross-offer multipack &lt;br&gt; A cross-offer multipack is created in the same fashion as a standard multipack. The only difference is that you need to pass more than 1 offer in the offer criterion section. This group of offers is then considered as a pool from which users can pick and choose forEachQuantity offers and the cheapest of them gets a discount.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.RebatesAndPromotionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        RebatesAndPromotionsApi apiInstance = new RebatesAndPromotionsApi(defaultClient);
        SellerCreateRebateRequestDto sellerCreateRebateRequestDto = new SellerCreateRebateRequestDto(); // SellerCreateRebateRequestDto | 
        try {
            SellerRebateDto result = apiInstance.createPromotionUsingPOST1(sellerCreateRebateRequestDto);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling RebatesAndPromotionsApi#createPromotionUsingPOST1");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **sellerCreateRebateRequestDto** | [**SellerCreateRebateRequestDto**](SellerCreateRebateRequestDto.md)|  | |

### Return type

[**SellerRebateDto**](SellerRebateDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Successfully created the requested promotion |  -  |
| **400** | Bad request |  -  |
| **401** | Unauthorized action |  -  |
| **403** | Forbidden action |  -  |
| **404** | Offer/Offers not found |  -  |
| **412** | Validation failed – request had correct syntax, but promotion properties exceeds acceptable limits |  -  |
| **422** | Validation failed – request had correct syntax, but violated validation rules |  -  |


## deactivatePromotionUsingDELETE

> deactivatePromotionUsingDELETE(promotionId)

Deactivate a promotion by id

Use this resource to deactivate the requested promotion. You need to use its unique id. &lt;br&gt; Read more about: Large order discount &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#usun-rabat\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#remove-large-order-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;, Wholesale price list &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#usun-cennik\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#remove-wholesale-price-list\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;, Multipack &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#usun-rabat-ilosciowy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#remove-an-quantitative-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.RebatesAndPromotionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        RebatesAndPromotionsApi apiInstance = new RebatesAndPromotionsApi(defaultClient);
        String promotionId = "promotionId_example"; // String | Promotion identifier.
        try {
            apiInstance.deactivatePromotionUsingDELETE(promotionId);
        } catch (ApiException e) {
            System.err.println("Exception when calling RebatesAndPromotionsApi#deactivatePromotionUsingDELETE");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **promotionId** | **String**| Promotion identifier. | |

### Return type

null (empty response body)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json, */*


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | Successfully deactivated the requested promotion |  -  |
| **401** | Unauthorized action |  -  |
| **404** | Promotion not found |  -  |


## deactivateTurnoverDiscountsUsingPUT

> TurnoverDiscountDto deactivateTurnoverDiscountsUsingPUT(marketplaceId)

Deactivate turnover discount for marketplace

Deactivate turnover discount for a given marketplace. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#deaktywuj-rabat-obrotowy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#deactivate-turnover-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. Currently, the only supported marketplace is &#x60;allegro-business-cz&#x60;. &lt;br/&gt; Turnover discount will stop being cumulated with the end of the current month. Discount based on cumulated turnover will stop being applied with the end of the next month. After that, the discount will be completely deactivated. &lt;br/&gt; When deactivating the discount that still has &#x60;ACTIVATING&#x60; status, turnover discount is deactivated immediately. In that case, no turnover discount will start being cumulated with the new month.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.RebatesAndPromotionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        RebatesAndPromotionsApi apiInstance = new RebatesAndPromotionsApi(defaultClient);
        String marketplaceId = "marketplaceId_example"; // String | Marketplace identifier.
        try {
            TurnoverDiscountDto result = apiInstance.deactivateTurnoverDiscountsUsingPUT(marketplaceId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling RebatesAndPromotionsApi#deactivateTurnoverDiscountsUsingPUT");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **marketplaceId** | **String**| Marketplace identifier. | |

### Return type

[**TurnoverDiscountDto**](TurnoverDiscountDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Turnover discount for marketplace after deactivation |  -  |
| **204** | Discount with &#x60;ACTIVATING&#x60; status was deactivated |  -  |
| **401** | Unauthorized action |  -  |
| **403** | Forbidden action |  -  |
| **404** | Marketplace not supported |  -  |


## getPromotionUsingGET

> SellerRebateDto getPromotionUsingGET(promotionId)

Get a promotion data by id

&lt;br&gt; Use this resource to return the requested promotion. You need to use its unique id. &lt;br&gt; Read more about: Large order discount &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-informacje-o-rabacie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#retrieve-information-about-large-order-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;, Wholesale price list &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-informacje-o-cenniku\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#retrieve-information-about-wholesale-price-list\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;, Multipack &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-informacje-o-rabacie-ilosciowym\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#information-about-an-quantitative-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.RebatesAndPromotionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        RebatesAndPromotionsApi apiInstance = new RebatesAndPromotionsApi(defaultClient);
        String promotionId = "promotionId_example"; // String | Promotion identifier.
        try {
            SellerRebateDto result = apiInstance.getPromotionUsingGET(promotionId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling RebatesAndPromotionsApi#getPromotionUsingGET");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **promotionId** | **String**| Promotion identifier. | |

### Return type

[**SellerRebateDto**](SellerRebateDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully returned the requested promotion |  -  |
| **401** | Unauthorized action |  -  |
| **404** | Promotion not found |  -  |


## getTurnoverDiscountsUsingGET

> List&lt;NullableTurnoverDiscountDto&gt; getTurnoverDiscountsUsingGET(marketplaceId)

Get the list of turnover discounts

Get a list of turnover discounts for all supported marketplaces. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-liste-rabatow-obrotowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#retrieve-the-list-of-turnover-discounts\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. Currently, the only supported marketplace is &#x60;allegro-business-cz&#x60;. &lt;br/&gt; Turnover discount for the marketplace can have one of the three statuses: 1. &#x60;ACTIVATING&#x60; - neither accumulation of the turnover, nor applying of the discount has started yet. Turnover will be being accumulated from the beginning of the next month. 2. &#x60;ACTIVE&#x60; - there is ongoing accumulation of the turnover and/or applying of the discount. The latest discount definition does not have fields &#x60;cumulatingToDate&#x60; and &#x60;spendingToDate&#x60; set to a specific date. There may be multiple (up to 3) definitions of the discount returned for each marketplace. Only one definition can be accumulated against, and only one definition can be applied at the same time - appropriate periods from different definitions will not overlap. 3. &#x60;DEACTIVATING&#x60; - there is ongoing accumulation of the turnover and/or applying of the discount. Accumulation of the turnover will be continued until &#x60;cumulatingToDate&#x60; of the last definition. Applying of the discount will be continued until &#x60;spendingToDate&#x60; of the last definition.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.RebatesAndPromotionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        RebatesAndPromotionsApi apiInstance = new RebatesAndPromotionsApi(defaultClient);
        List<String> marketplaceId = Arrays.asList(); // List<String> | List of marketplace identifiers. Only turnover discounts for specified marketplaces are returned. <br/> Currently, only `allegro-business-cz` is supported.
        try {
            List<NullableTurnoverDiscountDto> result = apiInstance.getTurnoverDiscountsUsingGET(marketplaceId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling RebatesAndPromotionsApi#getTurnoverDiscountsUsingGET");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **marketplaceId** | [**List&lt;String&gt;**](String.md)| List of marketplace identifiers. Only turnover discounts for specified marketplaces are returned. &lt;br/&gt; Currently, only &#x60;allegro-business-cz&#x60; is supported. | [optional] |

### Return type

[**List&lt;NullableTurnoverDiscountDto&gt;**](NullableTurnoverDiscountDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | List of turnover discounts for marketplaces |  -  |
| **401** | Unauthorized action |  -  |
| **403** | Forbidden action |  -  |


## listSellerPromotionsUsingGET1

> SellerRebatesDto listSellerPromotionsUsingGET1(promotionType, limit, offset, offerId)

Get the user&#39;s list of promotions

Get a list of promotions defined by the authorized user and filtered by promotion type. &lt;p&gt;Restrictions:&lt;/p&gt; &lt;p&gt;Filtering by promotion type is required.&lt;/p&gt; &lt;p&gt;Sum of limit and offset must be equal to or lower than 50000. Limit must be equal to or lower than 5000.&lt;/p&gt; &lt;p&gt;Example:&lt;/p&gt; &lt;p&gt;offset &#x3D; 49950 and limit &#x3D; 50 will return promotions&lt;/p&gt; &lt;p&gt;offset &#x3D; 49950 and limit &#x3D; 51 will return 422 http error&lt;/p&gt; &lt;p&gt;offset &#x3D; 0 and limit &#x3D; 5000 will return promotions&lt;/p&gt; &lt;p&gt;offset &#x3D; 0 and limit &#x3D; 5001 will return 422 http error&lt;/p&gt; &lt;p&gt;Read more about: Large order discount &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-dostepne-rabaty\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#retrieve-large-order-discount\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;, Wholesale price list &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-dostepne-cenniki\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#retrieve-wholesale-price-lists\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;, Multipack &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#pobierz-dostepne-rabaty-ilosciowe\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#retrieve-promotional-sets\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.&lt;/p&gt;

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.RebatesAndPromotionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        RebatesAndPromotionsApi apiInstance = new RebatesAndPromotionsApi(defaultClient);
        String promotionType = "MULTIPACK"; // String | Filter by promotion type.
        Integer limit = 50; // Integer | Limit of promotions per page.
        Integer offset = 0; // Integer | Distance between the beginning of the document and the point from which promotions are returned.
        String offerId = "8226673525"; // String | Filter by offer id. No promotions with `OFFERS_ASSIGNED_EXTERNALLY` or `ALL_OFFERS` criteria will be returned if this parameter is present.
        try {
            SellerRebatesDto result = apiInstance.listSellerPromotionsUsingGET1(promotionType, limit, offset, offerId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling RebatesAndPromotionsApi#listSellerPromotionsUsingGET1");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **promotionType** | **String**| Filter by promotion type. | [enum: MULTIPACK, CROSS_MULTIPACK, LARGE_ORDER_DISCOUNT, WHOLESALE_PRICE_LIST] |
| **limit** | **Integer**| Limit of promotions per page. | [optional] [default to 50] |
| **offset** | **Integer**| Distance between the beginning of the document and the point from which promotions are returned. | [optional] [default to 0] |
| **offerId** | **String**| Filter by offer id. No promotions with &#x60;OFFERS_ASSIGNED_EXTERNALLY&#x60; or &#x60;ALL_OFFERS&#x60; criteria will be returned if this parameter is present. | [optional] |

### Return type

[**SellerRebatesDto**](SellerRebatesDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully returned the requested list of promotions |  -  |
| **400** | Bad request |  -  |
| **401** | Unauthorized action |  -  |
| **422** | Restrictions were not satisfied |  -  |


## updatePromotionUsingPUT

> SellerRebateDto updatePromotionUsingPUT(promotionId, sellerCreateRebateRequestDto)

Modify a promotion

Use this resource to update a promotion by its unique id. &lt;br&gt; It supports editing bundle&#39;s discount, wholesale price lists and large order discounts. Read more about: Large order discount &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#edytuj-progi-rabatowe\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#edit-discount-thresholds\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;, Wholesale price list &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-rabatami-promocjami-yPya2mj6zUP#edytuj-cennik\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-rebates-and-promotions-g05avdL0vT4#edit-wholesale-price-list\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.RebatesAndPromotionsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        RebatesAndPromotionsApi apiInstance = new RebatesAndPromotionsApi(defaultClient);
        String promotionId = "promotionId_example"; // String | Promotion identifier.
        SellerCreateRebateRequestDto sellerCreateRebateRequestDto = new SellerCreateRebateRequestDto(); // SellerCreateRebateRequestDto | 
        try {
            SellerRebateDto result = apiInstance.updatePromotionUsingPUT(promotionId, sellerCreateRebateRequestDto);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling RebatesAndPromotionsApi#updatePromotionUsingPUT");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **promotionId** | **String**| Promotion identifier. | |
| **sellerCreateRebateRequestDto** | [**SellerCreateRebateRequestDto**](SellerCreateRebateRequestDto.md)|  | |

### Return type

[**SellerRebateDto**](SellerRebateDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully updated the requested promotion |  -  |
| **400** | Bad request |  -  |
| **401** | Unauthorized action |  -  |
| **403** | Forbidden action |  -  |
| **404** | Promotion not found |  -  |
| **422** | Validation failed – request had correct syntax, but violated validation rules |  -  |

