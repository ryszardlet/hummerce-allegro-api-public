# OfferManagementApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**changePublicationStatusUsingPUT**](OfferManagementApi.md#changePublicationStatusUsingPUT) | **PUT** /sale/offer-publication-commands/{commandId} | Batch offer publish / unpublish |
| [**createChangePriceCommandUsingPUT**](OfferManagementApi.md#createChangePriceCommandUsingPUT) | **PUT** /offers/{offerId}/change-price-commands/{commandId} | Modify the Buy Now price in an offer |
| [**createProductOffers**](OfferManagementApi.md#createProductOffers) | **POST** /sale/product-offers | Create offer based on product |
| [**deleteOfferUsingDELETE**](OfferManagementApi.md#deleteOfferUsingDELETE) | **DELETE** /sale/offers/{offerId} | Delete a draft offer |
| [**editProductOffers**](OfferManagementApi.md#editProductOffers) | **PATCH** /sale/product-offers/{offerId} | Edit an offer |
| [**getAvailableOfferPromotionPackages**](OfferManagementApi.md#getAvailableOfferPromotionPackages) | **GET** /sale/offer-promotion-packages | Get all available offer promotion packages |
| [**getOfferPromoOptionsUsingGET**](OfferManagementApi.md#getOfferPromoOptionsUsingGET) | **GET** /sale/offers/{offerId}/promo-options | Get offer promotion packages |
| [**getOffersUnfilledParametersUsingGET1**](OfferManagementApi.md#getOffersUnfilledParametersUsingGET1) | **GET** /sale/offers/unfilled-parameters | Get offers with missing parameters |
| [**getProductOfferProcessingStatus**](OfferManagementApi.md#getProductOfferProcessingStatus) | **GET** /sale/product-offers/{offerId}/operations/{operationId} | Check the processing status of a POST or PATCH request |
| [**getPromoModificationCommandDetailedResultUsingGET**](OfferManagementApi.md#getPromoModificationCommandDetailedResultUsingGET) | **GET** /sale/offers/promo-options-commands/{commandId}/tasks | Modification command detailed result |
| [**getPromoModificationCommandResultUsingGET**](OfferManagementApi.md#getPromoModificationCommandResultUsingGET) | **GET** /sale/offers/promo-options-commands/{commandId} | Modification command summary |
| [**getPromoOptionsForSellerOffersUsingGET**](OfferManagementApi.md#getPromoOptionsForSellerOffersUsingGET) | **GET** /sale/offers/promo-options | Get promo options for seller&#39;s offers |
| [**getPublicationReportUsingGET**](OfferManagementApi.md#getPublicationReportUsingGET) | **GET** /sale/offer-publication-commands/{commandId} | Publish command summary |
| [**getPublicationTasksUsingGET**](OfferManagementApi.md#getPublicationTasksUsingGET) | **GET** /sale/offer-publication-commands/{commandId}/tasks | Publish command detailed report |
| [**modifyOfferPromoOptionsUsingPOST**](OfferManagementApi.md#modifyOfferPromoOptionsUsingPOST) | **POST** /sale/offers/{offerId}/promo-options-modification | Modify offer promotion packages |
| [**promoModificationCommandUsingPUT**](OfferManagementApi.md#promoModificationCommandUsingPUT) | **PUT** /sale/offers/promo-options-commands/{commandId} | Batch offer promotion package modification |



## changePublicationStatusUsingPUT

> GeneralReport changePublicationStatusUsingPUT(commandId, publicationChangeCommandDto)

Batch offer publish / unpublish

Use this resource to modify multiple offers publication at once. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#publikacja-oferty\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#offer-publication\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to 250 000 offer changes per hour or 9000 offer changes per minute.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferManagementApi apiInstance = new OfferManagementApi(defaultClient);
        String commandId = "commandId_example"; // String | Command identifier.
        PublicationChangeCommandDto publicationChangeCommandDto = new PublicationChangeCommandDto(); // PublicationChangeCommandDto | publicationChangeCommandDto
        try {
            GeneralReport result = apiInstance.changePublicationStatusUsingPUT(commandId, publicationChangeCommandDto);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferManagementApi#changePublicationStatusUsingPUT");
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
| **commandId** | **String**| Command identifier. | |
| **publicationChangeCommandDto** | [**PublicationChangeCommandDto**](PublicationChangeCommandDto.md)| publicationChangeCommandDto | |

### Return type

[**GeneralReport**](GeneralReport.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Command was registered |  -  |
| **400** | Semantically incorrect request or provided conditions not correct |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **409** | Command id was already used |  -  |
| **422** | Unprocessable Entity |  -  |


## createChangePriceCommandUsingPUT

> ChangePrice createChangePriceCommandUsingPUT(offerId, commandId, changePriceWithoutOutput)

Modify the Buy Now price in an offer

Use this resource to change the Buy Now price in a single offer. Read more: &lt;a href&#x3D;\&quot;../../news/mozliwosc-zmiany-ceny-kup-teraz-2YzrKRrr3Sl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/possibility-to-change-the-buy-it-now-price-q018mq8D2hW\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferManagementApi apiInstance = new OfferManagementApi(defaultClient);
        String offerId = "offerId_example"; // String | The offer identifier.
        String commandId = "commandId_example"; // String | The unique command id generated by you.
        ChangePriceWithoutOutput changePriceWithoutOutput = new ChangePriceWithoutOutput(); // ChangePriceWithoutOutput | 
        try {
            ChangePrice result = apiInstance.createChangePriceCommandUsingPUT(offerId, commandId, changePriceWithoutOutput);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferManagementApi#createChangePriceCommandUsingPUT");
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
| **commandId** | **String**| The unique command id generated by you. | |
| **changePriceWithoutOutput** | [**ChangePriceWithoutOutput**](ChangePriceWithoutOutput.md)|  | |

### Return type

[**ChangePrice**](ChangePrice.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The command was created successfully and is queued for processing. |  -  |
| **0** | An immediate error response is returned whether the command input data is not valid or there is an internal problem with our systems. |  -  |


## createProductOffers

> SaleProductOfferResponseV1 createProductOffers(saleProductOfferRequestV1, acceptLanguage)

Create offer based on product

Use this resource to create offer based on product. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#jak-wystawic-oferte-z-produktem-za-pomoca-zasobu-sale-product-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#how-to-list-an-offer-with-a-product-via-sale-product-offers-resource\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. Note that requests may be limited.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferManagementApi apiInstance = new OfferManagementApi(defaultClient);
        SaleProductOfferRequestV1 saleProductOfferRequestV1 = new SaleProductOfferRequestV1(); // SaleProductOfferRequestV1 | 
        String acceptLanguage = "en-US"; // String | Expected language of messages.
        try {
            SaleProductOfferResponseV1 result = apiInstance.createProductOffers(saleProductOfferRequestV1, acceptLanguage);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferManagementApi#createProductOffers");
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
| **saleProductOfferRequestV1** | [**SaleProductOfferRequestV1**](SaleProductOfferRequestV1.md)|  | |
| **acceptLanguage** | **String**| Expected language of messages. | [optional] [enum: en-US, pl-PL, uk-UA, sk-SK, cs-CZ, hu-HU] |

### Return type

[**SaleProductOfferResponseV1**](SaleProductOfferResponseV1.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Offer created successfully. |  -  |
| **202** | The product-offer creation request has been accepted for processing, but the processing has not been completed. |  * Location - The location URI points to a resource that will display the status of the asynchronous processing. <br>  * Retry-after - An estimate time in seconds of when you should poll the location uri to get the status of the asynchronous processing. <br>  |
| **400** | Bad request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden - not allowed to access. |  -  |
| **422** | Unprocessable Entity |  -  |


## deleteOfferUsingDELETE

> deleteOfferUsingDELETE(offerId)

Delete a draft offer

Use this resource to delete a draft offer. Read more: &lt;a href&#x3D;\&quot;../../news/nowy-zasob-do-usuwania-draftow-ofert-aMDnGka2RuL\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resource-draft-delete-yPy9lq6myh0\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferManagementApi apiInstance = new OfferManagementApi(defaultClient);
        String offerId = "offerId_example"; // String | Offer identifier.
        try {
            apiInstance.deleteOfferUsingDELETE(offerId);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferManagementApi#deleteOfferUsingDELETE");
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
| **204** | No content |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |


## editProductOffers

> SaleProductOfferResponseV1 editProductOffers(offerId, saleProductOfferPatchRequestV1, acceptLanguage)

Edit an offer

Use this resource to edit offer. This resource allows you to edit each field independently, so use it if you want to change only, for example, the price or the quantity in an offer. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#edycja-pojedynczej-oferty\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#editing-single-offer\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. Note that requests may be limited.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferManagementApi apiInstance = new OfferManagementApi(defaultClient);
        String offerId = "offerId_example"; // String | The offer identifier.
        SaleProductOfferPatchRequestV1 saleProductOfferPatchRequestV1 = new SaleProductOfferPatchRequestV1(); // SaleProductOfferPatchRequestV1 | 
        String acceptLanguage = "en-US"; // String | Expected language of messages.
        try {
            SaleProductOfferResponseV1 result = apiInstance.editProductOffers(offerId, saleProductOfferPatchRequestV1, acceptLanguage);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferManagementApi#editProductOffers");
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
| **saleProductOfferPatchRequestV1** | [**SaleProductOfferPatchRequestV1**](SaleProductOfferPatchRequestV1.md)|  | |
| **acceptLanguage** | **String**| Expected language of messages. | [optional] [enum: en-US, pl-PL, uk-UA, sk-SK, cs-CZ, hu-HU] |

### Return type

[**SaleProductOfferResponseV1**](SaleProductOfferResponseV1.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Offer edited successfully. |  -  |
| **202** | The request to edit product-offer has been accepted for processing, but the processing has not been completed. |  * Location - The location URI points to a resource that will display the status of the asynchronous processing. <br>  * Retry-after - An estimate time in seconds of when you should poll the location uri to get the status of the asynchronous processing. <br>  |
| **400** | Bad request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden - not allowed to access. |  -  |
| **404** | Not Found. Offer not found. |  -  |
| **409** | Conflict. The current state of the offer does not allow to perform the request (e.g. The previous edition of the offer is still being processed). |  -  |
| **422** | Unprocessable Entity |  -  |


## getAvailableOfferPromotionPackages

> AvailablePromotionPackages getAvailableOfferPromotionPackages()

Get all available offer promotion packages

Use this resource to retrieve all available offer promotion packages. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-dostepne-opcje-promowania\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-available-promo-options\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferManagementApi;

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

        OfferManagementApi apiInstance = new OfferManagementApi(defaultClient);
        try {
            AvailablePromotionPackages result = apiInstance.getAvailableOfferPromotionPackages();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferManagementApi#getAvailableOfferPromotionPackages");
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

[**AvailablePromotionPackages**](AvailablePromotionPackages.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user), [bearer-token-for-application](../README.md#bearer-token-for-application)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Offer promotion packages returned successfully. |  -  |
| **401** | Unauthorized |  -  |


## getOfferPromoOptionsUsingGET

> OfferPromoOptions getOfferPromoOptionsUsingGET(offerId)

Get offer promotion packages

Use this resource to get promotion packages assigned to an offer. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-opcje-promowania-przypisane-do-oferty\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-promo-options-assigned-to-an-offer\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferManagementApi apiInstance = new OfferManagementApi(defaultClient);
        String offerId = "9991337999"; // String | Offer identifier.
        try {
            OfferPromoOptions result = apiInstance.getOfferPromoOptionsUsingGET(offerId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferManagementApi#getOfferPromoOptionsUsingGET");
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

### Return type

[**OfferPromoOptions**](OfferPromoOptions.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Offer promotion packages returned successfully |  -  |
| **401** | Unauthorized |  -  |
| **403** | Offer does not belong to seller. |  -  |


## getOffersUnfilledParametersUsingGET1

> UnfilledParametersResponse getOffersUnfilledParametersUsingGET1(offerId, parameterType, offset, limit)

Get offers with missing parameters

Use this resource to get information about required parameters or parameters scheduled to become required that are not filled in offers. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-sprawdzic-nieuzupelnione-parametry-w-ofertach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-check-unfilled-parameters-in-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferManagementApi apiInstance = new OfferManagementApi(defaultClient);
        List<String> offerId = Arrays.asList(); // List<String> | List of offer ids. If empty all offers with unfilled parameters will be returned.
        String parameterType = "REQUIRED"; // String | Filter by parameter type.
        Integer offset = 0; // Integer | The offset of elements in the response.
        Integer limit = 100; // Integer | The limit of elements in the response.
        try {
            UnfilledParametersResponse result = apiInstance.getOffersUnfilledParametersUsingGET1(offerId, parameterType, offset, limit);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferManagementApi#getOffersUnfilledParametersUsingGET1");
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
| **offerId** | [**List&lt;String&gt;**](String.md)| List of offer ids. If empty all offers with unfilled parameters will be returned. | [optional] |
| **parameterType** | **String**| Filter by parameter type. | [optional] [enum: REQUIRED, REQUIREMENT_PLANNED] |
| **offset** | **Integer**| The offset of elements in the response. | [optional] [default to 0] |
| **limit** | **Integer**| The limit of elements in the response. | [optional] [default to 100] |

### Return type

[**UnfilledParametersResponse**](UnfilledParametersResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Unfilled offer parameters were returned successfully. |  -  |
| **400** | Bad Request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |


## getProductOfferProcessingStatus

> SaleProductOfferStatusResponse getProductOfferProcessingStatus(offerId, operationId, acceptLanguage)

Check the processing status of a POST or PATCH request

The URI for the resource given by Location header of POST /sale/product-offers and PATCH /sale/product-offers/{offerId}. Use this resource to check processing status of a POST or PATCH request. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#publikacja-oferty-w-asynchronicznym-api\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#offer-publication-in-asynchronous-api\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferManagementApi apiInstance = new OfferManagementApi(defaultClient);
        String offerId = "offerId_example"; // String | Offer identifier.
        String operationId = "operationId_example"; // String | Operation identifier provided in location header of POST or PATCH request.
        String acceptLanguage = "en-US"; // String | Expected language of messages.
        try {
            SaleProductOfferStatusResponse result = apiInstance.getProductOfferProcessingStatus(offerId, operationId, acceptLanguage);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferManagementApi#getProductOfferProcessingStatus");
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
| **operationId** | **String**| Operation identifier provided in location header of POST or PATCH request. | |
| **acceptLanguage** | **String**| Expected language of messages. | [optional] [enum: en-US, pl-PL, uk-UA, sk-SK, cs-CZ, hu-HU] |

### Return type

[**SaleProductOfferStatusResponse**](SaleProductOfferStatusResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **202** | The request processing has not been completed. |  -  |
| **303** | The processing of product-offer has been completed. The Location header provide information about the location of processed resource. |  -  |
| **400** | Syntactically incorrect request |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |


## getPromoModificationCommandDetailedResultUsingGET

> PromoModificationReport getPromoModificationCommandDetailedResultUsingGET(commandId, limit, offset)

Modification command detailed result

Use this resource to retrieve the result of an offer modification command. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-sprawdzic-szczegolowy-raport-zadania\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-check-a-detailed-report-of-your-task\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferManagementApi apiInstance = new OfferManagementApi(defaultClient);
        String commandId = "commandId_example"; // String | Command identifier.
        Integer limit = 100; // Integer | The limit of returned items.
        Integer offset = 0; // Integer | The offset of returned items.
        try {
            PromoModificationReport result = apiInstance.getPromoModificationCommandDetailedResultUsingGET(commandId, limit, offset);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferManagementApi#getPromoModificationCommandDetailedResultUsingGET");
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
| **commandId** | **String**| Command identifier. | |
| **limit** | **Integer**| The limit of returned items. | [optional] [default to 100] |
| **offset** | **Integer**| The offset of returned items. | [optional] [default to 0] |

### Return type

[**PromoModificationReport**](PromoModificationReport.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Report successfully returned. |  -  |
| **401** | Unauthorized |  -  |
| **403** | Batch modification command does not belong to seller. |  -  |
| **404** | Batch modification command does not exist. |  -  |


## getPromoModificationCommandResultUsingGET

> PromoGeneralReport getPromoModificationCommandResultUsingGET(commandId)

Modification command summary

Use this resource to find out how many offers were edited within one {commandId}. You will receive a summary with a number of successfully edited offers and errors. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-dodac-lub-edytowac-opcje-promowania-na-wielu-ofertach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-add-or-change-promo-options-in-multiple-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferManagementApi apiInstance = new OfferManagementApi(defaultClient);
        String commandId = "commandId_example"; // String | Command identifier.
        try {
            PromoGeneralReport result = apiInstance.getPromoModificationCommandResultUsingGET(commandId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferManagementApi#getPromoModificationCommandResultUsingGET");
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
| **commandId** | **String**| Command identifier. | |

### Return type

[**PromoGeneralReport**](PromoGeneralReport.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Summary successfully returned. |  -  |
| **401** | Unauthorized |  -  |
| **403** | Batch modification command does not belong to seller. |  -  |
| **404** | Batch modification command does not exist. |  -  |


## getPromoOptionsForSellerOffersUsingGET

> OfferPromoOptionsForSeller getPromoOptionsForSellerOffersUsingGET(limit, offset)

Get promo options for seller&#39;s offers

Use this resource to retrieve promo options for seller offers. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-opcje-promowania-dla-wielu-ofert\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-available-promo-options-for-multiple-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferManagementApi apiInstance = new OfferManagementApi(defaultClient);
        Integer limit = 5000; // Integer | Limit of promo options per page.
        Long offset = 0L; // Long | Distance between the beginning of the document and the point from which promo options are returned.
        try {
            OfferPromoOptionsForSeller result = apiInstance.getPromoOptionsForSellerOffersUsingGET(limit, offset);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferManagementApi#getPromoOptionsForSellerOffersUsingGET");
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
| **limit** | **Integer**| Limit of promo options per page. | [optional] [default to 5000] |
| **offset** | **Long**| Distance between the beginning of the document and the point from which promo options are returned. | [optional] [default to 0] |

### Return type

[**OfferPromoOptionsForSeller**](OfferPromoOptionsForSeller.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Promo options for seller offers successfully returned. |  -  |
| **400** | Bad request |  -  |
| **401** | Unauthorized |  -  |


## getPublicationReportUsingGET

> GeneralReport getPublicationReportUsingGET(commandId)

Publish command summary

Use this resource to retrieve information about the offer listing statuses. You will receive a summary with a number of correctly listed offers and errors. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#zestawienie-zadan\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#task-list\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferManagementApi apiInstance = new OfferManagementApi(defaultClient);
        String commandId = "commandId_example"; // String | Command identifier.
        try {
            GeneralReport result = apiInstance.getPublicationReportUsingGET(commandId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferManagementApi#getPublicationReportUsingGET");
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
| **commandId** | **String**| Command identifier. | |

### Return type

[**GeneralReport**](GeneralReport.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Report was generated and successfully returned |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Command not found |  -  |


## getPublicationTasksUsingGET

> TaskReport getPublicationTasksUsingGET(commandId, limit, offset)

Publish command detailed report

Use this resource to retrieve information about the offer statuses on the site (Defaults: limit &#x3D; 100, offset &#x3D; 0). Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#asynchroniczne-procesowanie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#asynchronous-processing\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferManagementApi apiInstance = new OfferManagementApi(defaultClient);
        String commandId = "commandId_example"; // String | Command identifier.
        Integer limit = 100; // Integer | The limit of elements in the response.
        Integer offset = 0; // Integer | The offset of elements in the response.
        try {
            TaskReport result = apiInstance.getPublicationTasksUsingGET(commandId, limit, offset);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferManagementApi#getPublicationTasksUsingGET");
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
| **commandId** | **String**| Command identifier. | |
| **limit** | **Integer**| The limit of elements in the response. | [optional] [default to 100] |
| **offset** | **Integer**| The offset of elements in the response. | [optional] [default to 0] |

### Return type

[**TaskReport**](TaskReport.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Task status successfully returned |  -  |
| **401** | Unauthorized |  -  |
| **403** | Forbidden |  -  |
| **404** | Command not found |  -  |
| **422** | Unprocessable Entity |  -  |


## modifyOfferPromoOptionsUsingPOST

> OfferPromoOptions modifyOfferPromoOptionsUsingPOST(offerId, promoOptionsModifications)

Modify offer promotion packages

Use this resource to modify offer promotion packages. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-dodac-lub-zmienic-opcje-promowania-w-pojedynczej-ofercie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-add-or-change-promo-options-in-a-single-offer\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferManagementApi apiInstance = new OfferManagementApi(defaultClient);
        String offerId = "9991337999"; // String | Offer identifier.
        PromoOptionsModifications promoOptionsModifications = new PromoOptionsModifications(); // PromoOptionsModifications | request
        try {
            OfferPromoOptions result = apiInstance.modifyOfferPromoOptionsUsingPOST(offerId, promoOptionsModifications);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferManagementApi#modifyOfferPromoOptionsUsingPOST");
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
| **promoOptionsModifications** | [**PromoOptionsModifications**](PromoOptionsModifications.md)| request | |

### Return type

[**OfferPromoOptions**](OfferPromoOptions.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Offer promotion packages modified successfully. |  -  |
| **401** | Unauthorized |  -  |
| **403** | Offer does not belong to seller. |  -  |
| **422** | Offer does not exist or unsupported package name or unsupported change type. |  -  |


## promoModificationCommandUsingPUT

> PromoGeneralReport promoModificationCommandUsingPUT(commandId, promoOptionsCommand)

Batch offer promotion package modification

Use this resource to modify promotion packages on multiple offers at once. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-dodac-lub-edytowac-opcje-promowania-na-wielu-ofertach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-add-or-change-promo-options-in-multiple-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.OfferManagementApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        OfferManagementApi apiInstance = new OfferManagementApi(defaultClient);
        String commandId = "aca8103b-14eb-4855-b9b3-de5bef06bd30"; // String | Command identifier. Must be a UUID.
        PromoOptionsCommand promoOptionsCommand = new PromoOptionsCommand(); // PromoOptionsCommand | Promo packages modification command request.
        try {
            PromoGeneralReport result = apiInstance.promoModificationCommandUsingPUT(commandId, promoOptionsCommand);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OfferManagementApi#promoModificationCommandUsingPUT");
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
| **commandId** | **String**| Command identifier. Must be a UUID. | |
| **promoOptionsCommand** | [**PromoOptionsCommand**](PromoOptionsCommand.md)| Promo packages modification command request. | |

### Return type

[**PromoGeneralReport**](PromoGeneralReport.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Command was registered |  -  |
| **401** | Unauthorized |  -  |
| **409** | Command id already in use. |  -  |
| **422** | Size of batch should be between 1 and 1000 offers or unsupported modification time. |  -  |

