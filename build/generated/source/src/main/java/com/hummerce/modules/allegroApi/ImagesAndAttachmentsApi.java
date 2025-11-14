package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import java.io.File;
import com.hummerce.modules.allegroApi.model.OfferAttachment;
import com.hummerce.modules.allegroApi.model.OfferAttachmentRequest;
import com.hummerce.modules.allegroApi.model.OfferImageLinkUploadRequest;
import com.hummerce.modules.allegroApi.model.OfferImageUploadResponse;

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
public class ImagesAndAttachmentsApi {
    private ApiClient apiClient;

    public ImagesAndAttachmentsApi() {
        this(new ApiClient());
    }

    public ImagesAndAttachmentsApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Create an offer attachment
     * You can attach pdf, jpeg or png files to your offers. We will present them under the offer description in the Additional information section. You can attach multiple files to one offer – one per each type from the list:   * Guide (MANUAL). Allowed media types: PDF   * Special offer terms (SPECIAL_OFFER_RULES). Allowed media types: PDF   * Competition terms (COMPETITION_RULES). Allowed media types: PDF   * Book excerpt (BOOK_EXCERPT). Allowed media types: PDF   * Manual (USER_MANUAL). Allowed media types: PDF   * Installation manual (INSTALLATION_INSTRUCTIONS). Allowed media types: PDF   * Game manual (GAME_INSTRUCTIONS). Allowed media types: PDF   * Energy label (ENERGY_LABEL). Allowed media types: JPEG, JPG, PNG   * Product information sheet (PRODUCT_INFORMATION_SHEET). Allowed media types: PDF   * Tire label (TIRE_LABEL). Allowed media types: JPEG, JPG, PNG   * Data processing sheet - software (SOFTWARE_DATA_PROCESSING). Allowed media types: PDF   * Data processing sheet - device (HARDWARE_DATA_PROCESSING). Allowed media types: PDF  You can attach up to 20 files to one product for:   * Safety information manual (SAFETY_INFORMATION_MANUAL). Allowed media types: PDF, JPEG, JPG, PNG  Uploading attachments flow:   1. Create an attachment object to receive an upload URL (*POST /sale/offer-attachments*),   2. Use the upload URL to submit the file (*PUT /sale/offer-attachments/{attachmentId}*),   3. Add attachments to the offer (*PATCH /sale/product-offers/{offerId}*).  Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#zalaczniki\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#attachments\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Attachment created successfully
     * <p><b>400</b> - Syntactically incorrect request
     * <p><b>401</b> - Invalid or missing bearer token
     * <p><b>415</b> - Unsupported media type
     * <p><b>422</b> - Unprocessable Entity
     * @param offerAttachmentRequest offer attachment (required)
     * @return OfferAttachment
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public OfferAttachment createOfferAttachmentUsingPOST(OfferAttachmentRequest offerAttachmentRequest) throws RestClientException {
        return createOfferAttachmentUsingPOSTWithHttpInfo(offerAttachmentRequest).getBody();
    }

