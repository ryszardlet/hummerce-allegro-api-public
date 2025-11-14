# ImagesAndAttachmentsApi

All URIs are relative to *https://api.allegro.pl*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createOfferAttachmentUsingPOST**](ImagesAndAttachmentsApi.md#createOfferAttachmentUsingPOST) | **POST** /sale/offer-attachments | Create an offer attachment |
| [**getOfferAttachment**](ImagesAndAttachmentsApi.md#getOfferAttachment) | **GET** /sale/offer-attachments/{attachmentId} | Get offer attachment details |
| [**uploadOfferAttachmentUsingPUT**](ImagesAndAttachmentsApi.md#uploadOfferAttachmentUsingPUT) | **PUT** /sale/offer-attachments/{attachmentId} | Upload an offer attachment |
| [**uploadOfferImageUsingPOST**](ImagesAndAttachmentsApi.md#uploadOfferImageUsingPOST) | **POST** /sale/images | Upload an offer image |



## createOfferAttachmentUsingPOST

> OfferAttachment createOfferAttachmentUsingPOST(offerAttachmentRequest)

Create an offer attachment

You can attach pdf, jpeg or png files to your offers. We will present them under the offer description in the Additional information section. You can attach multiple files to one offer – one per each type from the list:   * Guide (MANUAL). Allowed media types: PDF   * Special offer terms (SPECIAL_OFFER_RULES). Allowed media types: PDF   * Competition terms (COMPETITION_RULES). Allowed media types: PDF   * Book excerpt (BOOK_EXCERPT). Allowed media types: PDF   * Manual (USER_MANUAL). Allowed media types: PDF   * Installation manual (INSTALLATION_INSTRUCTIONS). Allowed media types: PDF   * Game manual (GAME_INSTRUCTIONS). Allowed media types: PDF   * Energy label (ENERGY_LABEL). Allowed media types: JPEG, JPG, PNG   * Product information sheet (PRODUCT_INFORMATION_SHEET). Allowed media types: PDF   * Tire label (TIRE_LABEL). Allowed media types: JPEG, JPG, PNG   * Data processing sheet - software (SOFTWARE_DATA_PROCESSING). Allowed media types: PDF   * Data processing sheet - device (HARDWARE_DATA_PROCESSING). Allowed media types: PDF  You can attach up to 20 files to one product for:   * Safety information manual (SAFETY_INFORMATION_MANUAL). Allowed media types: PDF, JPEG, JPG, PNG  Uploading attachments flow:   1. Create an attachment object to receive an upload URL (*POST /sale/offer-attachments*),   2. Use the upload URL to submit the file (*PUT /sale/offer-attachments/{attachmentId}*),   3. Add attachments to the offer (*PATCH /sale/product-offers/{offerId}*).  Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#zalaczniki\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#attachments\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ImagesAndAttachmentsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ImagesAndAttachmentsApi apiInstance = new ImagesAndAttachmentsApi(defaultClient);
        OfferAttachmentRequest offerAttachmentRequest = new OfferAttachmentRequest(); // OfferAttachmentRequest | offer attachment
        try {
            OfferAttachment result = apiInstance.createOfferAttachmentUsingPOST(offerAttachmentRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ImagesAndAttachmentsApi#createOfferAttachmentUsingPOST");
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
| **offerAttachmentRequest** | [**OfferAttachmentRequest**](OfferAttachmentRequest.md)| offer attachment | |

### Return type

[**OfferAttachment**](OfferAttachment.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Attachment created successfully |  -  |
| **400** | Syntactically incorrect request |  -  |
| **401** | Invalid or missing bearer token |  -  |
| **415** | Unsupported media type |  -  |
| **422** | Unprocessable Entity |  -  |


## getOfferAttachment

> OfferAttachment getOfferAttachment(attachmentId)

Get offer attachment details

Get details of an offer attachments, including download link, by attachment identifier (\&quot;attachmentId\&quot;). The attachment id can be retrieved by querying a particular offer, for example by using &lt;a href&#x3D;\&quot;#operation/getProductOffer\&quot;&gt;&#x60;GET /sale/product-offers/{offerId}&#x60;&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ImagesAndAttachmentsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ImagesAndAttachmentsApi apiInstance = new ImagesAndAttachmentsApi(defaultClient);
        String attachmentId = "attachmentId_example"; // String | The ID of the attachment.
        try {
            OfferAttachment result = apiInstance.getOfferAttachment(attachmentId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ImagesAndAttachmentsApi#getOfferAttachment");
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
| **attachmentId** | **String**| The ID of the attachment. | |

### Return type

[**OfferAttachment**](OfferAttachment.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Offer attachment details |  -  |
| **403** | User has no access to an attachment |  -  |
| **404** | Non existing attachment |  -  |


## uploadOfferAttachmentUsingPUT

> OfferAttachment uploadOfferAttachmentUsingPUT(attachmentId, body)

Upload an offer attachment

Upload an offer attachment. This operation should be used after creating an offer attachment with *POST /sale/offer-attachments* **Important!** You can find the URL address to upload the file to our server in the *Location* response header of *POST /sale/offer-attachments*. The URL is unique and one-time. As its format may change in time, you should always use the address from the header. Do not compose the address on your own. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#zalaczniki\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#attachments\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ImagesAndAttachmentsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ImagesAndAttachmentsApi apiInstance = new ImagesAndAttachmentsApi(defaultClient);
        String attachmentId = "attachmentId_example"; // String | The ID of the attachment.
        File body = new File("/path/to/file"); // File | 
        try {
            OfferAttachment result = apiInstance.uploadOfferAttachmentUsingPUT(attachmentId, body);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ImagesAndAttachmentsApi#uploadOfferAttachmentUsingPUT");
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
| **attachmentId** | **String**| The ID of the attachment. | |
| **body** | **File**|  | [optional] |

### Return type

[**OfferAttachment**](OfferAttachment.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/pdf, image/jpeg, image/png
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | File uploaded correctly |  -  |
| **400** | Syntactically incorrect request |  -  |
| **401** | Invalid or missing bearer token |  -  |
| **415** | Unsupported media type |  -  |


## uploadOfferImageUsingPOST

> OfferImageUploadResponse uploadOfferImageUsingPOST(offerImageLinkUploadRequest)

Upload an offer image

Upload image to our servers. You can choose from two upload options:   * \\- provide a link and we will download an image for you   * \\- send an image as binary data  **Important!** Remember to use dedicated domain for upload, i.e.   * \\- https://upload.allegro.pl for Production   * \\- https://upload.allegro.pl.allegrosandbox.pl for Sandbox  Read more about the rules for photos in an offer&#39;s gallery and description: &lt;a href&#x3D;\&quot;https://help.allegro.com/pl/sell/a/zasady-dla-zdjec-w-galerii-i-w-opisie-8dvWz3eo4T5?marketplaceId&#x3D;allegro-pl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;https://help.allegro.com/en/sell/a/rules-for-images-in-the-gallery-and-in-descriptions-8dvWB8Y2PIq\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.

### Example

```java
// Import classes:
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.invoker.ApiException;
import com.hummerce.modules.allegroApi.invoker.Configuration;
import com.hummerce.modules.allegroApi.invoker.auth.*;
import com.hummerce.modules.allegroApi.invoker.models.*;
import com.hummerce.modules.allegroApi.ImagesAndAttachmentsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.allegro.pl");
        
        // Configure OAuth2 access token for authorization: bearer-token-for-user
        OAuth bearer-token-for-user = (OAuth) defaultClient.getAuthentication("bearer-token-for-user");
        bearer-token-for-user.setAccessToken("YOUR ACCESS TOKEN");

        ImagesAndAttachmentsApi apiInstance = new ImagesAndAttachmentsApi(defaultClient);
        OfferImageLinkUploadRequest offerImageLinkUploadRequest = new OfferImageLinkUploadRequest(); // OfferImageLinkUploadRequest | 
        try {
            OfferImageUploadResponse result = apiInstance.uploadOfferImageUsingPOST(offerImageLinkUploadRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ImagesAndAttachmentsApi#uploadOfferImageUsingPOST");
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
| **offerImageLinkUploadRequest** | [**OfferImageLinkUploadRequest**](OfferImageLinkUploadRequest.md)|  | |

### Return type

[**OfferImageUploadResponse**](OfferImageUploadResponse.md)

### Authorization

[bearer-token-for-user](../README.md#bearer-token-for-user)

### HTTP request headers

- **Content-Type**: application/vnd.allegro.public.v1+json, image/jpeg, image/png, image/webp
- **Accept**: application/vnd.allegro.public.v1+json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Image uploaded correctly |  -  |
| **400** | Syntactically incorrect request |  -  |
| **401** | Invalid or missing bearer token |  -  |
| **403** | Authorization problem |  -  |
| **413** | Image is too big |  -  |
| **415** | Unsupported media type |  -  |
| **422** | Unprocessable entity (problem with image server) |  -  |

