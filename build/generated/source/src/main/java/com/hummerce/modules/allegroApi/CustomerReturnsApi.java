package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.AuthError;
import com.hummerce.modules.allegroApi.model.CustomerReturn;
import com.hummerce.modules.allegroApi.model.CustomerReturnRefundRejectionRequest;
import com.hummerce.modules.allegroApi.model.CustomerReturnResponse;
import com.hummerce.modules.allegroApi.model.ErrorsHolder;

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
public class CustomerReturnsApi {
    private ApiClient apiClient;

    public CustomerReturnsApi() {
        this(new ApiClient());
    }

    public CustomerReturnsApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * [BETA] Get customer return by id
     * Use this resource to get customer returns by its identifier. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-pobrac-szczegolowe-informacje-o-zwrocie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-retrieve-detailed-information-about-customer-return\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully retrieved customer return.
     * <p><b>400</b> - Bad request.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not found
     * <p><b>406</b> - Not Acceptable
     * @param customerReturnId Id of the customer return. (required)
     * @return CustomerReturn
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public CustomerReturn getCustomerReturnById(String customerReturnId) throws RestClientException {
        return getCustomerReturnByIdWithHttpInfo(customerReturnId).getBody();
    }

    /**
     * [BETA] Get customer return by id
     * Use this resource to get customer returns by its identifier. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-pobrac-szczegolowe-informacje-o-zwrocie\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-retrieve-detailed-information-about-customer-return\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully retrieved customer return.
     * <p><b>400</b> - Bad request.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Not found
     * <p><b>406</b> - Not Acceptable
     * @param customerReturnId Id of the customer return. (required)
     * @return ResponseEntity&lt;CustomerReturn&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<CustomerReturn> getCustomerReturnByIdWithHttpInfo(String customerReturnId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'customerReturnId' is set
        if (customerReturnId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'customerReturnId' when calling getCustomerReturnById");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("customerReturnId", customerReturnId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/vnd.allegro.beta.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<CustomerReturn> localReturnType = new ParameterizedTypeReference<CustomerReturn>() {};
        return apiClient.invokeAPI("/order/customer-returns/{customerReturnId}", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * [BETA] Get customer returns by provided query parameters
     * Use this resource to get all customer returns filtered by query parameters. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-pobrac-liste-zwrotow\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-retrieve-customer-returns-list\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is limited to 25 requests per second for a single user and 50 requests per second for clientId.
     * <p><b>200</b> - Successfully retrieved customer returns.
     * <p><b>400</b> - Bad request.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>406</b> - Not Acceptable
     * @param customerReturnId One or more customer return id&#39;s. (optional)
     * @param orderId One or more order id&#39;s. (optional)
     * @param buyerEmail One or more buyer emails. (optional)
     * @param buyerLogin One or more buyer logins. (optional)
     * @param itemsOfferId One or more returned item offer id&#39;s. (optional)
     * @param itemsName One or more item names. (optional)
     * @param parcelsWaybill One or more waybill id&#39;s. (optional)
     * @param parcelsTransportingWaybill Waybill ids as generated by carriers physically transporting the parcel. Will be null if there&#39;s only one carrier involved in a parcel shipment. (optional)
     * @param parcelsCarrierId One or more carrier id&#39;s. (optional)
     * @param parcelsTransportingCarrierId Carrier id of a carrier physically transporting the parcel. Will be null if there&#39;s only one carrier involved in a parcel shipment. (optional)
     * @param parcelsSenderPhoneNumber One or more phone numbers. (optional)
     * @param referenceNumber One or more reference numbers. (optional)
     * @param from The ID of the last seen customer return. Customer returns created after the given customer return will be returned. (optional)
     * @param createdAtGte Date of the return in ISO 8601 format to search by greater or equal. (optional)
     * @param createdAtLte Date of the return in ISO 8601 format to search by lower or equal. (optional)
     * @param marketplaceId The marketplace ID where operation was made. When the parameter is omitted, searches for operations with all marketplaces. (optional)
     * @param status Current return timeline statuses. The allowed values are:   * CREATED   * DISPATCHED   * IN_TRANSIT   * DELIVERED   * FINISHED   * FINISHED_APT   * REJECTED   * COMMISSION_REFUND_CLAIMED   * COMMISSION_REFUNDED   * WAREHOUSE_DELIVERED   * WAREHOUSE_VERIFICATION. (optional)
     * @param limit Limit of customer returns per page. (optional, default to 100)
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @return CustomerReturnResponse
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public CustomerReturnResponse getCustomerReturns(String customerReturnId, String orderId, String buyerEmail, String buyerLogin, String itemsOfferId, String itemsName, String parcelsWaybill, String parcelsTransportingWaybill, String parcelsCarrierId, String parcelsTransportingCarrierId, String parcelsSenderPhoneNumber, String referenceNumber, String from, String createdAtGte, String createdAtLte, String marketplaceId, String status, Integer limit, Integer offset) throws RestClientException {
        return getCustomerReturnsWithHttpInfo(customerReturnId, orderId, buyerEmail, buyerLogin, itemsOfferId, itemsName, parcelsWaybill, parcelsTransportingWaybill, parcelsCarrierId, parcelsTransportingCarrierId, parcelsSenderPhoneNumber, referenceNumber, from, createdAtGte, createdAtLte, marketplaceId, status, limit, offset).getBody();
    }

    /**
     * [BETA] Get customer returns by provided query parameters
     * Use this resource to get all customer returns filtered by query parameters. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-pobrac-liste-zwrotow\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-retrieve-customer-returns-list\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;. This resource is limited to 25 requests per second for a single user and 50 requests per second for clientId.
     * <p><b>200</b> - Successfully retrieved customer returns.
     * <p><b>400</b> - Bad request.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>406</b> - Not Acceptable
     * @param customerReturnId One or more customer return id&#39;s. (optional)
     * @param orderId One or more order id&#39;s. (optional)
     * @param buyerEmail One or more buyer emails. (optional)
     * @param buyerLogin One or more buyer logins. (optional)
     * @param itemsOfferId One or more returned item offer id&#39;s. (optional)
     * @param itemsName One or more item names. (optional)
     * @param parcelsWaybill One or more waybill id&#39;s. (optional)
     * @param parcelsTransportingWaybill Waybill ids as generated by carriers physically transporting the parcel. Will be null if there&#39;s only one carrier involved in a parcel shipment. (optional)
     * @param parcelsCarrierId One or more carrier id&#39;s. (optional)
     * @param parcelsTransportingCarrierId Carrier id of a carrier physically transporting the parcel. Will be null if there&#39;s only one carrier involved in a parcel shipment. (optional)
     * @param parcelsSenderPhoneNumber One or more phone numbers. (optional)
     * @param referenceNumber One or more reference numbers. (optional)
     * @param from The ID of the last seen customer return. Customer returns created after the given customer return will be returned. (optional)
     * @param createdAtGte Date of the return in ISO 8601 format to search by greater or equal. (optional)
     * @param createdAtLte Date of the return in ISO 8601 format to search by lower or equal. (optional)
     * @param marketplaceId The marketplace ID where operation was made. When the parameter is omitted, searches for operations with all marketplaces. (optional)
     * @param status Current return timeline statuses. The allowed values are:   * CREATED   * DISPATCHED   * IN_TRANSIT   * DELIVERED   * FINISHED   * FINISHED_APT   * REJECTED   * COMMISSION_REFUND_CLAIMED   * COMMISSION_REFUNDED   * WAREHOUSE_DELIVERED   * WAREHOUSE_VERIFICATION. (optional)
     * @param limit Limit of customer returns per page. (optional, default to 100)
     * @param offset The offset of elements in the response. (optional, default to 0)
     * @return ResponseEntity&lt;CustomerReturnResponse&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<CustomerReturnResponse> getCustomerReturnsWithHttpInfo(String customerReturnId, String orderId, String buyerEmail, String buyerLogin, String itemsOfferId, String itemsName, String parcelsWaybill, String parcelsTransportingWaybill, String parcelsCarrierId, String parcelsTransportingCarrierId, String parcelsSenderPhoneNumber, String referenceNumber, String from, String createdAtGte, String createdAtLte, String marketplaceId, String status, Integer limit, Integer offset) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "customerReturnId", customerReturnId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "orderId", orderId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "buyer.email", buyerEmail));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "buyer.login", buyerLogin));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "items.offerId", itemsOfferId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "items.name", itemsName));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "parcels.waybill", parcelsWaybill));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "parcels.transportingWaybill", parcelsTransportingWaybill));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "parcels.carrierId", parcelsCarrierId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "parcels.transportingCarrierId", parcelsTransportingCarrierId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "parcels.sender.phoneNumber", parcelsSenderPhoneNumber));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "referenceNumber", referenceNumber));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "from", from));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "createdAt.gte", createdAtGte));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "createdAt.lte", createdAtLte));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "marketplaceId", marketplaceId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "status", status));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.beta.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<CustomerReturnResponse> localReturnType = new ParameterizedTypeReference<CustomerReturnResponse>() {};
        return apiClient.invokeAPI("/order/customer-returns", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * [BETA] Reject customer return refund
     * Use this resource to reject customer return refund with provided reason. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-odmowic-zwrotu-wplaty\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-reject-customer-return-refund\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully rejected customer return.
     * <p><b>400</b> - Bad request.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>406</b> - Not Acceptable
     * <p><b>422</b> - Unprocessable Entity. Might occur when customer return has already been rejected
     * @param customerReturnId Id of the customer return. (required)
     * @param customerReturnRefundRejectionRequest  (required)
     * @return CustomerReturn
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public CustomerReturn rejectCustomerReturnRefund(String customerReturnId, CustomerReturnRefundRejectionRequest customerReturnRefundRejectionRequest) throws RestClientException {
        return rejectCustomerReturnRefundWithHttpInfo(customerReturnId, customerReturnRefundRejectionRequest).getBody();
    }

    /**
     * [BETA] Reject customer return refund
     * Use this resource to reject customer return refund with provided reason. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-odmowic-zwrotu-wplaty\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-reject-customer-return-refund\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Successfully rejected customer return.
     * <p><b>400</b> - Bad request.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>406</b> - Not Acceptable
     * <p><b>422</b> - Unprocessable Entity. Might occur when customer return has already been rejected
     * @param customerReturnId Id of the customer return. (required)
     * @param customerReturnRefundRejectionRequest  (required)
     * @return ResponseEntity&lt;CustomerReturn&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<CustomerReturn> rejectCustomerReturnRefundWithHttpInfo(String customerReturnId, CustomerReturnRefundRejectionRequest customerReturnRefundRejectionRequest) throws RestClientException {
        Object localVarPostBody = customerReturnRefundRejectionRequest;
        
        // verify the required parameter 'customerReturnId' is set
        if (customerReturnId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'customerReturnId' when calling rejectCustomerReturnRefund");
        }
        
        // verify the required parameter 'customerReturnRefundRejectionRequest' is set
        if (customerReturnRefundRejectionRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'customerReturnRefundRejectionRequest' when calling rejectCustomerReturnRefund");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("customerReturnId", customerReturnId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/vnd.allegro.beta.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/vnd.allegro.beta.v1+json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<CustomerReturn> localReturnType = new ParameterizedTypeReference<CustomerReturn>() {};
        return apiClient.invokeAPI("/order/customer-returns/{customerReturnId}/rejection", HttpMethod.POST, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
