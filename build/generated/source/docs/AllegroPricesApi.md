# AllegroPricesApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getAllegroPricesConsentForOffer**](AllegroPricesApi.md#getAllegroPricesConsentForOffer) | **GET** /sale/allegro-prices-offer-consents/{offerId} | Get the current consents&#39; state for an offer |
| [**getAllegroPricesEligibilityForAccount**](AllegroPricesApi.md#getAllegroPricesEligibilityForAccount) | **GET** /sale/allegro-prices-account-eligibility | Get the current eligibility information for the account |
| [**updateAllegroPricesConsentForAccount**](AllegroPricesApi.md#updateAllegroPricesConsentForAccount) | **PUT** /sale/allegro-prices-account-consent | Update consents for the account |
| [**updateAllegroPricesConsentForOffer**](AllegroPricesApi.md#updateAllegroPricesConsentForOffer) | **PUT** /sale/allegro-prices-offer-consents/{offerId} | Update consents for an offer |



## getAllegroPricesConsentForOffer

> AllegroPricesOfferConsentChangeResponse getAllegroPricesConsentForOffer(offerId)

Get the current consents&#39; state for an offer

Use this resource to get the current Allegro Prices consent value for the offer on each of the available marketplaces. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#allegro-ceny-jak-zarzadzac-zgodami-na-uczestnictwo-w-programie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#allegro-prices-how-to-manage-program-participation-consents\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AllegroPricesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AllegroPricesApi apiInstance = new AllegroPricesApi(defaultClient);
        String offerId = "offerId_example"; // String | The offer ID.
        try {
            AllegroPricesOfferConsentChangeResponse result = apiInstance.getAllegroPricesConsentForOffer(offerId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AllegroPricesApi#getAllegroPricesConsentForOffer");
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
| **offerId** | **String**| The offer ID. | |

### Return type

[**AllegroPricesOfferConsentChangeResponse**](AllegroPricesOfferConsentChangeResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Consent value returned successfully. |  -  |
| **401** | Unauthorized. |  -  |
| **403** | Offer does not belong to seller. |  -  |
| **404** | Offer not found. |  -  |


## getAllegroPricesEligibilityForAccount

> AllegroPricesEligibilityResponse getAllegroPricesEligibilityForAccount()

Get the current eligibility information for the account

Use this resource to get the current Allegro Prices eligibility information for the account on each of the available marketplaces. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#allegro-ceny-jak-zarzadzac-zgodami-na-uczestnictwo-w-programie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#allegro-prices-how-to-manage-program-participation-consents\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AllegroPricesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AllegroPricesApi apiInstance = new AllegroPricesApi(defaultClient);
        try {
            AllegroPricesEligibilityResponse result = apiInstance.getAllegroPricesEligibilityForAccount();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AllegroPricesApi#getAllegroPricesEligibilityForAccount");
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

[**AllegroPricesEligibilityResponse**](AllegroPricesEligibilityResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Allegro Prices eligibility information for the account returned successfully. |  -  |
| **401** | Unauthorized. |  -  |


## updateAllegroPricesConsentForAccount

> AllegroPricesAccountConsentChangeResponse updateAllegroPricesConsentForAccount(allegroPricesAccountChangeRequest)

Update consents for the account

Use this resource to update the Allegro Prices consent value for the account on chosen marketplaces. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#allegro-ceny-jak-zarzadzac-zgodami-na-uczestnictwo-w-programie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#allegro-prices-how-to-manage-program-participation-consents\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AllegroPricesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AllegroPricesApi apiInstance = new AllegroPricesApi(defaultClient);
        AllegroPricesAccountChangeRequest allegroPricesAccountChangeRequest = new AllegroPricesAccountChangeRequest(); // AllegroPricesAccountChangeRequest | 
        try {
            AllegroPricesAccountConsentChangeResponse result = apiInstance.updateAllegroPricesConsentForAccount(allegroPricesAccountChangeRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AllegroPricesApi#updateAllegroPricesConsentForAccount");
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
| **allegroPricesAccountChangeRequest** | [**AllegroPricesAccountChangeRequest**](AllegroPricesAccountChangeRequest.md)|  | |

### Return type

[**AllegroPricesAccountConsentChangeResponse**](AllegroPricesAccountConsentChangeResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Allegro Prices consents&#39; state for the account was updated successfully. |  -  |
| **400** | Bad request |  -  |
| **401** | Unauthorized |  -  |
| **422** | Unprocessable Entity |  -  |


## updateAllegroPricesConsentForOffer

> AllegroPricesOfferConsentChangeResponse updateAllegroPricesConsentForOffer(offerId, allegroPricesOfferChangeRequest)

Update consents for an offer

Use this resource to update the Allegro Prices consent value for the offer on chosen marketplaces. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-przypisac-oferte-kampanii-GRaj0q6Gwuy#allegro-ceny-jak-zarzadzac-zgodami-na-uczestnictwo-w-programie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-submit-offers-to-campaigns-AgGjd6EmyH4#allegro-prices-how-to-manage-program-participation-consents\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.AllegroPricesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        AllegroPricesApi apiInstance = new AllegroPricesApi(defaultClient);
        String offerId = "offerId_example"; // String | The offer ID.
        AllegroPricesOfferChangeRequest allegroPricesOfferChangeRequest = new AllegroPricesOfferChangeRequest(); // AllegroPricesOfferChangeRequest | 
        try {
            AllegroPricesOfferConsentChangeResponse result = apiInstance.updateAllegroPricesConsentForOffer(offerId, allegroPricesOfferChangeRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AllegroPricesApi#updateAllegroPricesConsentForOffer");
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
| **offerId** | **String**| The offer ID. | |
| **allegroPricesOfferChangeRequest** | [**AllegroPricesOfferChangeRequest**](AllegroPricesOfferChangeRequest.md)|  | |

### Return type

[**AllegroPricesOfferConsentChangeResponse**](AllegroPricesOfferConsentChangeResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Allegro Prices consents&#39; state for the offer updated successfully. |  -  |
| **400** | Bad request. |  -  |
| **401** | Unauthorized. |  -  |
| **403** | Offer does not belong to seller. |  -  |
| **404** | Offer not found. |  -  |
| **422** | Unprocessable Entity. |  -  |

