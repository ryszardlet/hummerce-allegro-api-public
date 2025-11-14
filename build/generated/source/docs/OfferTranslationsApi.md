# OfferTranslationsApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**deleteManualTranslationUsingDELETE**](OfferTranslationsApi.md#deleteManualTranslationUsingDELETE) | **DELETE** /sale/offers/{offerId}/translations/{language} | Delete offer translation |
| [**getOfferTranslationUsingGET**](OfferTranslationsApi.md#getOfferTranslationUsingGET) | **GET** /sale/offers/{offerId}/translations | Get offer translations |
| [**updateOfferTranslationUsingPATCH**](OfferTranslationsApi.md#updateOfferTranslationUsingPATCH) | **PATCH** /sale/offers/{offerId}/translations/{language} | Update offer translation |



## deleteManualTranslationUsingDELETE

> deleteManualTranslationUsingDELETE(language, offerId, element, productsId)

Delete offer translation

Delete single element or entire manual translation. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#tlumaczenia-ofert\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#offer-translations\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferTranslationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferTranslationsApi apiInstance = new OfferTranslationsApi(defaultClient);
        String language = "en-US"; // String | Language of the translation to delete.
        String offerId = "offerId_example"; // String | Offer identifier.
        String element = "title"; // String | Offer element for which translation should be deleted. If not provided, translations for all elements will be deleted.
        UUID productsId = UUID.fromString("0e810d4a-bbee-495c-8979-866bb06d3904"); // UUID | ProductId for which safety information translation should be deleted. If not provided, safety information translations for all products in offer will be deleted.
        try {
            apiInstance.deleteManualTranslationUsingDELETE(language, offerId, element, productsId);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferTranslationsApi#deleteManualTranslationUsingDELETE");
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
| **language** | **String**| Language of the translation to delete. | |
| **offerId** | **String**| Offer identifier. | |
| **element** | **String**| Offer element for which translation should be deleted. If not provided, translations for all elements will be deleted. | [optional] [enum: title, description, safety_information] |
| **productsId** | **UUID**| ProductId for which safety information translation should be deleted. If not provided, safety information translations for all products in offer will be deleted. | [optional] |

### Return type

null (empty response body)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Delete successful |  -  |
| **204** | No Content |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |


## getOfferTranslationUsingGET

> OfferTranslations getOfferTranslationUsingGET(offerId, language)

Get offer translations

Get offer translation for given language or all present. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#tlumaczenia-ofert\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#offer-translations\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferTranslationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferTranslationsApi apiInstance = new OfferTranslationsApi(defaultClient);
        String offerId = "offerId_example"; // String | Offer identifier.
        String language = "en-US"; // String | Language for translation to retrieve. If not provided, all translations as well as base content for offer will be returned.
        try {
            OfferTranslations result = apiInstance.getOfferTranslationUsingGET(offerId, language);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferTranslationsApi#getOfferTranslationUsingGET");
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
| **offerId** | **String**| Offer identifier. | |
| **language** | **String**| Language for translation to retrieve. If not provided, all translations as well as base content for offer will be returned. | [optional] |

### Return type

[**OfferTranslations**](OfferTranslations.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The list of offer translations returned successfully. |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |


## updateOfferTranslationUsingPATCH

> updateOfferTranslationUsingPATCH(language, offerId, manualTranslationUpdateRequest)

Update offer translation

Update manual translation for offer. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#tlumaczenia-ofert\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#offer-translations\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferTranslationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferTranslationsApi apiInstance = new OfferTranslationsApi(defaultClient);
        String language = "en-US"; // String | Language of the provided translation.
        String offerId = "offerId_example"; // String | Offer identifier.
        ManualTranslationUpdateRequest manualTranslationUpdateRequest = new ManualTranslationUpdateRequest(); // ManualTranslationUpdateRequest | Request with manual translation for offer, must contain at least one translated offer element (title, description or safety information).
        try {
            apiInstance.updateOfferTranslationUsingPATCH(language, offerId, manualTranslationUpdateRequest);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferTranslationsApi#updateOfferTranslationUsingPATCH");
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
| **language** | **String**| Language of the provided translation. | |
| **offerId** | **String**| Offer identifier. | |
| **manualTranslationUpdateRequest** | [**ManualTranslationUpdateRequest**](ManualTranslationUpdateRequest.md)| Request with manual translation for offer, must contain at least one translated offer element (title, description or safety information). | |

### Return type

null (empty response body)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Update successful |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **422** | Unprocessable Entity |  -  |

