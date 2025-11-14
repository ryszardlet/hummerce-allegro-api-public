# AutomaticPricingApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createAutomaticPricingRulesUsingPost**](AutomaticPricingApi.md#createAutomaticPricingRulesUsingPost) | **POST** /sale/price-automation/rules | Post automatic pricing rule |
| [**deleteAutomaticPricingRuleUsingDelete**](AutomaticPricingApi.md#deleteAutomaticPricingRuleUsingDelete) | **DELETE** /sale/price-automation/rules/{ruleId} | Delete automatic pricing rule |
| [**getAutomaticPricingRuleByIdUsingGET**](AutomaticPricingApi.md#getAutomaticPricingRuleByIdUsingGET) | **GET** /sale/price-automation/rules/{ruleId} | Get automatic pricing rule by id |
| [**getAutomaticPricingRulesForOfferUsingGET**](AutomaticPricingApi.md#getAutomaticPricingRulesForOfferUsingGET) | **GET** /sale/price-automation/offers/{offerId}/rules | Get automatic pricing rules assigned to the offer |
| [**getAutomaticPricingRulesUsingGET**](AutomaticPricingApi.md#getAutomaticPricingRulesUsingGET) | **GET** /sale/price-automation/rules | Get automatic pricing rules |
| [**updateAutomaticPricingRuleUsingPut**](AutomaticPricingApi.md#updateAutomaticPricingRuleUsingPut) | **PUT** /sale/price-automation/rules/{ruleId} | Edit automatic pricing rule |



## createAutomaticPricingRulesUsingPost

> AutomaticPricingRuleResponse createAutomaticPricingRulesUsingPost(automaticPricingRulePostRequest)

Post automatic pricing rule

Use this resource to create automatic pricing rule. This resource is rate limited to 5 requests per second. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-utworzyc-wlasne-reguly-cenowe\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-create-own-pricing-rules\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AutomaticPricingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AutomaticPricingApi apiInstance = new AutomaticPricingApi(defaultClient);
        AutomaticPricingRulePostRequest automaticPricingRulePostRequest = new AutomaticPricingRulePostRequest(); // AutomaticPricingRulePostRequest | The automatic pricing rule.
        try {
            AutomaticPricingRuleResponse result = apiInstance.createAutomaticPricingRulesUsingPost(automaticPricingRulePostRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AutomaticPricingApi#createAutomaticPricingRulesUsingPost");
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
| **automaticPricingRulePostRequest** | [**AutomaticPricingRulePostRequest**](AutomaticPricingRulePostRequest.md)| The automatic pricing rule. | |

### Return type

[**AutomaticPricingRuleResponse**](AutomaticPricingRuleResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | The automatic pricing rules created. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **409** | Conflict - rule with that name already exists for this seller |  -  |


## deleteAutomaticPricingRuleUsingDelete

> deleteAutomaticPricingRuleUsingDelete(ruleId)

Delete automatic pricing rule

Use this resource to delete automatic pricing rule. This resource is rate limited to 5 requests per second. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-usunac-regule-cenowa\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-delete-a-pricing-rule\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AutomaticPricingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AutomaticPricingApi apiInstance = new AutomaticPricingApi(defaultClient);
        String ruleId = "66466e2b07ba0029b829f08d"; // String | The rule identifier.
        try {
            apiInstance.deleteAutomaticPricingRuleUsingDelete(ruleId);
        } catch (ApiException e) {
            System.err.println("Exception when calling AutomaticPricingApi#deleteAutomaticPricingRuleUsingDelete");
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
| **ruleId** | **String**| The rule identifier. | |

### Return type

null (empty response body)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: Not defined


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | The automatic pricing rules deleted. |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |


## getAutomaticPricingRuleByIdUsingGET

> AutomaticPricingRuleResponse getAutomaticPricingRuleByIdUsingGET(ruleId)

Get automatic pricing rule by id

Use this resource to get automatic pricing rule by id. Rules with property **default** set to **true** are default rules created by Allegro for each merchant and cannot be modified. This resource is rate limited to 5 requests per second. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-dostepne-reguly-cenowe\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-pricing-rules\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AutomaticPricingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AutomaticPricingApi apiInstance = new AutomaticPricingApi(defaultClient);
        String ruleId = "66466e2b07ba0029b829f08d"; // String | The rule identifier.
        try {
            AutomaticPricingRuleResponse result = apiInstance.getAutomaticPricingRuleByIdUsingGET(ruleId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AutomaticPricingApi#getAutomaticPricingRuleByIdUsingGET");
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
| **ruleId** | **String**| The rule identifier. | |

### Return type

[**AutomaticPricingRuleResponse**](AutomaticPricingRuleResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The automatic pricing rule returned successfully. |  -  |
| **401** | Unauthorized |  -  |
| **404** | Not Found |  -  |


## getAutomaticPricingRulesForOfferUsingGET

> OfferRules getAutomaticPricingRulesForOfferUsingGET(offerId)

Get automatic pricing rules assigned to the offer

Use this resource to get automatic pricing rules for offer. This resource is rate limited to 5 requests per second. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-sprawdzic-aktualnie-przypisane-reguly-przelicznika-cen-w-ofercie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-check-price-automation-rules-currently-assigned-to-offer\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AutomaticPricingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AutomaticPricingApi apiInstance = new AutomaticPricingApi(defaultClient);
        String offerId = "15521818197"; // String | The offer identifier.
        try {
            OfferRules result = apiInstance.getAutomaticPricingRulesForOfferUsingGET(offerId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AutomaticPricingApi#getAutomaticPricingRulesForOfferUsingGET");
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
| **offerId** | **String**| The offer identifier. | |

### Return type

[**OfferRules**](OfferRules.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The list of automatic pricing rules assigned to offer returned successfully |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |


## getAutomaticPricingRulesUsingGET

> AutomaticPricingRulesResponse getAutomaticPricingRulesUsingGET()

Get automatic pricing rules

Use this resource to get automatic pricing rules. Rules with property **default** set to **true** are default rules created by Allegro for each merchant. This resource is rate limited to 5 requests per second. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-dostepne-reguly-cenowe\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-pricing-rules\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AutomaticPricingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AutomaticPricingApi apiInstance = new AutomaticPricingApi(defaultClient);
        try {
            AutomaticPricingRulesResponse result = apiInstance.getAutomaticPricingRulesUsingGET();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AutomaticPricingApi#getAutomaticPricingRulesUsingGET");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters

This endpoint does not need any parameter.

### Return type

[**AutomaticPricingRulesResponse**](AutomaticPricingRulesResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The list of automatic pricing rules returned successfully. |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |


## updateAutomaticPricingRuleUsingPut

> AutomaticPricingRuleResponse updateAutomaticPricingRuleUsingPut(ruleId, automaticPricingRulePutRequest)

Edit automatic pricing rule

Use this resource to update automatic pricing rule. This resource is rate limited to 5 requests per second. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-edytowac-regule-cenowa\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-modify-a-pricing-rule\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AutomaticPricingApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AutomaticPricingApi apiInstance = new AutomaticPricingApi(defaultClient);
        String ruleId = "66466e2b07ba0029b829f08d"; // String | The rule identifier.
        AutomaticPricingRulePutRequest automaticPricingRulePutRequest = new AutomaticPricingRulePutRequest(); // AutomaticPricingRulePutRequest | The automatic pricing rule.
        try {
            AutomaticPricingRuleResponse result = apiInstance.updateAutomaticPricingRuleUsingPut(ruleId, automaticPricingRulePutRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AutomaticPricingApi#updateAutomaticPricingRuleUsingPut");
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
| **ruleId** | **String**| The rule identifier. | |
| **automaticPricingRulePutRequest** | [**AutomaticPricingRulePutRequest**](AutomaticPricingRulePutRequest.md)| The automatic pricing rule. | |

### Return type

[**AutomaticPricingRuleResponse**](AutomaticPricingRuleResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The automatic pricing rule updated. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **409** | Conflict - rule with that name already exists for this seller |  -  |

