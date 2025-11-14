package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.AuthError;
import com.hummerce.modules.allegroApi.model.ErrorsHolder;
import com.hummerce.modules.allegroApi.model.GetOfferSmartClassificationGET403Response;
import com.hummerce.modules.allegroApi.model.GetRefundedPayments200Response;
import com.hummerce.modules.allegroApi.model.InitializeRefund;
import java.time.OffsetDateTime;
import com.hummerce.modules.allegroApi.model.PaymentOperations;
import com.hummerce.modules.allegroApi.model.RefundDetails;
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
public class PaymentsApi {
    private ApiClient apiClient;

    public PaymentsApi() {
        this(new ApiClient());
    }

    public PaymentsApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Payment operations history
     * Use this endpoint to get the list of the seller payment operations. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-sprawdzic-oplaty-nn9DOL5PASX#historia-operacji-platniczych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-check-the-fees-3An6Wame3Um#payment-operations\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>401</b> - Unauthorized
     * <p><b>200</b> - The payment operations history for given search criteria returned successfully.
     * <p><b>422</b> - Returned when any of the given search parameters have an invalid value or when the search result reached the limit of found operations - 10000.
     * @param walletType Type of the wallet: * AVAILABLE - operations available for payout. * WAITING - operations temporarily suspended for payout. (optional, default to AVAILABLE)
     * @param walletPaymentOperator Payment operator: * PAYU - operations processed by PAYU operator. * P24 - operations processed by PRZELEWY24 operator. * AF - operations processed by Allegro Finance operator. * AF_P24 - operations processed by Allegro Finance with PRZELEWY24. * AF_PAYU - operations processed by Allegro Finance with PAYU. (optional)
     * @param paymentId The payment ID. (optional)
     * @param participantLogin Login of the participant. In case of REFUND_INCREASE operation this is the login of the seller, in other cases, of the buyer. (optional)
     * @param occurredAtGte The minimum date and time of operation occurrence in ISO 8601 format. (optional)
     * @param occurredAtLte The maximum date and time of operation occurrence in ISO 8601 format. (optional)
     * @param group Group of operation types: * INCOME - CONTRIBUTION, SURCHARGE, CORRECTION, DEDUCTION_INCREASE, COMPENSATION. * OUTCOME - PAYOUT, PAYOUT_CANCEL, DEDUCTION_CHARGE. * REFUND - REFUND_CHARGE, REFUND_CANCEL, REFUND_INCREASE, CORRECTION, PROVIDER_REFUND_TRANSFER_CHARGE, PROVIDER_REFUND_TRANSFER_INCREASE. * BLOCKADES - BLOCKADE, BLOCKADE_RELEASE. (optional)
     * @param marketplaceId The marketplace ID where operation was made. When the parameter is omitted, searches for operations with all marketplaces. Note, that there are operations not assigned to any marketplace. (optional)
     * @param currency Currency of the operations. (optional)
     * @param limit Number of returned operations. (optional, default to 50)
     * @param offset Index of the first returned payment operation from all search results. (optional, default to 0)
     * @return PaymentOperations
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public PaymentOperations getPaymentsOperationHistory(String walletType, String walletPaymentOperator, UUID paymentId, String participantLogin, OffsetDateTime occurredAtGte, OffsetDateTime occurredAtLte, List<String> group, String marketplaceId, String currency, Integer limit, Integer offset) throws RestClientException {
        return getPaymentsOperationHistoryWithHttpInfo(walletType, walletPaymentOperator, paymentId, participantLogin, occurredAtGte, occurredAtLte, group, marketplaceId, currency, limit, offset).getBody();
    }