    /**
     * Create an offer attachment
     * You can attach pdf, jpeg or png files to your offers. We will present them under the offer description in the Additional information section. You can attach multiple files to one offer – one per each type from the list:   * Guide (MANUAL). Allowed media types: PDF   * Special offer terms (SPECIAL_OFFER_RULES). Allowed media types: PDF   * Competition terms (COMPETITION_RULES). Allowed media types: PDF   * Book excerpt (BOOK_EXCERPT). Allowed media types: PDF   * Manual (USER_MANUAL). Allowed media types: PDF   * Installation manual (INSTALLATION_INSTRUCTIONS). Allowed media types: PDF   * Game manual (GAME_INSTRUCTIONS). Allowed media types: PDF   * Energy label (ENERGY_LABEL). Allowed media types: JPEG, JPG, PNG   * Product information sheet (PRODUCT_INFORMATION_SHEET). Allowed media types: PDF   * Tire label (TIRE_LABEL). Allowed media types: JPEG, JPG, PNG   * Data processing sheet - software (SOFTWARE_DATA_PROCESSING). Allowed media types: PDF   * Data processing sheet - device (HARDWARE_DATA_PROCESSING). Allowed media types: PDF  You can attach up to 20 files to one product for:   * Safety information manual (SAFETY_INFORMATION_MANUAL). Allowed media types: PDF, JPEG, JPG, PNG  Uploading attachments flow:   1. Create an attachment object to receive an upload URL (*POST /sale/offer-attachments*),   2. Use the upload URL to submit the file (*PUT /sale/offer-attachments/{attachmentId}*),   3. Add attachments to the offer (*PATCH /sale/product-offers/{offerId}*).  Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#zalaczniki\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#attachments\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Attachment created successfully
     * <p><b>400</b> - Syntactically incorrect request
     * <p><b>401</b> - Invalid or missing bearer token
     * <p><b>415</b> - Unsupported media type
     * <p><b>422</b> - Unprocessable Entity
     * @param offerAttachmentRequest offer attachment (required)
     * @return ResponseEntity&lt;OfferAttachment&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<OfferAttachment> createOfferAttachmentUsingPOSTWithHttpInfo(OfferAttachmentRequest offerAttachmentRequest) throws RestClientException {
        Object localVarPostBody = offerAttachmentRequest;
        
        // verify the required parameter 'offerAttachmentRequest' is set
        if (offerAttachmentRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerAttachmentRequest' when calling createOfferAttachmentUsingPOST");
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

        ParameterizedTypeReference<OfferAttachment> localReturnType = new ParameterizedTypeReference<OfferAttachment>() {};
        return apiClient.invokeAPI("/sale/offer-attachments", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get offer attachment details
     * Get details of an offer attachments, including download link, by attachment identifier (\&quot;attachmentId\&quot;). The attachment id can be retrieved by querying a particular offer, for example by using &lt;a href&#x3D;\&quot;#operation/getProductOffer\&quot;&gt;&#x60;GET /sale/product-offers/{offerId}&#x60;&lt;/a&gt;.
     * <p><b>200</b> - Offer attachment details
     * <p><b>403</b> - User has no access to an attachment
     * <p><b>404</b> - Non existing attachment
     * @param attachmentId The ID of the attachment. (required)
     * @return OfferAttachment
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public OfferAttachment getOfferAttachment(String attachmentId) throws RestClientException {
        return getOfferAttachmentWithHttpInfo(attachmentId).getBody();
    }

    /**
     * Get offer attachment details
     * Get details of an offer attachments, including download link, by attachment identifier (\&quot;attachmentId\&quot;). The attachment id can be retrieved by querying a particular offer, for example by using &lt;a href&#x3D;\&quot;#operation/getProductOffer\&quot;&gt;&#x60;GET /sale/product-offers/{offerId}&#x60;&lt;/a&gt;.
     * <p><b>200</b> - Offer attachment details
     * <p><b>403</b> - User has no access to an attachment
     * <p><b>404</b> - Non existing attachment
     * @param attachmentId The ID of the attachment. (required)
     * @return ResponseEntity&lt;OfferAttachment&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<OfferAttachment> getOfferAttachmentWithHttpInfo(String attachmentId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'attachmentId' is set
        if (attachmentId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'attachmentId' when calling getOfferAttachment");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("attachmentId", attachmentId);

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

        ParameterizedTypeReference<OfferAttachment> localReturnType = new ParameterizedTypeReference<OfferAttachment>() {};
        return apiClient.invokeAPI("/sale/offer-attachments/{attachmentId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Upload an offer attachment
     * Upload an offer attachment. This operation should be used after creating an offer attachment with *POST /sale/offer-attachments* **Important!** You can find the URL address to upload the file to our server in the *Location* response header of *POST /sale/offer-attachments*. The URL is unique and one-time. As its format may change in time, you should always use the address from the header. Do not compose the address on your own. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#zalaczniki\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#attachments\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - File uploaded correctly
     * <p><b>400</b> - Syntactically incorrect request
     * <p><b>401</b> - Invalid or missing bearer token
     * <p><b>415</b> - Unsupported media type
     * @param attachmentId The ID of the attachment. (required)
     * @param body  (optional)
     * @return OfferAttachment
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public OfferAttachment uploadOfferAttachmentUsingPUT(String attachmentId, File body) throws RestClientException {
        return uploadOfferAttachmentUsingPUTWithHttpInfo(attachmentId, body).getBody();
    }

    /**
     * Upload an offer attachment
     * Upload an offer attachment. This operation should be used after creating an offer attachment with *POST /sale/offer-attachments* **Important!** You can find the URL address to upload the file to our server in the *Location* response header of *POST /sale/offer-attachments*. The URL is unique and one-time. As its format may change in time, you should always use the address from the header. Do not compose the address on your own. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#zalaczniki\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#attachments\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - File uploaded correctly
     * <p><b>400</b> - Syntactically incorrect request
     * <p><b>401</b> - Invalid or missing bearer token
     * <p><b>415</b> - Unsupported media type
     * @param attachmentId The ID of the attachment. (required)
     * @param body  (optional)
     * @return ResponseEntity&lt;OfferAttachment&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<OfferAttachment> uploadOfferAttachmentUsingPUTWithHttpInfo(String attachmentId, File body) throws RestClientException {
        Object localVarPostBody = body;
        
        // verify the required parameter 'attachmentId' is set
        if (attachmentId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'attachmentId' when calling uploadOfferAttachmentUsingPUT");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("attachmentId", attachmentId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/pdf", "image/jpeg", "image/png"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<OfferAttachment> localReturnType = new ParameterizedTypeReference<OfferAttachment>() {};
        return apiClient.invokeAPI("/sale/offer-attachments/{attachmentId}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Upload an offer image
     * Upload image to our servers. You can choose from two upload options:   * \\- provide a link and we will download an image for you   * \\- send an image as binary data  **Important!** Remember to use dedicated domain for upload, i.e.   * \\- https://upload.allegro.pl for Production   * \\- https://upload.allegro.pl.allegrosandbox.pl for Sandbox  Read more about the rules for photos in an offer&#39;s gallery and description: &lt;a href&#x3D;\&quot;https://help.allegro.com/pl/sell/a/zasady-dla-zdjec-w-galerii-i-w-opisie-8dvWz3eo4T5?marketplaceId&#x3D;allegro-pl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;https://help.allegro.com/en/sell/a/rules-for-images-in-the-gallery-and-in-descriptions-8dvWB8Y2PIq\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Image uploaded correctly
     * <p><b>400</b> - Syntactically incorrect request
     * <p><b>401</b> - Invalid or missing bearer token
     * <p><b>403</b> - Authorization problem
     * <p><b>413</b> - Image is too big
     * <p><b>415</b> - Unsupported media type
     * <p><b>422</b> - Unprocessable entity (problem with image server)
     * @param offerImageLinkUploadRequest  (required)
     * @return OfferImageUploadResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public OfferImageUploadResponse uploadOfferImageUsingPOST(OfferImageLinkUploadRequest offerImageLinkUploadRequest) throws RestClientException {
        return uploadOfferImageUsingPOSTWithHttpInfo(offerImageLinkUploadRequest).getBody();
    }

    /**
     * Upload an offer image
     * Upload image to our servers. You can choose from two upload options:   * \\- provide a link and we will download an image for you   * \\- send an image as binary data  **Important!** Remember to use dedicated domain for upload, i.e.   * \\- https://upload.allegro.pl for Production   * \\- https://upload.allegro.pl.allegrosandbox.pl for Sandbox  Read more about the rules for photos in an offer&#39;s gallery and description: &lt;a href&#x3D;\&quot;https://help.allegro.com/pl/sell/a/zasady-dla-zdjec-w-galerii-i-w-opisie-8dvWz3eo4T5?marketplaceId&#x3D;allegro-pl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;https://help.allegro.com/en/sell/a/rules-for-images-in-the-gallery-and-in-descriptions-8dvWB8Y2PIq\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Image uploaded correctly
     * <p><b>400</b> - Syntactically incorrect request
     * <p><b>401</b> - Invalid or missing bearer token
     * <p><b>403</b> - Authorization problem
     * <p><b>413</b> - Image is too big
     * <p><b>415</b> - Unsupported media type
     * <p><b>422</b> - Unprocessable entity (problem with image server)
     * @param offerImageLinkUploadRequest  (required)
     * @return ResponseEntity&lt;OfferImageUploadResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<OfferImageUploadResponse> uploadOfferImageUsingPOSTWithHttpInfo(OfferImageLinkUploadRequest offerImageLinkUploadRequest) throws RestClientException {
        Object localVarPostBody = offerImageLinkUploadRequest;
        
        // verify the required parameter 'offerImageLinkUploadRequest' is set
        if (offerImageLinkUploadRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerImageLinkUploadRequest' when calling uploadOfferImageUsingPOST");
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
            "application/vnd.allegro.public.v1+json", "image/jpeg", "image/png", "image/webp"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<OfferImageUploadResponse> localReturnType = new ParameterizedTypeReference<OfferImageUploadResponse>() {};
        return apiClient.invokeAPI("/sale/images", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
