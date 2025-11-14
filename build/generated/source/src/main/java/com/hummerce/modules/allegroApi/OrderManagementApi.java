package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.AllegroCarrier;
import com.hummerce.modules.allegroApi.model.AllegroPickupDropOffPointsResponse;
import com.hummerce.modules.allegroApi.model.AuthError;
import com.hummerce.modules.allegroApi.model.CarrierParcelTrackingResponse;
import com.hummerce.modules.allegroApi.model.CheckFormsNewOrderInvoice;
import com.hummerce.modules.allegroApi.model.CheckFormsNewOrderInvoiceId;
import com.hummerce.modules.allegroApi.model.CheckoutForm;
import com.hummerce.modules.allegroApi.model.CheckoutFormAddWaybillCreated;
import com.hummerce.modules.allegroApi.model.CheckoutFormAddWaybillRequest;
import com.hummerce.modules.allegroApi.model.CheckoutFormFulfillment;
import com.hummerce.modules.allegroApi.model.CheckoutFormOrderWaybillResponse;
import com.hummerce.modules.allegroApi.model.CheckoutForms;
import com.hummerce.modules.allegroApi.model.CheckoutFormsOrderInvoices;
import com.hummerce.modules.allegroApi.model.ErrorsHolder;
import java.io.File;
import java.time.OffsetDateTime;
import com.hummerce.modules.allegroApi.model.OrderEventStats;
import com.hummerce.modules.allegroApi.model.OrderEventsList;
import com.hummerce.modules.allegroApi.model.OrdersShippingCarriersResponse;
import java.util.UUID;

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
public class OrderManagementApi {
    private ApiClient apiClient;

    public OrderManagementApi() {
        this(new ApiClient());
    }

    public OrderManagementApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Post new invoice
     * Use to add new invoice metadata. Before you send an invoice file, you need to initialize the invoice instance with the required parameters. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-dodac-fakture-do-zamowienia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#add-an-invoice-to-the-order\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Invoice created successfully
     * <p><b>403</b> - You do not have permission to access this order
     * <p><b>404</b> - Order with given id does not exist
     * <p><b>409</b> - Order with given id already has seller invoice
     * <p><b>422</b> - Some of the provided data is invalid or order does not allow an invoice or order&#39;s payment is rejected or previously uploaded file is still in scanning.
     * <p><b>429</b> - You&#39;re trying to add another metadata too fast. Upload a file to previously added metadata or wait a few seconds before adding next metadata.
     * @param id Order identifier. (required)
     * @param checkFormsNewOrderInvoice request (required)
     * @return CheckFormsNewOrderInvoiceId
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public CheckFormsNewOrderInvoiceId addOrderInvoicesMetadata(String id, CheckFormsNewOrderInvoice checkFormsNewOrderInvoice) throws RestClientException {
        return addOrderInvoicesMetadataWithHttpInfo(id, checkFormsNewOrderInvoice).getBody();
    }

