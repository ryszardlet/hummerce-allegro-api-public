# ProductsApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getFlatProductParametersUsingGET**](ProductsApi.md#getFlatProductParametersUsingGET) | **GET** /sale/categories/{categoryId}/product-parameters | Get product parameters available in given category |
| [**getProductChangeProposal**](ProductsApi.md#getProductChangeProposal) | **GET** /sale/products/change-proposals/{changeProposalId} | Get all data of the particular product changes proposal |
| [**getSaleProduct**](ProductsApi.md#getSaleProduct) | **GET** /sale/products/{productId} | Get all data of the particular product |
| [**getSaleProducts**](ProductsApi.md#getSaleProducts) | **GET** /sale/products | Get search products results |
| [**productChangeProposal**](ProductsApi.md#productChangeProposal) | **POST** /sale/products/{productId}/change-proposals | Propose changes in product |
| [**proposeSaleProduct**](ProductsApi.md#proposeSaleProduct) | **POST** /sale/product-proposals | Propose a product |



## getFlatProductParametersUsingGET

> CategoryProductParameterList getFlatProductParametersUsingGET(categoryId)

Get product parameters available in given category

Use this resource to get the list of product parameters available in given category. You can use these parameters to create a new product. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#jak-utworzyc-nowy-produkt\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#how-to-create-a-product\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ProductsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        // Configure OAuth2 access token for authorization: bearer-token-for-application
        OAuth bearer-token-for-application = (OAuth) defaultClient.getAuthentication("bearer-token-for-application");
        bearer-token-for-application.setAccessToken("YOUR ACCESS TOKEN");

        ProductsApi apiInstance = new ProductsApi(defaultClient);
        String categoryId = "709"; // String | The category ID.
        try {
            CategoryProductParameterList result = apiInstance.getFlatProductParametersUsingGET(categoryId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ProductsApi#getFlatProductParametersUsingGET");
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
| **categoryId** | **String**| The category ID. | |

### Return type

[**CategoryProductParameterList**](CategoryProductParameterList.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user), [bearer-token-for-application](../README.md#bearer-token-for-application)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The list of product parameters for the category returned successfully. |  -  |
| **404** | The category with the given ID does not exist. |  -  |


## getProductChangeProposal

> ProductChangeProposalDto getProductChangeProposal(changeProposalId, acceptLanguage)

Get all data of the particular product changes proposal

Use this resource to retrieve all data of the particular product changes proposal. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#jak-zglosic-blad-w-produkcie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#how-to-report-incorrect-data-in-a-product\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ProductsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ProductsApi apiInstance = new ProductsApi(defaultClient);
        String changeProposalId = "changeProposalId_example"; // String | The product changes proposal identifier.
        String acceptLanguage = "en-US"; // String | Expected language of messages.
        try {
            ProductChangeProposalDto result = apiInstance.getProductChangeProposal(changeProposalId, acceptLanguage);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ProductsApi#getProductChangeProposal");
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
| **changeProposalId** | **String**| The product changes proposal identifier. | |
| **acceptLanguage** | **String**| Expected language of messages. | [optional] [enum: en-US, pl-PL, uk-UA, sk-SK, cs-CZ, hu-HU] |

### Return type

[**ProductChangeProposalDto**](ProductChangeProposalDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Product changes proposal returned successfully. |  -  |
| **401** | Unauthorized. |  -  |
| **403** | You do not have permission to access change proposal that not belong to you |  -  |
| **404** | Not Found. |  -  |


## getSaleProduct

> SaleProductDto getSaleProduct(productId, categoryId, includeDrafts, language)

Get all data of the particular product

Use this resource to retrieve all data of the particular product. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#jak-pobrac-pelne-dane-o-produkcie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#how-to-retrieve-product-data\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is limited with &lt;a href&#x3D;\&quot;../../tutorials/basic-information-VL6YelvVKTn#limiting-the-number-of-queries-limits\&quot; target&#x3D;\&quot;_blank\&quot;&gt;Leaky Bucket&lt;/a&gt; mechanism.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ProductsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ProductsApi apiInstance = new ProductsApi(defaultClient);
        String productId = "productId_example"; // String | The product identifier.
        String categoryId = "categoryId_example"; // String | The similar category identifier. You can choose a category from 'similar categories' to filter the list of parameters available in the category context.
        Boolean includeDrafts = true; // Boolean | Return also if product is in draft state.
        String language = "en-US"; // String | The language version of product. You can indicate the language for the returned product data.
        try {
            SaleProductDto result = apiInstance.getSaleProduct(productId, categoryId, includeDrafts, language);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ProductsApi#getSaleProduct");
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
| **productId** | **String**| The product identifier. | |
| **categoryId** | **String**| The similar category identifier. You can choose a category from &#39;similar categories&#39; to filter the list of parameters available in the category context. | [optional] |
| **includeDrafts** | **Boolean**| Return also if product is in draft state. | [optional] |
| **language** | **String**| The language version of product. You can indicate the language for the returned product data. | [optional] [enum: en-US, pl-PL, uk-UA, sk-SK, cs-CZ, hu-HU] |

### Return type

[**SaleProductDto**](SaleProductDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Product returned successfully |  -  |
| **401** | Unauthorized |  -  |
| **404** | A product&#39;s not found or language version of the product is currently unavailable. |  -  |
| **422** | One of parameters have invalid value. |  -  |


## getSaleProducts

> GetSaleProductsResponse getSaleProducts(ean, phrase, mode, language, categoryId, dynamicFilters, pageId, searchFeatures, includeDrafts)

Get search products results

Use this resource to get a list of products according to provided parameters. At least ean or phrase parameter is required. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#jak-znalezc-produkt\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#how-to-find-a-product\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is limited with Leaky Bucket mechanism, read more &lt;a href&#x3D;\&quot;../../tutorials/informacje-podstawowe-b21569boAI1#ograniczenie-liczby-zapytan-limity\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/basic-information-VL6YelvVKTn#limiting-the-number-of-queries-limits\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ProductsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ProductsApi apiInstance = new ProductsApi(defaultClient);
        String ean = "ean_example"; // String | The EAN values can include EAN, ISBN, and UPC identifier types. Parameter is depracated and will be removed in the future. Please use combination of phrase and mode (`GTIN`) parameters instead.
        String phrase = "phrase_example"; // String | Search phrase.
        String mode = "GTIN"; // String | Search mode. If not specified, we are searching by GTIN, MPN, product's name, parameters, etc.  - `GTIN` - restricts the search filtering to GTINs (Global Trade Item Number), e.g. EAN, ISBN, UPC.  - `MPN` - restricts the search filtering to MPNs (Manufacturer Part Number).
        String language = "en-US"; // String | Language indicates the language for searching products. Allows to specify the language of the given phrase.
        String categoryId = "categoryId_example"; // String | The category identifier to filter results. This can only be used when searching by phrase.
        Map<String, String> dynamicFilters = new HashMap(); // Map<String, String> | You can filter and customize your search results to find exactly what you need by applying filters ids and their dictionary values to query according to the flowing pattern: id=value. When the filter definition looks like:   ````   {     \"id\": \"127448\",     \"name\": \"Kolor\",     \"type\": \"SINGLE\",     \"values\": [       {         \"name\": \"biały\",         \"value\": \"127448_2\"       },       {         \"name\": \"czarny\",         \"value\": \"127448_1\"       }     ]   }   ```` You can use 'Kolor' filter to query results, i.e.:   * `127448=127448_2` for \"biały\"   * `127448=127448_1` for \"czarny\".
        String pageId = "pageId_example"; // String | A \"cursor\" to the next set of results.
        String searchFeatures = "SIMILAR_CATEGORIES"; // String | Enables additional search options: - *SIMILAR_CATEGORIES* - searching in the indicated category (category.id) and in 'similar categories' (works only if category.id is a leaf category).
        Boolean includeDrafts = true; // Boolean | Include products in draft state.
        try {
            GetSaleProductsResponse result = apiInstance.getSaleProducts(ean, phrase, mode, language, categoryId, dynamicFilters, pageId, searchFeatures, includeDrafts);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ProductsApi#getSaleProducts");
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
| **ean** | **String**| The EAN values can include EAN, ISBN, and UPC identifier types. Parameter is depracated and will be removed in the future. Please use combination of phrase and mode (&#x60;GTIN&#x60;) parameters instead. | [optional] |
| **phrase** | **String**| Search phrase. | [optional] |
| **mode** | **String**| Search mode. If not specified, we are searching by GTIN, MPN, product&#39;s name, parameters, etc.  - &#x60;GTIN&#x60; - restricts the search filtering to GTINs (Global Trade Item Number), e.g. EAN, ISBN, UPC.  - &#x60;MPN&#x60; - restricts the search filtering to MPNs (Manufacturer Part Number). | [optional] [enum: GTIN, MPN] |
| **language** | **String**| Language indicates the language for searching products. Allows to specify the language of the given phrase. | [optional] [enum: en-US, pl-PL, uk-UA, sk-SK, cs-CZ, hu-HU] |
| **categoryId** | **String**| The category identifier to filter results. This can only be used when searching by phrase. | [optional] |
| **dynamicFilters** | [**Map&lt;String, String&gt;**](String.md)| You can filter and customize your search results to find exactly what you need by applying filters ids and their dictionary values to query according to the flowing pattern: id&#x3D;value. When the filter definition looks like:   &#x60;&#x60;&#x60;&#x60;   {     \&quot;id\&quot;: \&quot;127448\&quot;,     \&quot;name\&quot;: \&quot;Kolor\&quot;,     \&quot;type\&quot;: \&quot;SINGLE\&quot;,     \&quot;values\&quot;: [       {         \&quot;name\&quot;: \&quot;biały\&quot;,         \&quot;value\&quot;: \&quot;127448_2\&quot;       },       {         \&quot;name\&quot;: \&quot;czarny\&quot;,         \&quot;value\&quot;: \&quot;127448_1\&quot;       }     ]   }   &#x60;&#x60;&#x60;&#x60; You can use &#39;Kolor&#39; filter to query results, i.e.:   * &#x60;127448&#x3D;127448_2&#x60; for \&quot;biały\&quot;   * &#x60;127448&#x3D;127448_1&#x60; for \&quot;czarny\&quot;. | [optional] |
| **pageId** | **String**| A \&quot;cursor\&quot; to the next set of results. | [optional] |
| **searchFeatures** | **String**| Enables additional search options: - *SIMILAR_CATEGORIES* - searching in the indicated category (category.id) and in &#39;similar categories&#39; (works only if category.id is a leaf category). | [optional] [enum: SIMILAR_CATEGORIES] |
| **includeDrafts** | **Boolean**| Include products in draft state. | [optional] |

### Return type

[**GetSaleProductsResponse**](GetSaleProductsResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successful operation. |  -  |
| **401** | Unauthorized |  -  |
| **422** | One of parameters have invalid value. |  -  |


## productChangeProposal

> ProductChangeProposalDto productChangeProposal(productId, productChangeProposalRequest, acceptLanguage)

Propose changes in product

Use this resource to propose changes in product. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#jak-zglosic-blad-w-produkcie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#how-to-report-incorrect-data-in-a-product\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is limited to 100 suggestions per day for a single user.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ProductsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ProductsApi apiInstance = new ProductsApi(defaultClient);
        String productId = "productId_example"; // String | The product identifier.
        ProductChangeProposalRequest productChangeProposalRequest = new ProductChangeProposalRequest(); // ProductChangeProposalRequest | 
        String acceptLanguage = "en-US"; // String | Expected language of messages.
        try {
            ProductChangeProposalDto result = apiInstance.productChangeProposal(productId, productChangeProposalRequest, acceptLanguage);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ProductsApi#productChangeProposal");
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
| **productId** | **String**| The product identifier. | |
| **productChangeProposalRequest** | [**ProductChangeProposalRequest**](ProductChangeProposalRequest.md)|  | |
| **acceptLanguage** | **String**| Expected language of messages. | [optional] [enum: en-US, pl-PL, uk-UA, sk-SK, cs-CZ, hu-HU] |

### Return type

[**ProductChangeProposalDto**](ProductChangeProposalDto.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Product changes proposed successfully. |  * Location - The location URI points to a resource that will display the status of the asynchronous processing. <br>  |
| **400** | Bad request. |  -  |
| **401** | Unauthorized. |  -  |
| **404** | Product with the given Id not found. |  -  |
| **422** | Unprocessable Entity. |  -  |


## proposeSaleProduct

> ProductProposalsResponse proposeSaleProduct(productProposalsRequest, acceptLanguage)

Propose a product

Use this resource to propose a product. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#jak-utworzyc-nowy-produkt\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#how-to-create-a-product\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ProductsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ProductsApi apiInstance = new ProductsApi(defaultClient);
        ProductProposalsRequest productProposalsRequest = new ProductProposalsRequest(); // ProductProposalsRequest | 
        String acceptLanguage = "en-US"; // String | Expected language of messages.
        try {
            ProductProposalsResponse result = apiInstance.proposeSaleProduct(productProposalsRequest, acceptLanguage);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ProductsApi#proposeSaleProduct");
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
| **productProposalsRequest** | [**ProductProposalsRequest**](ProductProposalsRequest.md)|  | |
| **acceptLanguage** | **String**| Expected language of messages. | [optional] [enum: en-US, pl-PL, uk-UA, sk-SK, cs-CZ, hu-HU] |

### Return type

[**ProductProposalsResponse**](ProductProposalsResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Product proposed successfully. |  -  |
| **400** | Bad request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden - not allowed to access. |  -  |
| **409** | Product already exists. Url of the existing product is provided in the HTTP Location header field of the response. |  -  |
| **422** | Unprocessable Entity |  -  |

