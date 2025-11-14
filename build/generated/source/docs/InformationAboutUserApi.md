# InformationAboutUserApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**addAdditionalEmailUsingPOST**](InformationAboutUserApi.md#addAdditionalEmailUsingPOST) | **POST** /account/additional-emails | Add a new additional email address to user&#39;s account |
| [**answerUserRatingUsingPUT**](InformationAboutUserApi.md#answerUserRatingUsingPUT) | **PUT** /sale/user-ratings/{ratingId}/answer | Answer for user&#39;s rating |
| [**deleteAdditionalEmailUsingDELETE**](InformationAboutUserApi.md#deleteAdditionalEmailUsingDELETE) | **DELETE** /account/additional-emails/{emailId} | Delete an additional email address |
| [**getAdditionalEmailUsingGET**](InformationAboutUserApi.md#getAdditionalEmailUsingGET) | **GET** /account/additional-emails/{emailId} | Get information about a particular additional email |
| [**getListOfAdditionalEmailsUsingGET**](InformationAboutUserApi.md#getListOfAdditionalEmailsUsingGET) | **GET** /account/additional-emails | Get user&#39;s additional emails |
| [**getSaleQualityUsingGET**](InformationAboutUserApi.md#getSaleQualityUsingGET) | **GET** /sale/quality | Get sales quality |
| [**getSellerSmartClassificationGET**](InformationAboutUserApi.md#getSellerSmartClassificationGET) | **GET** /sale/smart | Get Smart! seller classification report |
| [**getUserRatingUsingGET**](InformationAboutUserApi.md#getUserRatingUsingGET) | **GET** /sale/user-ratings/{ratingId} | Get the user&#39;s rating by given rating id |
| [**getUserRatingsUsingGET**](InformationAboutUserApi.md#getUserRatingsUsingGET) | **GET** /sale/user-ratings | Get the user&#39;s ratings |
| [**meGET**](InformationAboutUserApi.md#meGET) | **GET** /me | Get basic information about user |
| [**userRatingRemovalUsingPUT**](InformationAboutUserApi.md#userRatingRemovalUsingPUT) | **PUT** /sale/user-ratings/{ratingId}/removal | Request removal of user&#39;s rating |



## addAdditionalEmailUsingPOST

> AdditionalEmail addAdditionalEmailUsingPOST(additionalEmailRequest)

Add a new additional email address to user&#39;s account

Use this resource to add a new additional email address to account. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#jak-dodac-adres-e-mail\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#how-to-add-an-additional-email\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.InformationAboutUserApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        InformationAboutUserApi apiInstance = new InformationAboutUserApi(defaultClient);
        AdditionalEmailRequest additionalEmailRequest = new AdditionalEmailRequest(); // AdditionalEmailRequest | request
        try {
            AdditionalEmail result = apiInstance.addAdditionalEmailUsingPOST(additionalEmailRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InformationAboutUserApi#addAdditionalEmailUsingPOST");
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
| **additionalEmailRequest** | [**AdditionalEmailRequest**](AdditionalEmailRequest.md)| request | |

### Return type

[**AdditionalEmail**](AdditionalEmail.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json, */*


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Additional email added successfully |  -  |
| **400** | Bad request |  -  |
| **401** | Unauthorized |  -  |
| **422** | Email address provided in the request is not valid |  -  |


## answerUserRatingUsingPUT

> Answer answerUserRatingUsingPUT(ratingId, userRatingAnswerRequest)

Answer for user&#39;s rating

Use this resource to answer for received rating. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#jak-dodac-odpowiedz-na-ocene\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#how-to-answer-for-user-rating\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.InformationAboutUserApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        InformationAboutUserApi apiInstance = new InformationAboutUserApi(defaultClient);
        String ratingId = "5df0a6d1ef437e00255572a1"; // String | ID of the rating.
        UserRatingAnswerRequest userRatingAnswerRequest = new UserRatingAnswerRequest(); // UserRatingAnswerRequest | User rating answer request.
        try {
            Answer result = apiInstance.answerUserRatingUsingPUT(ratingId, userRatingAnswerRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InformationAboutUserApi#answerUserRatingUsingPUT");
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
| **ratingId** | **String**| ID of the rating. | |
| **userRatingAnswerRequest** | [**UserRatingAnswerRequest**](UserRatingAnswerRequest.md)| User rating answer request. | |

### Return type

[**Answer**](Answer.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | OK |  -  |
| **400** | Bad request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |


## deleteAdditionalEmailUsingDELETE

> deleteAdditionalEmailUsingDELETE(emailId)

Delete an additional email address

Use this resource to delete one of additional emails. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#jak-usunac-adres-e-mail\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#how-to-remove-e-mail\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.InformationAboutUserApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        InformationAboutUserApi apiInstance = new InformationAboutUserApi(defaultClient);
        String emailId = "emailId_example"; // String | Id of the additional email to be deleted.
        try {
            apiInstance.deleteAdditionalEmailUsingDELETE(emailId);
        } catch (ApiException e) {
            System.err.println("Exception when calling InformationAboutUserApi#deleteAdditionalEmailUsingDELETE");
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
| **emailId** | **String**| Id of the additional email to be deleted. | |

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
| **204** | Successfully deleted additional email |  -  |
| **401** | Unauthorized |  -  |
| **404** | Additional email not found |  -  |


## getAdditionalEmailUsingGET

> AdditionalEmail getAdditionalEmailUsingGET(emailId)

Get information about a particular additional email

Use this resource to retrieve a single additional email. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#jak-pobrac-szczegolowe-informacje-o-adresie-e-mail\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#how-to-retrieve-e-mail-details\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.InformationAboutUserApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        InformationAboutUserApi apiInstance = new InformationAboutUserApi(defaultClient);
        String emailId = "emailId_example"; // String | Id of the additional email.
        try {
            AdditionalEmail result = apiInstance.getAdditionalEmailUsingGET(emailId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InformationAboutUserApi#getAdditionalEmailUsingGET");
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
| **emailId** | **String**| Id of the additional email. | |

### Return type

[**AdditionalEmail**](AdditionalEmail.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json, */*


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Additional email returned successfully |  -  |
| **401** | Unauthorized |  -  |
| **404** | Additional email not found |  -  |


## getListOfAdditionalEmailsUsingGET

> AdditionalEmailsResponse getListOfAdditionalEmailsUsingGET()

Get user&#39;s additional emails

Use this resource to get a list of all additional email addresses assigned to account. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#jak-pobrac-adresy-e-mail\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#how-to-retrieve-email-addresses\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.InformationAboutUserApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        InformationAboutUserApi apiInstance = new InformationAboutUserApi(defaultClient);
        try {
            AdditionalEmailsResponse result = apiInstance.getListOfAdditionalEmailsUsingGET();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InformationAboutUserApi#getListOfAdditionalEmailsUsingGET");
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

[**AdditionalEmailsResponse**](AdditionalEmailsResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json, */*


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | List of user&#39;s additional emails returned successfully |  -  |
| **401** | Unauthorized |  -  |


## getSaleQualityUsingGET

> SalesQualityHistoryResponse getSaleQualityUsingGET()

Get sales quality

Use this resource to get current sales quality with at most 30 days history. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#jakosc-sprzedazy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#sales-quality\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.InformationAboutUserApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        InformationAboutUserApi apiInstance = new InformationAboutUserApi(defaultClient);
        try {
            SalesQualityHistoryResponse result = apiInstance.getSaleQualityUsingGET();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InformationAboutUserApi#getSaleQualityUsingGET");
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

[**SalesQualityHistoryResponse**](SalesQualityHistoryResponse.md)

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
| **403** | Forbidden |  -  |


## getSellerSmartClassificationGET

> SmartSellerClassificationReport getSellerSmartClassificationGET(marketplaceId)

Get Smart! seller classification report

Use this resource to get a full Smart! seller classification report. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#kwalifikacja-sprzedawcy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#seller-qualification\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.InformationAboutUserApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        InformationAboutUserApi apiInstance = new InformationAboutUserApi(defaultClient);
        String marketplaceId = "allegro-pl"; // String | Marketplace for which seller classification report will be returned. If not specified, the classification result for the seller's registration marketplace will be returned.
        try {
            SmartSellerClassificationReport result = apiInstance.getSellerSmartClassificationGET(marketplaceId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InformationAboutUserApi#getSellerSmartClassificationGET");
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
| **marketplaceId** | **String**| Marketplace for which seller classification report will be returned. If not specified, the classification result for the seller&#39;s registration marketplace will be returned. | [optional] |

### Return type

[**SmartSellerClassificationReport**](SmartSellerClassificationReport.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully returned seller Smart! classification report |  -  |
| **401** | Unauthorized action |  -  |
| **404** | Not Found |  -  |
| **422** | Unprocessable entity |  -  |


## getUserRatingUsingGET

> UserRating getUserRatingUsingGET(ratingId, acceptLanguage)

Get the user&#39;s rating by given rating id

Use this resource to receive your sales rating by given rating id. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#jak-pobrac-informacje-o-ocenie-sprzedazy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#how-to-retrieve-user-s-ratings-data\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.InformationAboutUserApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        InformationAboutUserApi apiInstance = new InformationAboutUserApi(defaultClient);
        String ratingId = "5df0a6d1ef437e00255572a1"; // String | The ID of the rating.
        String acceptLanguage = "en-US"; // String | Expected language of messages. The header is available only for content version 'application/vnd.allegro.beta.v1+json'.
        try {
            UserRating result = apiInstance.getUserRatingUsingGET(ratingId, acceptLanguage);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InformationAboutUserApi#getUserRatingUsingGET");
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
| **ratingId** | **String**| The ID of the rating. | |
| **acceptLanguage** | **String**| Expected language of messages. The header is available only for content version &#39;application/vnd.allegro.beta.v1+json&#39;. | [optional] [default to pl-PL] [enum: en-US, pl-PL, uk-UA, sk-SK, cs-CZ, hu-HU] |

### Return type

[**UserRating**](UserRating.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json, application/vnd.allegro.beta.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |


## getUserRatingsUsingGET

> UserRatingListResponse getUserRatingsUsingGET(acceptLanguage, recommended, lastChangedAtGte, lastChangedAtLte, offset, limit)

Get the user&#39;s ratings

Use this resource to receive your sales ratings sorted by last change date, starting from the latest. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#jak-pobrac-informacje-o-ocenie-sprzedazy\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#how-to-retrieve-user-s-ratings-data\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.InformationAboutUserApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        InformationAboutUserApi apiInstance = new InformationAboutUserApi(defaultClient);
        String acceptLanguage = "en-US"; // String | Expected language of messages. The header is available only for content version 'application/vnd.allegro.beta.v1+json'.
        String recommended = "true"; // String | Filter by recommended.
        OffsetDateTime lastChangedAtGte = OffsetDateTime.parse("2020-11-13T12:45:20.818Z"); // OffsetDateTime | Last change (creation or latest edition) date time in ISO 8601 format. The lower bound of date time range from which ratings will be fetched.
        OffsetDateTime lastChangedAtLte = OffsetDateTime.parse("2020-11-13T12:45:20.818Z"); // OffsetDateTime | Last change (creation or latest edition) date time in ISO 8601 format. The upper bound of date time range from which ratings will be fetched.
        Integer offset = 0; // Integer | The offset of elements in the response.
        Integer limit = 20; // Integer | The limit of elements in the response.
        try {
            UserRatingListResponse result = apiInstance.getUserRatingsUsingGET(acceptLanguage, recommended, lastChangedAtGte, lastChangedAtLte, offset, limit);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InformationAboutUserApi#getUserRatingsUsingGET");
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
| **acceptLanguage** | **String**| Expected language of messages. The header is available only for content version &#39;application/vnd.allegro.beta.v1+json&#39;. | [optional] [default to pl-PL] [enum: en-US, pl-PL, uk-UA, sk-SK, cs-CZ, hu-HU] |
| **recommended** | **String**| Filter by recommended. | [optional] [enum: true, false] |
| **lastChangedAtGte** | **OffsetDateTime**| Last change (creation or latest edition) date time in ISO 8601 format. The lower bound of date time range from which ratings will be fetched. | [optional] |
| **lastChangedAtLte** | **OffsetDateTime**| Last change (creation or latest edition) date time in ISO 8601 format. The upper bound of date time range from which ratings will be fetched. | [optional] |
| **offset** | **Integer**| The offset of elements in the response. | [optional] [default to 0] |
| **limit** | **Integer**| The limit of elements in the response. | [optional] [default to 20] |

### Return type

[**UserRatingListResponse**](UserRatingListResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json, application/vnd.allegro.beta.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |


## meGET

> MeResponse meGET()

Get basic information about user

Use this resource when you need basic information about authenticated user. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#informacje-o-uzytkowniku\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#information-about-user\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.InformationAboutUserApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        InformationAboutUserApi apiInstance = new InformationAboutUserApi(defaultClient);
        try {
            MeResponse result = apiInstance.meGET();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InformationAboutUserApi#meGET");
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

[**MeResponse**](MeResponse.md)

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
| **403** | Forbidden - when token is without user context |  -  |


## userRatingRemovalUsingPUT

> Removal userRatingRemovalUsingPUT(ratingId, userRatingRemovalRequest)

Request removal of user&#39;s rating

Use this resource to request removal of received rating. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-kontem-danymi-uzytkownika-ZM9YAKgPgi2#jak-wyslac-prosbe-o-usuniecie-oceny\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/account-and-user-data-management-jn9vBjqjnsw#how-to-send-a-request-to-remove-user-rating\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.InformationAboutUserApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        InformationAboutUserApi apiInstance = new InformationAboutUserApi(defaultClient);
        String ratingId = "5df0a6d1ef437e00255572a1"; // String | ID of the rating.
        UserRatingRemovalRequest userRatingRemovalRequest = new UserRatingRemovalRequest(); // UserRatingRemovalRequest | User rating removal request.
        try {
            Removal result = apiInstance.userRatingRemovalUsingPUT(ratingId, userRatingRemovalRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InformationAboutUserApi#userRatingRemovalUsingPUT");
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
| **ratingId** | **String**| ID of the rating. | |
| **userRatingRemovalRequest** | [**UserRatingRemovalRequest**](UserRatingRemovalRequest.md)| User rating removal request. | |

### Return type

[**Removal**](Removal.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | OK |  -  |
| **400** | Bad request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |

