package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.AuthError;
import com.hummerce.modules.allegroApi.model.AvailablePromotionPackages;
import com.hummerce.modules.allegroApi.model.ChangePrice;
import com.hummerce.modules.allegroApi.model.ChangePriceWithoutOutput;
import com.hummerce.modules.allegroApi.model.CreateProductOffers422Response;
import com.hummerce.modules.allegroApi.model.EditProductOffers422Response;
import com.hummerce.modules.allegroApi.model.ErrorsHolder;
import com.hummerce.modules.allegroApi.model.GeneralReport;
import com.hummerce.modules.allegroApi.model.OfferPromoOptions;
import com.hummerce.modules.allegroApi.model.OfferPromoOptionsForSeller;
import com.hummerce.modules.allegroApi.model.PromoGeneralReport;
import com.hummerce.modules.allegroApi.model.PromoModificationReport;
import com.hummerce.modules.allegroApi.model.PromoOptionsCommand;
import com.hummerce.modules.allegroApi.model.PromoOptionsModifications;
import com.hummerce.modules.allegroApi.model.PublicationChangeCommandDto;
import com.hummerce.modules.allegroApi.model.SaleProductOfferPatchRequestV1;
import com.hummerce.modules.allegroApi.model.SaleProductOfferRequestV1;
import com.hummerce.modules.allegroApi.model.SaleProductOfferResponseV1;
import com.hummerce.modules.allegroApi.model.SaleProductOfferStatusResponse;
import com.hummerce.modules.allegroApi.model.TaskReport;
import com.hummerce.modules.allegroApi.model.UnfilledParametersResponse;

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
public class OfferManagementApi {
    private ApiClient apiClient;

    public OfferManagementApi() {
        this(new ApiClient());
    }

    public OfferManagementApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Batch offer publish / unpublish
     * Use this resource to modify multiple offers publication at once. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#publikacja-oferty\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#offer-publication\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to 250 000 offer changes per hour or 9000 offer changes per minute.
     * <p><b>201</b> - Command was registered
     * <p><b>400</b> - Semantically incorrect request or provided conditions not correct
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>409</b> - Command id was already used
     * <p><b>422</b> - Unprocessable Entity
     * @param commandId Command identifier. (required)
     * @param publicationChangeCommandDto publicationChangeCommandDto (required)
     * @return GeneralReport
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public GeneralReport changePublicationStatusUsingPUT(String commandId, PublicationChangeCommandDto publicationChangeCommandDto) throws RestClientException {
        return changePublicationStatusUsingPUTWithHttpInfo(commandId, publicationChangeCommandDto).getBody();
    }

    /**
     * Batch offer publish / unpublish
     * Use this resource to modify multiple offers publication at once. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#publikacja-oferty\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#offer-publication\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to 250 000 offer changes per hour or 9000 offer changes per minute.
     * <p><b>201</b> - Command was registered
     * <p><b>400</b> - Semantically incorrect request or provided conditions not correct
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * <p><b>409</b> - Command id was already used
     * <p><b>422</b> - Unprocessable Entity
     * @param commandId Command identifier. (required)
     * @param publicationChangeCommandDto publicationChangeCommandDto (required)
     * @return ResponseEntity&lt;GeneralReport&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<GeneralReport> changePublicationStatusUsingPUTWithHttpInfo(String commandId, PublicationChangeCommandDto publicationChangeCommandDto) throws RestClientException {
        Object localVarPostBody = publicationChangeCommandDto;
        
        // verify the required parameter 'commandId' is set
        if (commandId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'commandId' when calling changePublicationStatusUsingPUT");
        }
        
        // verify the required parameter 'publicationChangeCommandDto' is set
        if (publicationChangeCommandDto == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'publicationChangeCommandDto' when calling changePublicationStatusUsingPUT");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("commandId", commandId);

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

        ParameterizedTypeReference<GeneralReport> localReturnType = new ParameterizedTypeReference<GeneralReport>() {};
        return apiClient.invokeAPI("/sale/offer-publication-commands/{commandId}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Modify the Buy Now price in an offer
     * Use this resource to change the Buy Now price in a single offer. Read more: &lt;a href&#x3D;\&quot;../../news/mozliwosc-zmiany-ceny-kup-teraz-2YzrKRrr3Sl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/possibility-to-change-the-buy-it-now-price-q018mq8D2hW\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - The command was created successfully and is queued for processing.
     * <p><b>0</b> - An immediate error response is returned whether the command input data is not valid or there is an internal problem with our systems.
     * @param offerId The offer identifier. (required)
     * @param commandId The unique command id generated by you. (required)
     * @param changePriceWithoutOutput  (required)
     * @return ChangePrice
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ChangePrice createChangePriceCommandUsingPUT(String offerId, String commandId, ChangePriceWithoutOutput changePriceWithoutOutput) throws RestClientException {
        return createChangePriceCommandUsingPUTWithHttpInfo(offerId, commandId, changePriceWithoutOutput).getBody();
    }

    /**
     * Modify the Buy Now price in an offer
     * Use this resource to change the Buy Now price in a single offer. Read more: &lt;a href&#x3D;\&quot;../../news/mozliwosc-zmiany-ceny-kup-teraz-2YzrKRrr3Sl\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/possibility-to-change-the-buy-it-now-price-q018mq8D2hW\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - The command was created successfully and is queued for processing.
     * <p><b>0</b> - An immediate error response is returned whether the command input data is not valid or there is an internal problem with our systems.
     * @param offerId The offer identifier. (required)
     * @param commandId The unique command id generated by you. (required)
     * @param changePriceWithoutOutput  (required)
     * @return ResponseEntity&lt;ChangePrice&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<ChangePrice> createChangePriceCommandUsingPUTWithHttpInfo(String offerId, String commandId, ChangePriceWithoutOutput changePriceWithoutOutput) throws RestClientException {
        Object localVarPostBody = changePriceWithoutOutput;
        
        // verify the required parameter 'offerId' is set
        if (offerId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerId' when calling createChangePriceCommandUsingPUT");
        }
        
        // verify the required parameter 'commandId' is set
        if (commandId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'commandId' when calling createChangePriceCommandUsingPUT");
        }
        
        // verify the required parameter 'changePriceWithoutOutput' is set
        if (changePriceWithoutOutput == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'changePriceWithoutOutput' when calling createChangePriceCommandUsingPUT");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("offerId", offerId);
        uriVariables.put("commandId", commandId);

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

        ParameterizedTypeReference<ChangePrice> localReturnType = new ParameterizedTypeReference<ChangePrice>() {};
        return apiClient.invokeAPI("/offers/{offerId}/change-price-commands/{commandId}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Create offer based on product
     * Use this resource to create offer based on product. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#jak-wystawic-oferte-z-produktem-za-pomoca-zasobu-sale-product-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#how-to-list-an-offer-with-a-product-via-sale-product-offers-resource\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. Note that requests may be limited.
     * <p><b>201</b> - Offer created successfully.
     * <p><b>202</b> - The product-offer creation request has been accepted for processing, but the processing has not been completed.
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden - not allowed to access.
     * <p><b>422</b> - Unprocessable Entity
     * @param saleProductOfferRequestV1  (required)
     * @param acceptLanguage Expected language of messages. (optional)
     * @return SaleProductOfferResponseV1
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public SaleProductOfferResponseV1 createProductOffers(SaleProductOfferRequestV1 saleProductOfferRequestV1, String acceptLanguage) throws RestClientException {
        return createProductOffersWithHttpInfo(saleProductOfferRequestV1, acceptLanguage).getBody();
    }

    /**
     * Create offer based on product
     * Use this resource to create offer based on product. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#jak-wystawic-oferte-z-produktem-za-pomoca-zasobu-sale-product-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#how-to-list-an-offer-with-a-product-via-sale-product-offers-resource\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. Note that requests may be limited.
     * <p><b>201</b> - Offer created successfully.
     * <p><b>202</b> - The product-offer creation request has been accepted for processing, but the processing has not been completed.
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden - not allowed to access.
     * <p><b>422</b> - Unprocessable Entity
     * @param saleProductOfferRequestV1  (required)
     * @param acceptLanguage Expected language of messages. (optional)
     * @return ResponseEntity&lt;SaleProductOfferResponseV1&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<SaleProductOfferResponseV1> createProductOffersWithHttpInfo(SaleProductOfferRequestV1 saleProductOfferRequestV1, String acceptLanguage) throws RestClientException {
        Object localVarPostBody = saleProductOfferRequestV1;
        
        // verify the required parameter 'saleProductOfferRequestV1' is set
        if (saleProductOfferRequestV1 == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'saleProductOfferRequestV1' when calling createProductOffers");
        }
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        if (acceptLanguage != null)
        localVarHeaderParams.add("Accept-Language", apiClient.parameterToString(acceptLanguage));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/vnd.allegro.public.v1+json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<SaleProductOfferResponseV1> localReturnType = new ParameterizedTypeReference<SaleProductOfferResponseV1>() {};
        return apiClient.invokeAPI("/sale/product-offers", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Delete a draft offer
     * Use this resource to delete a draft offer. Read more: &lt;a href&#x3D;\&quot;../../news/nowy-zasob-do-usuwania-draftow-ofert-aMDnGka2RuL\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resource-draft-delete-yPy9lq6myh0\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>204</b> - No content
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param offerId Offer identifier. (required)
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public void deleteOfferUsingDELETE(String offerId) throws RestClientException {
        deleteOfferUsingDELETEWithHttpInfo(offerId);
    }

    /**
     * Delete a draft offer
     * Use this resource to delete a draft offer. Read more: &lt;a href&#x3D;\&quot;../../news/nowy-zasob-do-usuwania-draftow-ofert-aMDnGka2RuL\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resource-draft-delete-yPy9lq6myh0\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>204</b> - No content
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param offerId Offer identifier. (required)
     * @return ResponseEntity&lt;Void&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Void> deleteOfferUsingDELETEWithHttpInfo(String offerId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'offerId' is set
        if (offerId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerId' when calling deleteOfferUsingDELETE");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("offerId", offerId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = {  };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<Void> localReturnType = new ParameterizedTypeReference<Void>() {};
        return apiClient.invokeAPI("/sale/offers/{offerId}", HttpMethod.DELETE, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Edit an offer
     * Use this resource to edit offer. This resource allows you to edit each field independently, so use it if you want to change only, for example, the price or the quantity in an offer. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#edycja-pojedynczej-oferty\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#editing-single-offer\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. Note that requests may be limited.
     * <p><b>200</b> - Offer edited successfully.
     * <p><b>202</b> - The request to edit product-offer has been accepted for processing, but the processing has not been completed.
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden - not allowed to access.
     * <p><b>404</b> - Not Found. Offer not found.
     * <p><b>409</b> - Conflict. The current state of the offer does not allow to perform the request (e.g. The previous edition of the offer is still being processed).
     * <p><b>422</b> - Unprocessable Entity
     * @param offerId The offer identifier. (required)
     * @param saleProductOfferPatchRequestV1  (required)
     * @param acceptLanguage Expected language of messages. (optional)
     * @return SaleProductOfferResponseV1
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public SaleProductOfferResponseV1 editProductOffers(String offerId, SaleProductOfferPatchRequestV1 saleProductOfferPatchRequestV1, String acceptLanguage) throws RestClientException {
        return editProductOffersWithHttpInfo(offerId, saleProductOfferPatchRequestV1, acceptLanguage).getBody();
    }

    /**
     * Edit an offer
     * Use this resource to edit offer. This resource allows you to edit each field independently, so use it if you want to change only, for example, the price or the quantity in an offer. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#edycja-pojedynczej-oferty\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#editing-single-offer\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. Note that requests may be limited.
     * <p><b>200</b> - Offer edited successfully.
     * <p><b>202</b> - The request to edit product-offer has been accepted for processing, but the processing has not been completed.
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden - not allowed to access.
     * <p><b>404</b> - Not Found. Offer not found.
     * <p><b>409</b> - Conflict. The current state of the offer does not allow to perform the request (e.g. The previous edition of the offer is still being processed).
     * <p><b>422</b> - Unprocessable Entity
     * @param offerId The offer identifier. (required)
     * @param saleProductOfferPatchRequestV1  (required)
     * @param acceptLanguage Expected language of messages. (optional)
     * @return ResponseEntity&lt;SaleProductOfferResponseV1&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<SaleProductOfferResponseV1> editProductOffersWithHttpInfo(String offerId, SaleProductOfferPatchRequestV1 saleProductOfferPatchRequestV1, String acceptLanguage) throws RestClientException {
        Object localVarPostBody = saleProductOfferPatchRequestV1;
        
        // verify the required parameter 'offerId' is set
        if (offerId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerId' when calling editProductOffers");
        }
        
        // verify the required parameter 'saleProductOfferPatchRequestV1' is set
        if (saleProductOfferPatchRequestV1 == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'saleProductOfferPatchRequestV1' when calling editProductOffers");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("offerId", offerId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        if (acceptLanguage != null)
        localVarHeaderParams.add("Accept-Language", apiClient.parameterToString(acceptLanguage));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/vnd.allegro.public.v1+json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<SaleProductOfferResponseV1> localReturnType = new ParameterizedTypeReference<SaleProductOfferResponseV1>() {};
        return apiClient.invokeAPI("/sale/product-offers/{offerId}", HttpMethod.PATCH, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get all available offer promotion packages
     * Use this resource to retrieve all available offer promotion packages. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-dostepne-opcje-promowania\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-available-promo-options\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Offer promotion packages returned successfully.
     * <p><b>401</b> - Unauthorized
     * @return AvailablePromotionPackages
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public AvailablePromotionPackages getAvailableOfferPromotionPackages() throws RestClientException {
        return getAvailableOfferPromotionPackagesWithHttpInfo().getBody();
    }

    /**
     * Get all available offer promotion packages
     * Use this resource to retrieve all available offer promotion packages. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-dostepne-opcje-promowania\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-available-promo-options\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Offer promotion packages returned successfully.
     * <p><b>401</b> - Unauthorized
     * @return ResponseEntity&lt;AvailablePromotionPackages&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<AvailablePromotionPackages> getAvailableOfferPromotionPackagesWithHttpInfo() throws RestClientException {
        Object localVarPostBody = null;
        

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

        String[] localVarAuthNames = new String[] { "bearer-token-for-user", "bearer-token-for-application" };

        ParameterizedTypeReference<AvailablePromotionPackages> localReturnType = new ParameterizedTypeReference<AvailablePromotionPackages>() {};
        return apiClient.invokeAPI("/sale/offer-promotion-packages", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get offer promotion packages
     * Use this resource to get promotion packages assigned to an offer. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-opcje-promowania-przypisane-do-oferty\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-promo-options-assigned-to-an-offer\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Offer promotion packages returned successfully
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Offer does not belong to seller.
     * @param offerId Offer identifier. (required)
     * @return OfferPromoOptions
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public OfferPromoOptions getOfferPromoOptionsUsingGET(String offerId) throws RestClientException {
        return getOfferPromoOptionsUsingGETWithHttpInfo(offerId).getBody();
    }

    /**
     * Get offer promotion packages
     * Use this resource to get promotion packages assigned to an offer. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-opcje-promowania-przypisane-do-oferty\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-promo-options-assigned-to-an-offer\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Offer promotion packages returned successfully
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Offer does not belong to seller.
     * @param offerId Offer identifier. (required)
     * @return ResponseEntity&lt;OfferPromoOptions&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<OfferPromoOptions> getOfferPromoOptionsUsingGETWithHttpInfo(String offerId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'offerId' is set
        if (offerId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerId' when calling getOfferPromoOptionsUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("offerId", offerId);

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

        ParameterizedTypeReference<OfferPromoOptions> localReturnType = new ParameterizedTypeReference<OfferPromoOptions>() {};
        return apiClient.invokeAPI("/sale/offers/{offerId}/promo-options", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get offers with missing parameters
     * Use this resource to get information about required parameters or parameters scheduled to become required that are not filled in offers. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-sprawdzic-nieuzupelnione-parametry-w-ofertach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-check-unfilled-parameters-in-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Unfilled offer parameters were returned successfully.
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * @param offerId List of offer ids. If empty all offers with unfilled parameters will be returned. (optional)
     * @param parameterType Filter by parameter type. (optional)
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @param limit The limit of elements in the response. (optional, default to 100)
     * @return UnfilledParametersResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public UnfilledParametersResponse getOffersUnfilledParametersUsingGET1(List<String> offerId, String parameterType, Integer offset, Integer limit) throws RestClientException {
        return getOffersUnfilledParametersUsingGET1WithHttpInfo(offerId, parameterType, offset, limit).getBody();
    }

    /**
     * Get offers with missing parameters
     * Use this resource to get information about required parameters or parameters scheduled to become required that are not filled in offers. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-sprawdzic-nieuzupelnione-parametry-w-ofertach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-check-unfilled-parameters-in-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Unfilled offer parameters were returned successfully.
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * @param offerId List of offer ids. If empty all offers with unfilled parameters will be returned. (optional)
     * @param parameterType Filter by parameter type. (optional)
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @param limit The limit of elements in the response. (optional, default to 100)
     * @return ResponseEntity&lt;UnfilledParametersResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<UnfilledParametersResponse> getOffersUnfilledParametersUsingGET1WithHttpInfo(List<String> offerId, String parameterType, Integer offset, Integer limit) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(ApiClient.CollectionFormat.valueOf("multi".toUpperCase(Locale.ROOT)), "offer.id", offerId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "parameterType", parameterType));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<UnfilledParametersResponse> localReturnType = new ParameterizedTypeReference<UnfilledParametersResponse>() {};
        return apiClient.invokeAPI("/sale/offers/unfilled-parameters", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Check the processing status of a POST or PATCH request
     * The URI for the resource given by Location header of POST /sale/product-offers and PATCH /sale/product-offers/{offerId}. Use this resource to check processing status of a POST or PATCH request. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#publikacja-oferty-w-asynchronicznym-api\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#offer-publication-in-asynchronous-api\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>202</b> - The request processing has not been completed.
     * <p><b>303</b> - The processing of product-offer has been completed. The Location header provide information about the location of processed resource.
     * <p><b>400</b> - Syntactically incorrect request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param offerId Offer identifier. (required)
     * @param operationId Operation identifier provided in location header of POST or PATCH request. (required)
     * @param acceptLanguage Expected language of messages. (optional)
     * @return SaleProductOfferStatusResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public SaleProductOfferStatusResponse getProductOfferProcessingStatus(String offerId, String operationId, String acceptLanguage) throws RestClientException {
        return getProductOfferProcessingStatusWithHttpInfo(offerId, operationId, acceptLanguage).getBody();
    }

    /**
     * Check the processing status of a POST or PATCH request
     * The URI for the resource given by Location header of POST /sale/product-offers and PATCH /sale/product-offers/{offerId}. Use this resource to check processing status of a POST or PATCH request. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#publikacja-oferty-w-asynchronicznym-api\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#offer-publication-in-asynchronous-api\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>202</b> - The request processing has not been completed.
     * <p><b>303</b> - The processing of product-offer has been completed. The Location header provide information about the location of processed resource.
     * <p><b>400</b> - Syntactically incorrect request
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not Found
     * @param offerId Offer identifier. (required)
     * @param operationId Operation identifier provided in location header of POST or PATCH request. (required)
     * @param acceptLanguage Expected language of messages. (optional)
     * @return ResponseEntity&lt;SaleProductOfferStatusResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<SaleProductOfferStatusResponse> getProductOfferProcessingStatusWithHttpInfo(String offerId, String operationId, String acceptLanguage) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'offerId' is set
        if (offerId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerId' when calling getProductOfferProcessingStatus");
        }
        
        // verify the required parameter 'operationId' is set
        if (operationId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'operationId' when calling getProductOfferProcessingStatus");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("offerId", offerId);
        uriVariables.put("operationId", operationId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        if (acceptLanguage != null)
        localVarHeaderParams.add("Accept-Language", apiClient.parameterToString(acceptLanguage));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<SaleProductOfferStatusResponse> localReturnType = new ParameterizedTypeReference<SaleProductOfferStatusResponse>() {};
        return apiClient.invokeAPI("/sale/product-offers/{offerId}/operations/{operationId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Modification command detailed result
     * Use this resource to retrieve the result of an offer modification command. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-sprawdzic-szczegolowy-raport-zadania\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-check-a-detailed-report-of-your-task\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Report successfully returned.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Batch modification command does not belong to seller.
     * <p><b>404</b> - Batch modification command does not exist.
     * @param commandId Command identifier. (required)
     * @param limit The limit of returned items. (optional, default to 100)
     * @param offset The offset of returned items. (optional, default to 0)
     * @return PromoModificationReport
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public PromoModificationReport getPromoModificationCommandDetailedResultUsingGET(String commandId, Integer limit, Integer offset) throws RestClientException {
        return getPromoModificationCommandDetailedResultUsingGETWithHttpInfo(commandId, limit, offset).getBody();
    }

    /**
     * Modification command detailed result
     * Use this resource to retrieve the result of an offer modification command. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-sprawdzic-szczegolowy-raport-zadania\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-check-a-detailed-report-of-your-task\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Report successfully returned.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Batch modification command does not belong to seller.
     * <p><b>404</b> - Batch modification command does not exist.
     * @param commandId Command identifier. (required)
     * @param limit The limit of returned items. (optional, default to 100)
     * @param offset The offset of returned items. (optional, default to 0)
     * @return ResponseEntity&lt;PromoModificationReport&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<PromoModificationReport> getPromoModificationCommandDetailedResultUsingGETWithHttpInfo(String commandId, Integer limit, Integer offset) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'commandId' is set
        if (commandId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'commandId' when calling getPromoModificationCommandDetailedResultUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("commandId", commandId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<PromoModificationReport> localReturnType = new ParameterizedTypeReference<PromoModificationReport>() {};
        return apiClient.invokeAPI("/sale/offers/promo-options-commands/{commandId}/tasks", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Modification command summary
     * Use this resource to find out how many offers were edited within one {commandId}. You will receive a summary with a number of successfully edited offers and errors. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-dodac-lub-edytowac-opcje-promowania-na-wielu-ofertach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-add-or-change-promo-options-in-multiple-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Summary successfully returned.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Batch modification command does not belong to seller.
     * <p><b>404</b> - Batch modification command does not exist.
     * @param commandId Command identifier. (required)
     * @return PromoGeneralReport
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public PromoGeneralReport getPromoModificationCommandResultUsingGET(String commandId) throws RestClientException {
        return getPromoModificationCommandResultUsingGETWithHttpInfo(commandId).getBody();
    }

    /**
     * Modification command summary
     * Use this resource to find out how many offers were edited within one {commandId}. You will receive a summary with a number of successfully edited offers and errors. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-dodac-lub-edytowac-opcje-promowania-na-wielu-ofertach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-add-or-change-promo-options-in-multiple-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Summary successfully returned.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Batch modification command does not belong to seller.
     * <p><b>404</b> - Batch modification command does not exist.
     * @param commandId Command identifier. (required)
     * @return ResponseEntity&lt;PromoGeneralReport&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<PromoGeneralReport> getPromoModificationCommandResultUsingGETWithHttpInfo(String commandId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'commandId' is set
        if (commandId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'commandId' when calling getPromoModificationCommandResultUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("commandId", commandId);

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

        ParameterizedTypeReference<PromoGeneralReport> localReturnType = new ParameterizedTypeReference<PromoGeneralReport>() {};
        return apiClient.invokeAPI("/sale/offers/promo-options-commands/{commandId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get promo options for seller&#39;s offers
     * Use this resource to retrieve promo options for seller offers. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-opcje-promowania-dla-wielu-ofert\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-available-promo-options-for-multiple-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Promo options for seller offers successfully returned.
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized
     * @param limit Limit of promo options per page. (optional, default to 5000)
     * @param offset Distance between the beginning of the document and the point from which promo options are returned. (optional, default to 0)
     * @return OfferPromoOptionsForSeller
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public OfferPromoOptionsForSeller getPromoOptionsForSellerOffersUsingGET(Integer limit, Long offset) throws RestClientException {
        return getPromoOptionsForSellerOffersUsingGETWithHttpInfo(limit, offset).getBody();
    }

    /**
     * Get promo options for seller&#39;s offers
     * Use this resource to retrieve promo options for seller offers. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-pobrac-opcje-promowania-dla-wielu-ofert\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-retrieve-available-promo-options-for-multiple-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Promo options for seller offers successfully returned.
     * <p><b>400</b> - Bad request
     * <p><b>401</b> - Unauthorized
     * @param limit Limit of promo options per page. (optional, default to 5000)
     * @param offset Distance between the beginning of the document and the point from which promo options are returned. (optional, default to 0)
     * @return ResponseEntity&lt;OfferPromoOptionsForSeller&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<OfferPromoOptionsForSeller> getPromoOptionsForSellerOffersUsingGETWithHttpInfo(Integer limit, Long offset) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<OfferPromoOptionsForSeller> localReturnType = new ParameterizedTypeReference<OfferPromoOptionsForSeller>() {};
        return apiClient.invokeAPI("/sale/offers/promo-options", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Publish command summary
     * Use this resource to retrieve information about the offer listing statuses. You will receive a summary with a number of correctly listed offers and errors. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#zestawienie-zadan\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#task-list\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.
     * <p><b>200</b> - Report was generated and successfully returned
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Command not found
     * @param commandId Command identifier. (required)
     * @return GeneralReport
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public GeneralReport getPublicationReportUsingGET(String commandId) throws RestClientException {
        return getPublicationReportUsingGETWithHttpInfo(commandId).getBody();
    }

    /**
     * Publish command summary
     * Use this resource to retrieve information about the offer listing statuses. You will receive a summary with a number of correctly listed offers and errors. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#zestawienie-zadan\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#task-list\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.
     * <p><b>200</b> - Report was generated and successfully returned
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Command not found
     * @param commandId Command identifier. (required)
     * @return ResponseEntity&lt;GeneralReport&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<GeneralReport> getPublicationReportUsingGETWithHttpInfo(String commandId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'commandId' is set
        if (commandId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'commandId' when calling getPublicationReportUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("commandId", commandId);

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

        ParameterizedTypeReference<GeneralReport> localReturnType = new ParameterizedTypeReference<GeneralReport>() {};
        return apiClient.invokeAPI("/sale/offer-publication-commands/{commandId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Publish command detailed report
     * Use this resource to retrieve information about the offer statuses on the site (Defaults: limit &#x3D; 100, offset &#x3D; 0). Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#asynchroniczne-procesowanie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#asynchronous-processing\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.
     * <p><b>200</b> - Task status successfully returned
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Command not found
     * <p><b>422</b> - Unprocessable Entity
     * @param commandId Command identifier. (required)
     * @param limit The limit of elements in the response. (optional, default to 100)
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @return TaskReport
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public TaskReport getPublicationTasksUsingGET(String commandId, Integer limit, Integer offset) throws RestClientException {
        return getPublicationTasksUsingGETWithHttpInfo(commandId, limit, offset).getBody();
    }

    /**
     * Publish command detailed report
     * Use this resource to retrieve information about the offer statuses on the site (Defaults: limit &#x3D; 100, offset &#x3D; 0). Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-jednym-requestem-wystawic-oferte-powiazana-z-produktem-D7Kj9gw4xFA#asynchroniczne-procesowanie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/list-offer-assigned-product-one-request-D7Kj9M71Bu6#asynchronous-processing\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is rate limited to retrieving information about 270 000 offer changes per minute.
     * <p><b>200</b> - Task status successfully returned
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Command not found
     * <p><b>422</b> - Unprocessable Entity
     * @param commandId Command identifier. (required)
     * @param limit The limit of elements in the response. (optional, default to 100)
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @return ResponseEntity&lt;TaskReport&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<TaskReport> getPublicationTasksUsingGETWithHttpInfo(String commandId, Integer limit, Integer offset) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'commandId' is set
        if (commandId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'commandId' when calling getPublicationTasksUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("commandId", commandId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<TaskReport> localReturnType = new ParameterizedTypeReference<TaskReport>() {};
        return apiClient.invokeAPI("/sale/offer-publication-commands/{commandId}/tasks", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Modify offer promotion packages
     * Use this resource to modify offer promotion packages. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-dodac-lub-zmienic-opcje-promowania-w-pojedynczej-ofercie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-add-or-change-promo-options-in-a-single-offer\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Offer promotion packages modified successfully.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Offer does not belong to seller.
     * <p><b>422</b> - Offer does not exist or unsupported package name or unsupported change type.
     * @param offerId Offer identifier. (required)
     * @param promoOptionsModifications request (required)
     * @return OfferPromoOptions
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public OfferPromoOptions modifyOfferPromoOptionsUsingPOST(String offerId, PromoOptionsModifications promoOptionsModifications) throws RestClientException {
        return modifyOfferPromoOptionsUsingPOSTWithHttpInfo(offerId, promoOptionsModifications).getBody();
    }

    /**
     * Modify offer promotion packages
     * Use this resource to modify offer promotion packages. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-dodac-lub-zmienic-opcje-promowania-w-pojedynczej-ofercie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-add-or-change-promo-options-in-a-single-offer\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Offer promotion packages modified successfully.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Offer does not belong to seller.
     * <p><b>422</b> - Offer does not exist or unsupported package name or unsupported change type.
     * @param offerId Offer identifier. (required)
     * @param promoOptionsModifications request (required)
     * @return ResponseEntity&lt;OfferPromoOptions&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<OfferPromoOptions> modifyOfferPromoOptionsUsingPOSTWithHttpInfo(String offerId, PromoOptionsModifications promoOptionsModifications) throws RestClientException {
        Object localVarPostBody = promoOptionsModifications;
        
        // verify the required parameter 'offerId' is set
        if (offerId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerId' when calling modifyOfferPromoOptionsUsingPOST");
        }
        
        // verify the required parameter 'promoOptionsModifications' is set
        if (promoOptionsModifications == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'promoOptionsModifications' when calling modifyOfferPromoOptionsUsingPOST");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("offerId", offerId);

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

        ParameterizedTypeReference<OfferPromoOptions> localReturnType = new ParameterizedTypeReference<OfferPromoOptions>() {};
        return apiClient.invokeAPI("/sale/offers/{offerId}/promo-options-modification", HttpMethod.POST, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Batch offer promotion package modification
     * Use this resource to modify promotion packages on multiple offers at once. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-dodac-lub-edytowac-opcje-promowania-na-wielu-ofertach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-add-or-change-promo-options-in-multiple-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Command was registered
     * <p><b>401</b> - Unauthorized
     * <p><b>409</b> - Command id already in use.
     * <p><b>422</b> - Size of batch should be between 1 and 1000 offers or unsupported modification time.
     * @param commandId Command identifier. Must be a UUID. (required)
     * @param promoOptionsCommand Promo packages modification command request. (required)
     * @return PromoGeneralReport
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public PromoGeneralReport promoModificationCommandUsingPUT(String commandId, PromoOptionsCommand promoOptionsCommand) throws RestClientException {
        return promoModificationCommandUsingPUTWithHttpInfo(commandId, promoOptionsCommand).getBody();
    }

    /**
     * Batch offer promotion package modification
     * Use this resource to modify promotion packages on multiple offers at once. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-ofertami-7GzB2L37ase#jak-dodac-lub-edytowac-opcje-promowania-na-wielu-ofertach\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-process-list-of-offers-m09BKA5v8H3#how-to-add-or-change-promo-options-in-multiple-offers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Command was registered
     * <p><b>401</b> - Unauthorized
     * <p><b>409</b> - Command id already in use.
     * <p><b>422</b> - Size of batch should be between 1 and 1000 offers or unsupported modification time.
     * @param commandId Command identifier. Must be a UUID. (required)
     * @param promoOptionsCommand Promo packages modification command request. (required)
     * @return ResponseEntity&lt;PromoGeneralReport&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<PromoGeneralReport> promoModificationCommandUsingPUTWithHttpInfo(String commandId, PromoOptionsCommand promoOptionsCommand) throws RestClientException {
        Object localVarPostBody = promoOptionsCommand;
        
        // verify the required parameter 'commandId' is set
        if (commandId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'commandId' when calling promoModificationCommandUsingPUT");
        }
        
        // verify the required parameter 'promoOptionsCommand' is set
        if (promoOptionsCommand == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'promoOptionsCommand' when calling promoModificationCommandUsingPUT");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("commandId", commandId);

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

        ParameterizedTypeReference<PromoGeneralReport> localReturnType = new ParameterizedTypeReference<PromoGeneralReport>() {};
        return apiClient.invokeAPI("/sale/offers/promo-options-commands/{commandId}", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