    /**
     * Post new invoice
     * Use to add new invoice metadata. Before you send an invoice file, you need to initialize the invoice instance with the required parameters. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-dodac-fakture-do-zamowienia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#add-an-invoice-to-the-order\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - Invoice created successfully
     * <p><b>403</b> - You do not have permission to access this order
     * <p><b>404</b> - Order with given id does not exist
     * <p><b>409</b> - Order with given id already has seller invoice
     * <p><b>422</b> - Some of the provided data is invalid or order does not allow an invoice or order&#39;s payment is rejected or previously uploaded file is still in scanning.
     * <p><b>429</b> - You&#39;re trying to add another metadata too fast. Upload a file to previously added metadata or wait a few seconds before adding next metadata.
     * @param id Order identifier. (required)
     * @param checkFormsNewOrderInvoice request (required)
     * @return ResponseEntity&lt;CheckFormsNewOrderInvoiceId&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<CheckFormsNewOrderInvoiceId> addOrderInvoicesMetadataWithHttpInfo(String id, CheckFormsNewOrderInvoice checkFormsNewOrderInvoice) throws RestClientException {
        Object localVarPostBody = checkFormsNewOrderInvoice;
        
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'id' when calling addOrderInvoicesMetadata");
        }
        
        // verify the required parameter 'checkFormsNewOrderInvoice' is set
        if (checkFormsNewOrderInvoice == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'checkFormsNewOrderInvoice' when calling addOrderInvoicesMetadata");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("id", id);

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

        ParameterizedTypeReference<CheckFormsNewOrderInvoiceId> localReturnType = new ParameterizedTypeReference<CheckFormsNewOrderInvoiceId>() {};
        return apiClient.invokeAPI("/order/checkout-forms/{id}/invoices", HttpMethod.POST, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Add a parcel tracking number
     * Add a parcel tracking number (shipment) to given order line items. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-dodac-numer-przesylki-do-przedmiotu-w-zamowieniu\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#add-tracking-number-to-order\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - The request is OK and the parcel tracking number will be assigned to the order
     * <p><b>400</b> - Missing required field or invalid value in the request (e.g. unknown carrier id, carrier name too long, invalid tracking number structure)
     * <p><b>401</b> - Authentication failed, e.g. token is expired
     * <p><b>404</b> - Order not found or doesn’t belong to the seller
     * <p><b>409</b> - Maximum waybill usage exceeded (e.g. used in too many orders)
     * <p><b>422</b> - Some of the provided data is invalid, e.g. line item doesn’t belong to the order
     * @param id Order identifier. (required)
     * @param checkoutFormAddWaybillRequest request (required)
     * @return CheckoutFormAddWaybillCreated
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public CheckoutFormAddWaybillCreated createOrderShipmentsUsingPOST(String id, CheckoutFormAddWaybillRequest checkoutFormAddWaybillRequest) throws RestClientException {
        return createOrderShipmentsUsingPOSTWithHttpInfo(id, checkoutFormAddWaybillRequest).getBody();
    }

    /**
     * Add a parcel tracking number
     * Add a parcel tracking number (shipment) to given order line items. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-dodac-numer-przesylki-do-przedmiotu-w-zamowieniu\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#add-tracking-number-to-order\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>201</b> - The request is OK and the parcel tracking number will be assigned to the order
     * <p><b>400</b> - Missing required field or invalid value in the request (e.g. unknown carrier id, carrier name too long, invalid tracking number structure)
     * <p><b>401</b> - Authentication failed, e.g. token is expired
     * <p><b>404</b> - Order not found or doesn’t belong to the seller
     * <p><b>409</b> - Maximum waybill usage exceeded (e.g. used in too many orders)
     * <p><b>422</b> - Some of the provided data is invalid, e.g. line item doesn’t belong to the order
     * @param id Order identifier. (required)
     * @param checkoutFormAddWaybillRequest request (required)
     * @return ResponseEntity&lt;CheckoutFormAddWaybillCreated&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<CheckoutFormAddWaybillCreated> createOrderShipmentsUsingPOSTWithHttpInfo(String id, CheckoutFormAddWaybillRequest checkoutFormAddWaybillRequest) throws RestClientException {
        Object localVarPostBody = checkoutFormAddWaybillRequest;
        
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'id' when calling createOrderShipmentsUsingPOST");
        }
        
        // verify the required parameter 'checkoutFormAddWaybillRequest' is set
        if (checkoutFormAddWaybillRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'checkoutFormAddWaybillRequest' when calling createOrderShipmentsUsingPOST");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("id", id);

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

        ParameterizedTypeReference<CheckoutFormAddWaybillCreated> localReturnType = new ParameterizedTypeReference<CheckoutFormAddWaybillCreated>() {};
        return apiClient.invokeAPI("/order/checkout-forms/{id}/shipments", HttpMethod.POST, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get Allegro pickup drop off points
     * Get a list of Allegro pickup drop off points. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-przesylkami-przez-wysylam-z-allegro-LRVjK7K21sY#jak-pobrac-liste-punktow-allegro\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-parcels-via-ship-with-allegro-ZM9YAyGKWTV#how-to-retrieve-list-of-allegro-pickup-drop-off-points\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns a list of Allegro pickup drop off points
     * <p><b>304</b> - Data has not been modified after the date provided in If-Modified-Since header.
     * <p><b>400</b> - Bad request. Invalid query parameters.
     * <p><b>401</b> - Authentication failed, e.g. token is expired
     * @param carriers List of carrier ids to filter the drop off/pick up points to only the ones where any of the listed carriers operate. In case of an empty list, all points are returned. (optional)
     * @param ifModifiedSince Date of last data modification. If data has been modified after specified date, full set of data is returned. If header is not specified, full set of data is returned. Date has to be provided in HTTP-date format. Information about date (the same HTTP-date format) of last modified data is available in response - &#x60;Last-Modified&#x60;. (optional)
     * @return AllegroPickupDropOffPointsResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public AllegroPickupDropOffPointsResponse getAllegroPickupDropOffPointsGET(List<AllegroCarrier> carriers, String ifModifiedSince) throws RestClientException {
        return getAllegroPickupDropOffPointsGETWithHttpInfo(carriers, ifModifiedSince).getBody();
    }

    /**
     * Get Allegro pickup drop off points
     * Get a list of Allegro pickup drop off points. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-przesylkami-przez-wysylam-z-allegro-LRVjK7K21sY#jak-pobrac-liste-punktow-allegro\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-parcels-via-ship-with-allegro-ZM9YAyGKWTV#how-to-retrieve-list-of-allegro-pickup-drop-off-points\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns a list of Allegro pickup drop off points
     * <p><b>304</b> - Data has not been modified after the date provided in If-Modified-Since header.
     * <p><b>400</b> - Bad request. Invalid query parameters.
     * <p><b>401</b> - Authentication failed, e.g. token is expired
     * @param carriers List of carrier ids to filter the drop off/pick up points to only the ones where any of the listed carriers operate. In case of an empty list, all points are returned. (optional)
     * @param ifModifiedSince Date of last data modification. If data has been modified after specified date, full set of data is returned. If header is not specified, full set of data is returned. Date has to be provided in HTTP-date format. Information about date (the same HTTP-date format) of last modified data is available in response - &#x60;Last-Modified&#x60;. (optional)
     * @return ResponseEntity&lt;AllegroPickupDropOffPointsResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<AllegroPickupDropOffPointsResponse> getAllegroPickupDropOffPointsGETWithHttpInfo(List<AllegroCarrier> carriers, String ifModifiedSince) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(ApiClient.CollectionFormat.valueOf("multi".toUpperCase(Locale.ROOT)), "carriers", carriers));

        if (ifModifiedSince != null)
        localVarHeaderParams.add("If-Modified-Since", apiClient.parameterToString(ifModifiedSince));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user", "bearer-token-for-application" };

        ParameterizedTypeReference<AllegroPickupDropOffPointsResponse> localReturnType = new ParameterizedTypeReference<AllegroPickupDropOffPointsResponse>() {};
        return apiClient.invokeAPI("/order/carriers/ALLEGRO/points", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get the user&#39;s orders
     * Use this resource to get an order list. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#lista-zamowien\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#order-list\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>400</b> - Bad Request - Returned when request parameters contains illegal values. 
     * <p><b>401</b> - Unauthorized
     * <p><b>406</b> - Not Acceptable
     * <p><b>422</b> - Unprocessable Entity - Returned when limit or offset value is outside an acceptable range 
     * @param offset Index of first returned checkout-form from all search results. (optional, default to 0)
     * @param limit Maximum number of checkout-forms in response. (optional, default to 100)
     * @param status Specify status value that checkout-forms must have to be included in the output. Allowed values are:   * &#x60;BOUGHT&#x60;: purchase without checkout form filled in.   * &#x60;FILLED_IN&#x60;: checkout form filled in but payment is not completed yet so data could still change.   * &#x60;READY_FOR_PROCESSING&#x60;: payment completed. Purchase is ready for processing.   * &#x60;CANCELLED&#x60;: purchase cancelled by buyer. (optional)
     * @param fulfillmentStatus Specify seller status value that checkout-forms must have to be included in the output. Allowed values are:   * &#x60;NEW&#x60;   * &#x60;PROCESSING&#x60;   * &#x60;READY_FOR_SHIPMENT&#x60;   * &#x60;READY_FOR_PICKUP&#x60;   * &#x60;SENT&#x60;   * &#x60;PICKED_UP&#x60;   * &#x60;CANCELLED&#x60;   * &#x60;SUSPENDED&#x60;   * &#x60;RETURNED&#x60;. (optional)
     * @param fulfillmentShipmentSummaryLineItemsSent Specify filter for line items sending status. Allowed values are:   * &#x60;NONE&#x60;: none of line items have tracking number specified   * &#x60;SOME&#x60;: some of line items have tracking number specified   * &#x60;ALL&#x60;: all of line items have tracking number specified. (optional)
     * @param lineItemsBoughtAtLte Latest line item bought date. The upper bound of date time range from which checkout forms will be taken. (optional)
     * @param lineItemsBoughtAtGte Latest line item bought date. The lower bound of date time range from which checkout forms will be taken. (optional)
     * @param paymentId Find checkout-forms having specified payment id. (optional)
     * @param surchargesId Find checkout-forms having specified surcharge id. (optional)
     * @param deliveryMethodId Find checkout-forms having specified delivery method id. (optional)
     * @param buyerLogin Find checkout-forms having specified buyer login. (optional)
     * @param marketplaceId Find checkout-forms of orders purchased on specified marketplace. (optional)
     * @param updatedAtLte Checkout form last modification date. The upper bound of date time range from which checkout forms will be taken. (optional)
     * @param updatedAtGte Checkout form last modification date. The lower bound of date time range from which checkout forms will be taken. (optional)
     * @param sort The results&#39; sorting order. No prefix in the value means ascending order. &#x60;-&#x60; prefix means descending order. If you don&#39;t provide the sort parameter, the list is sorted by line item boughtAt date, descending. (optional)
     * @return CheckoutForms
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public CheckoutForms getListOfOrdersUsingGET(Integer offset, Integer limit, String status, String fulfillmentStatus, String fulfillmentShipmentSummaryLineItemsSent, OffsetDateTime lineItemsBoughtAtLte, OffsetDateTime lineItemsBoughtAtGte, String paymentId, String surchargesId, String deliveryMethodId, String buyerLogin, String marketplaceId, OffsetDateTime updatedAtLte, OffsetDateTime updatedAtGte, String sort) throws RestClientException {
        return getListOfOrdersUsingGETWithHttpInfo(offset, limit, status, fulfillmentStatus, fulfillmentShipmentSummaryLineItemsSent, lineItemsBoughtAtLte, lineItemsBoughtAtGte, paymentId, surchargesId, deliveryMethodId, buyerLogin, marketplaceId, updatedAtLte, updatedAtGte, sort).getBody();
    }

    /**
     * Get the user&#39;s orders
     * Use this resource to get an order list. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#lista-zamowien\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#order-list\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>400</b> - Bad Request - Returned when request parameters contains illegal values. 
     * <p><b>401</b> - Unauthorized
     * <p><b>406</b> - Not Acceptable
     * <p><b>422</b> - Unprocessable Entity - Returned when limit or offset value is outside an acceptable range 
     * @param offset Index of first returned checkout-form from all search results. (optional, default to 0)
     * @param limit Maximum number of checkout-forms in response. (optional, default to 100)
     * @param status Specify status value that checkout-forms must have to be included in the output. Allowed values are:   * &#x60;BOUGHT&#x60;: purchase without checkout form filled in.   * &#x60;FILLED_IN&#x60;: checkout form filled in but payment is not completed yet so data could still change.   * &#x60;READY_FOR_PROCESSING&#x60;: payment completed. Purchase is ready for processing.   * &#x60;CANCELLED&#x60;: purchase cancelled by buyer. (optional)
     * @param fulfillmentStatus Specify seller status value that checkout-forms must have to be included in the output. Allowed values are:   * &#x60;NEW&#x60;   * &#x60;PROCESSING&#x60;   * &#x60;READY_FOR_SHIPMENT&#x60;   * &#x60;READY_FOR_PICKUP&#x60;   * &#x60;SENT&#x60;   * &#x60;PICKED_UP&#x60;   * &#x60;CANCELLED&#x60;   * &#x60;SUSPENDED&#x60;   * &#x60;RETURNED&#x60;. (optional)
     * @param fulfillmentShipmentSummaryLineItemsSent Specify filter for line items sending status. Allowed values are:   * &#x60;NONE&#x60;: none of line items have tracking number specified   * &#x60;SOME&#x60;: some of line items have tracking number specified   * &#x60;ALL&#x60;: all of line items have tracking number specified. (optional)
     * @param lineItemsBoughtAtLte Latest line item bought date. The upper bound of date time range from which checkout forms will be taken. (optional)
     * @param lineItemsBoughtAtGte Latest line item bought date. The lower bound of date time range from which checkout forms will be taken. (optional)
     * @param paymentId Find checkout-forms having specified payment id. (optional)
     * @param surchargesId Find checkout-forms having specified surcharge id. (optional)
     * @param deliveryMethodId Find checkout-forms having specified delivery method id. (optional)
     * @param buyerLogin Find checkout-forms having specified buyer login. (optional)
     * @param marketplaceId Find checkout-forms of orders purchased on specified marketplace. (optional)
     * @param updatedAtLte Checkout form last modification date. The upper bound of date time range from which checkout forms will be taken. (optional)
     * @param updatedAtGte Checkout form last modification date. The lower bound of date time range from which checkout forms will be taken. (optional)
     * @param sort The results&#39; sorting order. No prefix in the value means ascending order. &#x60;-&#x60; prefix means descending order. If you don&#39;t provide the sort parameter, the list is sorted by line item boughtAt date, descending. (optional)
     * @return ResponseEntity&lt;CheckoutForms&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<CheckoutForms> getListOfOrdersUsingGETWithHttpInfo(Integer offset, Integer limit, String status, String fulfillmentStatus, String fulfillmentShipmentSummaryLineItemsSent, OffsetDateTime lineItemsBoughtAtLte, OffsetDateTime lineItemsBoughtAtGte, String paymentId, String surchargesId, String deliveryMethodId, String buyerLogin, String marketplaceId, OffsetDateTime updatedAtLte, OffsetDateTime updatedAtGte, String sort) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "status", status));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "fulfillment.status", fulfillmentStatus));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "fulfillment.shipmentSummary.lineItemsSent", fulfillmentShipmentSummaryLineItemsSent));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "lineItems.boughtAt.lte", lineItemsBoughtAtLte));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "lineItems.boughtAt.gte", lineItemsBoughtAtGte));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "payment.id", paymentId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "surcharges.id", surchargesId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "delivery.method.id", deliveryMethodId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "buyer.login", buyerLogin));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "marketplace.id", marketplaceId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "updatedAt.lte", updatedAtLte));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "updatedAt.gte", updatedAtGte));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "sort", sort));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<CheckoutForms> localReturnType = new ParameterizedTypeReference<CheckoutForms>() {};
        return apiClient.invokeAPI("/order/checkout-forms", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get order events statistics
     * Use this resource to returns object that contains event id and occurrence date of the latest event. It gives you current starting point for reading events. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-znalezc-najnowsze-zdarzenie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-find-the-newest-event\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * @return OrderEventStats
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public OrderEventStats getOrderEventsStatisticsUsingGET() throws RestClientException {
        return getOrderEventsStatisticsUsingGETWithHttpInfo().getBody();
    }

    /**
     * Get order events statistics
     * Use this resource to returns object that contains event id and occurrence date of the latest event. It gives you current starting point for reading events. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-znalezc-najnowsze-zdarzenie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-find-the-newest-event\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * @return ResponseEntity&lt;OrderEventStats&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<OrderEventStats> getOrderEventsStatisticsUsingGETWithHttpInfo() throws RestClientException {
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

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<OrderEventStats> localReturnType = new ParameterizedTypeReference<OrderEventStats>() {};
        return apiClient.invokeAPI("/order/event-stats", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get order events
     * Use this resource to return events that allow you to monitor actions which clients perform, i.e. making a purchase, filling in the checkout form (FOD), finishing payment process, making a surcharge. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#dziennik-zdarzen\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#event-log\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Unprocessable Entity - Returned when query parameters are incorrect.
     * @param from You can use the event ID to retrieve subsequent chunks of events. (optional)
     * @param type Specify array of event types for filtering. Allowed values are:   * &#x60;BOUGHT&#x60;: purchase without checkout form filled in   * &#x60;FILLED_IN&#x60;: checkout form filled in but payment is not completed yet so data could still change   * &#x60;READY_FOR_PROCESSING&#x60;: payment completed. Purchase is ready for processing   * &#x60;BUYER_CANCELLED&#x60;: purchase was cancelled by buyer   * &#x60;FULFILLMENT_STATUS_CHANGED&#x60;: fulfillment status changed   * &#x60;AUTO_CANCELLED&#x60;: purchase was cancelled automatically by Allegro. (optional)
     * @param limit The maximum number of events returned in the response. (optional, default to 100)
     * @return OrderEventsList
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public OrderEventsList getOrderEventsUsingGET(String from, List<String> type, Integer limit) throws RestClientException {
        return getOrderEventsUsingGETWithHttpInfo(from, type, limit).getBody();
    }

    /**
     * Get order events
     * Use this resource to return events that allow you to monitor actions which clients perform, i.e. making a purchase, filling in the checkout form (FOD), finishing payment process, making a surcharge. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#dziennik-zdarzen\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#event-log\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Unprocessable Entity - Returned when query parameters are incorrect.
     * @param from You can use the event ID to retrieve subsequent chunks of events. (optional)
     * @param type Specify array of event types for filtering. Allowed values are:   * &#x60;BOUGHT&#x60;: purchase without checkout form filled in   * &#x60;FILLED_IN&#x60;: checkout form filled in but payment is not completed yet so data could still change   * &#x60;READY_FOR_PROCESSING&#x60;: payment completed. Purchase is ready for processing   * &#x60;BUYER_CANCELLED&#x60;: purchase was cancelled by buyer   * &#x60;FULFILLMENT_STATUS_CHANGED&#x60;: fulfillment status changed   * &#x60;AUTO_CANCELLED&#x60;: purchase was cancelled automatically by Allegro. (optional)
     * @param limit The maximum number of events returned in the response. (optional, default to 100)
     * @return ResponseEntity&lt;OrderEventsList&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<OrderEventsList> getOrderEventsUsingGETWithHttpInfo(String from, List<String> type, Integer limit) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "from", from));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(ApiClient.CollectionFormat.valueOf("multi".toUpperCase(Locale.ROOT)), "type", type));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<OrderEventsList> localReturnType = new ParameterizedTypeReference<OrderEventsList>() {};
        return apiClient.invokeAPI("/order/events", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get order invoices details
     * Use to get invoices details including antivirus scan results and EPT invoice verification status. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-pobrac-informacje-o-fakturach-dodanych-do-zamowienia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#retrieve-information-about-invoices\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Invoices fetched successfully
     * <p><b>403</b> - You do not have permission to access this order
     * <p><b>404</b> - Order with given id does not exist
     * @param id Order identifier. (required)
     * @return CheckoutFormsOrderInvoices
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public CheckoutFormsOrderInvoices getOrderInvoicesDetails(String id) throws RestClientException {
        return getOrderInvoicesDetailsWithHttpInfo(id).getBody();
    }

    /**
     * Get order invoices details
     * Use to get invoices details including antivirus scan results and EPT invoice verification status. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-pobrac-informacje-o-fakturach-dodanych-do-zamowienia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#retrieve-information-about-invoices\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Invoices fetched successfully
     * <p><b>403</b> - You do not have permission to access this order
     * <p><b>404</b> - Order with given id does not exist
     * @param id Order identifier. (required)
     * @return ResponseEntity&lt;CheckoutFormsOrderInvoices&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<CheckoutFormsOrderInvoices> getOrderInvoicesDetailsWithHttpInfo(String id) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'id' when calling getOrderInvoicesDetails");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("id", id);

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

        ParameterizedTypeReference<CheckoutFormsOrderInvoices> localReturnType = new ParameterizedTypeReference<CheckoutFormsOrderInvoices>() {};
        return apiClient.invokeAPI("/order/checkout-forms/{id}/invoices", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get a list of parcel tracking numbers
     * Get a list of parcel tracking numbers currently assigned to the order. Orders can be retrieved using REST API resource GET /order/checkout-forms. Please note that the shipment list may contain parcel tracking numbers added through other channels such as Moje Allegro or by the carrier that delivers the parcel. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-pobrac-numery-przesylek-dodane-do-zamowienia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#retrieving-tracking-numbers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns a list of parcel tracking numbers (shipments)
     * <p><b>401</b> - Authentication failed, e.g. token is expired
     * <p><b>404</b> - Order not found or doesn’t belong to the seller
     * @param id Order identifier. (required)
     * @return CheckoutFormOrderWaybillResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public CheckoutFormOrderWaybillResponse getOrderShipmentsUsingGET(String id) throws RestClientException {
        return getOrderShipmentsUsingGETWithHttpInfo(id).getBody();
    }

    /**
     * Get a list of parcel tracking numbers
     * Get a list of parcel tracking numbers currently assigned to the order. Orders can be retrieved using REST API resource GET /order/checkout-forms. Please note that the shipment list may contain parcel tracking numbers added through other channels such as Moje Allegro or by the carrier that delivers the parcel. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-pobrac-numery-przesylek-dodane-do-zamowienia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#retrieving-tracking-numbers\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns a list of parcel tracking numbers (shipments)
     * <p><b>401</b> - Authentication failed, e.g. token is expired
     * <p><b>404</b> - Order not found or doesn’t belong to the seller
     * @param id Order identifier. (required)
     * @return ResponseEntity&lt;CheckoutFormOrderWaybillResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<CheckoutFormOrderWaybillResponse> getOrderShipmentsUsingGETWithHttpInfo(String id) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'id' when calling getOrderShipmentsUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("id", id);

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

        ParameterizedTypeReference<CheckoutFormOrderWaybillResponse> localReturnType = new ParameterizedTypeReference<CheckoutFormOrderWaybillResponse>() {};
        return apiClient.invokeAPI("/order/checkout-forms/{id}/shipments", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get a list of available shipping carriers
     * Shipping carriers are essential to provide accurate tracking experience for customers. Use this resource to get a list of all available shipping carriers.  The response of this resource can be stored in accordance with returned caching headers. Read more: &lt;a href&#x3D;\&quot;../../news/nowy-zasob-do-pobrania-identyfikatorow-przewoznikow-8dmljjGRGUE\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resource-to-retrieve-available-delivery-company-id-VL6zDDdr4hk\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - List of available shipping carriers.
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - Not Found
     * @return OrdersShippingCarriersResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public OrdersShippingCarriersResponse getOrdersCarriersUsingGET() throws RestClientException {
        return getOrdersCarriersUsingGETWithHttpInfo().getBody();
    }

    /**
     * Get a list of available shipping carriers
     * Shipping carriers are essential to provide accurate tracking experience for customers. Use this resource to get a list of all available shipping carriers.  The response of this resource can be stored in accordance with returned caching headers. Read more: &lt;a href&#x3D;\&quot;../../news/nowy-zasob-do-pobrania-identyfikatorow-przewoznikow-8dmljjGRGUE\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../news/new-resource-to-retrieve-available-delivery-company-id-VL6zDDdr4hk\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - List of available shipping carriers.
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - Not Found
     * @return ResponseEntity&lt;OrdersShippingCarriersResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<OrdersShippingCarriersResponse> getOrdersCarriersUsingGETWithHttpInfo() throws RestClientException {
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

        ParameterizedTypeReference<OrdersShippingCarriersResponse> localReturnType = new ParameterizedTypeReference<OrdersShippingCarriersResponse>() {};
        return apiClient.invokeAPI("/order/carriers", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get an order&#39;s details
     * Use this resource to get an order details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#szczegoly-zamowienia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#order-details\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - Not Found
     * <p><b>406</b> - Not Acceptable
     * <p><b>422</b> - Unprocessable Entity - Returned when order id is malformed UUID. 
     * @param id Checkout form identifier. (required)
     * @return CheckoutForm
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public CheckoutForm getOrdersDetailsUsingGET(UUID id) throws RestClientException {
        return getOrdersDetailsUsingGETWithHttpInfo(id).getBody();
    }

    /**
     * Get an order&#39;s details
     * Use this resource to get an order details. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#szczegoly-zamowienia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#order-details\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - OK
     * <p><b>400</b> - Bad Request
     * <p><b>401</b> - Unauthorized
     * <p><b>404</b> - Not Found
     * <p><b>406</b> - Not Acceptable
     * <p><b>422</b> - Unprocessable Entity - Returned when order id is malformed UUID. 
     * @param id Checkout form identifier. (required)
     * @return ResponseEntity&lt;CheckoutForm&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<CheckoutForm> getOrdersDetailsUsingGETWithHttpInfo(UUID id) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'id' when calling getOrdersDetailsUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("id", id);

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

        ParameterizedTypeReference<CheckoutForm> localReturnType = new ParameterizedTypeReference<CheckoutForm>() {};
        return apiClient.invokeAPI("/order/checkout-forms/{id}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get carrier parcel tracking history
     * Get tracking history for parcels. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-przesylkami-przez-wysylam-z-allegro-LRVjK7K21sY#jak-pobrac-historie-statusow-przesylek\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-parcels-via-ship-with-allegro-ZM9YAyGKWTV#how-to-retrieve-parcels-statuses-history\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns parcel tracking history for given waybills
     * <p><b>400</b> - Bad request, e.g. unknown carrier id, missing or too many waybills in query parameter
     * <p><b>401</b> - Unauthorized, e.g. token is expired
     * @param carrierId Carrier identifier. (required)
     * @param waybill Waybill number (parcel tracking number). Example: &#x60;waybill&#x3D;AAA0000E5D201&amp;waybill&#x3D;BBB00000E5D202&#x60; - returns parcel tracking history for &#x60;AAA0000E5D201&#x60; as well as for &#x60;BBB00000E5D202&#x60;. (required)
     * @return CarrierParcelTrackingResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public CarrierParcelTrackingResponse getParcelTrackingUsingGET(String carrierId, List<String> waybill) throws RestClientException {
        return getParcelTrackingUsingGETWithHttpInfo(carrierId, waybill).getBody();
    }

    /**
     * Get carrier parcel tracking history
     * Get tracking history for parcels. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-zarzadzac-przesylkami-przez-wysylam-z-allegro-LRVjK7K21sY#jak-pobrac-historie-statusow-przesylek\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-manage-parcels-via-ship-with-allegro-ZM9YAyGKWTV#how-to-retrieve-parcels-statuses-history\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Returns parcel tracking history for given waybills
     * <p><b>400</b> - Bad request, e.g. unknown carrier id, missing or too many waybills in query parameter
     * <p><b>401</b> - Unauthorized, e.g. token is expired
     * @param carrierId Carrier identifier. (required)
     * @param waybill Waybill number (parcel tracking number). Example: &#x60;waybill&#x3D;AAA0000E5D201&amp;waybill&#x3D;BBB00000E5D202&#x60; - returns parcel tracking history for &#x60;AAA0000E5D201&#x60; as well as for &#x60;BBB00000E5D202&#x60;. (required)
     * @return ResponseEntity&lt;CarrierParcelTrackingResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<CarrierParcelTrackingResponse> getParcelTrackingUsingGETWithHttpInfo(String carrierId, List<String> waybill) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'carrierId' is set
        if (carrierId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'carrierId' when calling getParcelTrackingUsingGET");
        }
        
        // verify the required parameter 'waybill' is set
        if (waybill == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'waybill' when calling getParcelTrackingUsingGET");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("carrierId", carrierId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(ApiClient.CollectionFormat.valueOf("multi".toUpperCase(Locale.ROOT)), "waybill", waybill));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user", "bearer-token-for-application" };

        ParameterizedTypeReference<CarrierParcelTrackingResponse> localReturnType = new ParameterizedTypeReference<CarrierParcelTrackingResponse>() {};
        return apiClient.invokeAPI("/order/carriers/{carrierId}/tracking", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Set seller order status
     * Use to set seller order status. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#zmiana-statusu-realizacji-zamowienia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#order-fulfillment-status-change\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>204</b> - Fulfillment set successfully
     * <p><b>401</b> - Authentication failed, e.g. token is expired
     * <p><b>404</b> - Order not found or doesn’t belong to the seller
     * <p><b>409</b> - Conflict. Provided revision is outdated.
     * <p><b>422</b> - Some of the provided data is invalid, e.g. unrecognized status value or given status is not allowed to be set (e.g. &#x60;RETURNED&#x60; status).
     * @param id Order identifier. (required)
     * @param checkoutFormFulfillment request (required)
     * @param checkoutFormRevision Checkout form revision. (optional)
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public void setOrderFulfillmentUsingPUT(String id, CheckoutFormFulfillment checkoutFormFulfillment, String checkoutFormRevision) throws RestClientException {
        setOrderFulfillmentUsingPUTWithHttpInfo(id, checkoutFormFulfillment, checkoutFormRevision);
    }

    /**
     * Set seller order status
     * Use to set seller order status. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#zmiana-statusu-realizacji-zamowienia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#order-fulfillment-status-change\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>204</b> - Fulfillment set successfully
     * <p><b>401</b> - Authentication failed, e.g. token is expired
     * <p><b>404</b> - Order not found or doesn’t belong to the seller
     * <p><b>409</b> - Conflict. Provided revision is outdated.
     * <p><b>422</b> - Some of the provided data is invalid, e.g. unrecognized status value or given status is not allowed to be set (e.g. &#x60;RETURNED&#x60; status).
     * @param id Order identifier. (required)
     * @param checkoutFormFulfillment request (required)
     * @param checkoutFormRevision Checkout form revision. (optional)
     * @return ResponseEntity&lt;Void&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Void> setOrderFulfillmentUsingPUTWithHttpInfo(String id, CheckoutFormFulfillment checkoutFormFulfillment, String checkoutFormRevision) throws RestClientException {
        Object localVarPostBody = checkoutFormFulfillment;
        
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'id' when calling setOrderFulfillmentUsingPUT");
        }
        
        // verify the required parameter 'checkoutFormFulfillment' is set
        if (checkoutFormFulfillment == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'checkoutFormFulfillment' when calling setOrderFulfillmentUsingPUT");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("id", id);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "checkoutForm.revision", checkoutFormRevision));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/vnd.allegro.public.v1+json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<Void> localReturnType = new ParameterizedTypeReference<Void>() {};
        return apiClient.invokeAPI("/order/checkout-forms/{id}/fulfillment", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Upload invoice file
     * Use to upload invoice file to match created invoice metadata. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-dodac-fakture-do-zamowienia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#add-an-invoice-to-the-order\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Invoice file uploaded successfully
     * <p><b>403</b> - You do not have permission to access this order
     * <p><b>404</b> - Order or invoice with given id does not exist
     * <p><b>409</b> - Invoice with given id already has invoice file uploaded
     * <p><b>413</b> - The file is too large. Max file size is 3MB
     * <p><b>422</b> - Uploaded file is empty or order&#39;s payment is rejected
     * @param id Order identifier. (required)
     * @param invoiceId Invoice identifier. (required)
     * @param body  (optional)
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public void uploadOrderInvoiceFile(String id, String invoiceId, File body) throws RestClientException {
        uploadOrderInvoiceFileWithHttpInfo(id, invoiceId, body);
    }

    /**
     * Upload invoice file
     * Use to upload invoice file to match created invoice metadata. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-dodac-fakture-do-zamowienia\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#add-an-invoice-to-the-order\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Invoice file uploaded successfully
     * <p><b>403</b> - You do not have permission to access this order
     * <p><b>404</b> - Order or invoice with given id does not exist
     * <p><b>409</b> - Invoice with given id already has invoice file uploaded
     * <p><b>413</b> - The file is too large. Max file size is 3MB
     * <p><b>422</b> - Uploaded file is empty or order&#39;s payment is rejected
     * @param id Order identifier. (required)
     * @param invoiceId Invoice identifier. (required)
     * @param body  (optional)
     * @return ResponseEntity&lt;Void&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<Void> uploadOrderInvoiceFileWithHttpInfo(String id, String invoiceId, File body) throws RestClientException {
        Object localVarPostBody = body;
        
        // verify the required parameter 'id' is set
        if (id == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'id' when calling uploadOrderInvoiceFile");
        }
        
        // verify the required parameter 'invoiceId' is set
        if (invoiceId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'invoiceId' when calling uploadOrderInvoiceFile");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("id", id);
        uriVariables.put("invoiceId", invoiceId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/pdf"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<Void> localReturnType = new ParameterizedTypeReference<Void>() {};
        return apiClient.invokeAPI("/order/checkout-forms/{id}/invoices/{invoiceId}/file", HttpMethod.PUT, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