    /**
     * Payment operations history
     * Use this endpoint to get the list of the seller payment operations. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-sprawdzic-oplaty-nn9DOL5PASX#historia-operacji-platniczych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-check-the-fees-3An6Wame3Um#payment-operations\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>401</b> - Unauthorized
     * <p><b>200</b> - The payment operations history for given search criteria returned successfully.
     * <p><b>422</b> - Returned when any of the given search parameters have an invalid value or when the search result reached the limit of found operations - 10000.
     * @param walletType Type of the wallet: * AVAILABLE - operations available for payout. * WAITING - operations temporarily suspended for payout. (optional, default to AVAILABLE)
     * @param walletPaymentOperator Payment operator: * PAYU - operations processed by PAYU operator. * P24 - operations processed by PRZELEWY24 operator. * AF - operations processed by Allegro Finance operator. * AF_P24 - operations processed by Allegro Finance with PRZELEWY24. * AF_PAYU - operations processed by Allegro Finance with PAYU. (optional)
     * @param paymentId The payment ID. (optional)
     * @param participantLogin Login of the participant. In case of REFUND_INCREASE operation this is the login of the seller, in other cases, of the buyer. (optional)
     * @param occurredAtGte The minimum date and time of operation occurrence in ISO 8601 format. (optional)
     * @param occurredAtLte The maximum date and time of operation occurrence in ISO 8601 format. (optional)
     * @param group Group of operation types: * INCOME - CONTRIBUTION, SURCHARGE, CORRECTION, DEDUCTION_INCREASE, COMPENSATION. * OUTCOME - PAYOUT, PAYOUT_CANCEL, DEDUCTION_CHARGE. * REFUND - REFUND_CHARGE, REFUND_CANCEL, REFUND_INCREASE, CORRECTION, PROVIDER_REFUND_TRANSFER_CHARGE, PROVIDER_REFUND_TRANSFER_INCREASE. * BLOCKADES - BLOCKADE, BLOCKADE_RELEASE. (optional)
     * @param marketplaceId The marketplace ID where operation was made. When the parameter is omitted, searches for operations with all marketplaces. Note, that there are operations not assigned to any marketplace. (optional)
     * @param currency Currency of the operations. (optional)
     * @param limit Number of returned operations. (optional, default to 50)
     * @param offset Index of the first returned payment operation from all search results. (optional, default to 0)
     * @return ResponseEntity&lt;PaymentOperations&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<PaymentOperations> getPaymentsOperationHistoryWithHttpInfo(String walletType, String walletPaymentOperator, UUID paymentId, String participantLogin, OffsetDateTime occurredAtGte, OffsetDateTime occurredAtLte, List<String> group, String marketplaceId, String currency, Integer limit, Integer offset) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "wallet.type", walletType));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "wallet.paymentOperator", walletPaymentOperator));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "payment.id", paymentId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "participant.login", participantLogin));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "occurredAt.gte", occurredAtGte));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "occurredAt.lte", occurredAtLte));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(ApiClient.CollectionFormat.valueOf("multi".toUpperCase(Locale.ROOT)), "group", group));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "marketplaceId", marketplaceId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "currency", currency));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<PaymentOperations> localReturnType = new ParameterizedTypeReference<PaymentOperations>() {};
        return apiClient.invokeAPI("/payments/payment-operations", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get a list of refunded payments
     * Get a list of refunded payments. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-pobrac-liste-zwrotow-platnosci\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-retrieve-a-list-of-refunded-payment\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - List of payments refunds returned successfully.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Unprocessable Entity. Returned when any of the given search parameters have an invalid value.
     * @param limit Number of returned operations. (optional, default to 50)
     * @param offset Index of the first returned payment operation from all search results. (optional, default to 0)
     * @param id ID of the refund. (optional)
     * @param paymentId ID of the payment. (optional)
     * @param orderId ID of the order. (optional)
     * @param occurredAtGte Minimum date and time when the refund occurred provided in ISO 8601 format. (optional)
     * @param occurredAtLte Maximum date and time when the refund occurred provided in ISO 8601 format. (optional)
     * @param status Current status of payment refund. (optional)
     * @return GetRefundedPayments200Response
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public GetRefundedPayments200Response getRefundedPayments(Integer limit, Integer offset, UUID id, UUID paymentId, UUID orderId, OffsetDateTime occurredAtGte, OffsetDateTime occurredAtLte, List<String> status) throws RestClientException {
        return getRefundedPaymentsWithHttpInfo(limit, offset, id, paymentId, orderId, occurredAtGte, occurredAtLte, status).getBody();
    }

    /**
     * Get a list of refunded payments
     * Get a list of refunded payments. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-pobrac-liste-zwrotow-platnosci\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-retrieve-a-list-of-refunded-payment\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - List of payments refunds returned successfully.
     * <p><b>401</b> - Unauthorized
     * <p><b>403</b> - Forbidden
     * <p><b>422</b> - Unprocessable Entity. Returned when any of the given search parameters have an invalid value.
     * @param limit Number of returned operations. (optional, default to 50)
     * @param offset Index of the first returned payment operation from all search results. (optional, default to 0)
     * @param id ID of the refund. (optional)
     * @param paymentId ID of the payment. (optional)
     * @param orderId ID of the order. (optional)
     * @param occurredAtGte Minimum date and time when the refund occurred provided in ISO 8601 format. (optional)
     * @param occurredAtLte Maximum date and time when the refund occurred provided in ISO 8601 format. (optional)
     * @param status Current status of payment refund. (optional)
     * @return ResponseEntity&lt;GetRefundedPayments200Response&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<GetRefundedPayments200Response> getRefundedPaymentsWithHttpInfo(Integer limit, Integer offset, UUID id, UUID paymentId, UUID orderId, OffsetDateTime occurredAtGte, OffsetDateTime occurredAtLte, List<String> status) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "id", id));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "payment.id", paymentId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "order.id", orderId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "occurredAt.gte", occurredAtGte));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "occurredAt.lte", occurredAtLte));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(ApiClient.CollectionFormat.valueOf("multi".toUpperCase(Locale.ROOT)), "status", status));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<GetRefundedPayments200Response> localReturnType = new ParameterizedTypeReference<GetRefundedPayments200Response>() {};
        return apiClient.invokeAPI("/payments/refunds", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Initiate a refund of a payment
     * Use this endpoint to initiate a refund of a payment. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-wykonac-zwrot-platnosci\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-refund-a-payment\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Refund request created successfully.
     * <p><b>400</b> - Syntactically incorrect request.
     * <p><b>401</b> - Unauthorized.
     * <p><b>422</b> - Unprocessable Entity.
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Payment not found.
     * @param initializeRefund  (optional)
     * @return RefundDetails
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public RefundDetails initiateRefund(InitializeRefund initializeRefund) throws RestClientException {
        return initiateRefundWithHttpInfo(initializeRefund).getBody();
    }

    /**
     * Initiate a refund of a payment
     * Use this endpoint to initiate a refund of a payment. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-obslugiwac-zamowienia-GRaj0qyvwtR#jak-wykonac-zwrot-platnosci\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/process-orders-PgPMlWDr8Cv#how-to-refund-a-payment\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - Refund request created successfully.
     * <p><b>400</b> - Syntactically incorrect request.
     * <p><b>401</b> - Unauthorized.
     * <p><b>422</b> - Unprocessable Entity.
     * <p><b>403</b> - Forbidden
     * <p><b>404</b> - Payment not found.
     * @param initializeRefund  (optional)
     * @return ResponseEntity&lt;RefundDetails&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<RefundDetails> initiateRefundWithHttpInfo(InitializeRefund initializeRefund) throws RestClientException {
        Object localVarPostBody = initializeRefund;
        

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

        ParameterizedTypeReference<RefundDetails> localReturnType = new ParameterizedTypeReference<RefundDetails>() {};
        return apiClient.invokeAPI("/payments/refunds", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
