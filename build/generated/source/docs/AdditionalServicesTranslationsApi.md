# AdditionalServicesTranslationsApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**deleteAdditionalServiceGroupTranslation**](AdditionalServicesTranslationsApi.md#deleteAdditionalServiceGroupTranslation) | **DELETE** /sale/offer-additional-services/groups/{groupId}/translations/{language} | Delete a translation for a specified group and language |
| [**getAdditionalServiceGroupTranslations**](AdditionalServicesTranslationsApi.md#getAdditionalServiceGroupTranslations) | **GET** /sale/offer-additional-services/groups/{groupId}/translations | Get translations for specified group |
| [**updateAdditionalServiceGroupTranslation**](AdditionalServicesTranslationsApi.md#updateAdditionalServiceGroupTranslation) | **PATCH** /sale/offer-additional-services/groups/{groupId}/translations/{language} | Create/Update translations for specified group and language |



## deleteAdditionalServiceGroupTranslation

> deleteAdditionalServiceGroupTranslation(groupId, language)

Delete a translation for a specified group and language

Use this resource to delete the translation for specified additional service group and language. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#tlumaczenia-uslug-dodatkowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#additional-services-translations\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AdditionalServicesTranslationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AdditionalServicesTranslationsApi apiInstance = new AdditionalServicesTranslationsApi(defaultClient);
        String groupId = "groupId_example"; // String | Additional service group ID.
        String language = "pl-PL"; // String | IETF Language tag.
        try {
            apiInstance.deleteAdditionalServiceGroupTranslation(groupId, language);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdditionalServicesTranslationsApi#deleteAdditionalServiceGroupTranslation");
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
| **groupId** | **String**| Additional service group ID. | |
| **language** | **String**| IETF Language tag. | |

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
| **204** | Translation deleted successfully |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Additional service group or translation not found |  -  |


## getAdditionalServiceGroupTranslations

> AdditionalServiceGroupTranslationResponse getAdditionalServiceGroupTranslations(groupId, language)

Get translations for specified group

Use this resource to get translations for additional service group. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#tlumaczenia-uslug-dodatkowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#additional-services-translations\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AdditionalServicesTranslationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AdditionalServicesTranslationsApi apiInstance = new AdditionalServicesTranslationsApi(defaultClient);
        String groupId = "groupId_example"; // String | Additional Service Group ID.
        String language = "en-US"; // String | IETF language tag. When provided, the response will contain translations in only that language (if exists).
        try {
            AdditionalServiceGroupTranslationResponse result = apiInstance.getAdditionalServiceGroupTranslations(groupId, language);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdditionalServicesTranslationsApi#getAdditionalServiceGroupTranslations");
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
| **groupId** | **String**| Additional Service Group ID. | |
| **language** | **String**| IETF language tag. When provided, the response will contain translations in only that language (if exists). | [optional] |

### Return type

[**AdditionalServiceGroupTranslationResponse**](AdditionalServiceGroupTranslationResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **401** | Unauthorized |  -  |
| **404** | Not Found |  -  |


## updateAdditionalServiceGroupTranslation

> AdditionalServiceGroupTranslationPatchResponse updateAdditionalServiceGroupTranslation(groupId, language, additionalServicesGroupTranslationRequest)

Create/Update translations for specified group and language

Use this resource to create/update translation for additional service group and specified language. It is allowed to provide an incomplete list of services that belong to the group. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#tlumaczenia-uslug-dodatkowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#additional-services-translations\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AdditionalServicesTranslationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AdditionalServicesTranslationsApi apiInstance = new AdditionalServicesTranslationsApi(defaultClient);
        String groupId = "groupId_example"; // String | Additional Service Group ID.
        String language = "pl-PL"; // String | IETF Language tag.
        AdditionalServicesGroupTranslationRequest additionalServicesGroupTranslationRequest = new AdditionalServicesGroupTranslationRequest(); // AdditionalServicesGroupTranslationRequest | Additonal service group translation.
        try {
            AdditionalServiceGroupTranslationPatchResponse result = apiInstance.updateAdditionalServiceGroupTranslation(groupId, language, additionalServicesGroupTranslationRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AdditionalServicesTranslationsApi#updateAdditionalServiceGroupTranslation");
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
| **groupId** | **String**| Additional Service Group ID. | |
| **language** | **String**| IETF Language tag. | |
| **additionalServicesGroupTranslationRequest** | [**AdditionalServicesGroupTranslationRequest**](AdditionalServicesGroupTranslationRequest.md)| Additonal service group translation. | |

### Return type

[**AdditionalServiceGroupTranslationPatchResponse**](AdditionalServiceGroupTranslationPatchResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Translation created/updated for group and language. |  -  |
| **401** | Unauthorized |  -  |
| **404** | Not Found |  -  |

