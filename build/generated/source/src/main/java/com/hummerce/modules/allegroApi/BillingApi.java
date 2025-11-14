package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.invoker.ApiClient;

import com.hummerce.modules.allegroApi.model.AuthError;
import com.hummerce.modules.allegroApi.model.BillingEntries;
import com.hummerce.modules.allegroApi.model.BillingType;
import com.hummerce.modules.allegroApi.model.ErrorsHolder;
import java.time.OffsetDateTime;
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
public class BillingApi {
    private ApiClient apiClient;

    public BillingApi() {
        this(new ApiClient());
    }

    public BillingApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Get a list of billing entries
     * The billing entries are sorted in a descending order (newest first) by date on which they occurred. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-sprawdzic-oplaty-nn9DOL5PASX#historia-operacji-billingowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-check-the-fees-3An6Wame3Um#billing-operations\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - List of billing entries returned successfully.
     * <p><b>401</b> - Unauthorized
     * <p><b>406</b> - Not Acceptable
     * <p><b>422</b> - Unprocessable Entity
     * @param marketplaceId The marketplace ID where operation was made. By default the marketplace ID where the user is registered. **Note:** Business marketplace is not a separate user&#39;s billing and defaults back to the main marketplace for given country. (optional)
     * @param occurredAtGte Date from which billing entries are filtered. If occurredAt.lte is also set, occurredAt.gte cannot be later. (optional)
     * @param occurredAtLte Date to which billing entries are filtered. If occurredAt.gte is also set, occurredAt.lte cannot be earlier. (optional)
     * @param typeId List of billing types by which billing entries are filtered. (optional)
     * @param offerId Offer ID by which billing entries are filtered. (optional)
     * @param orderId Order UUID by which billing entries are filtered. (optional)
     * @param limit Number of returned operations. (optional, default to 100)
     * @param offset Index of the first returned payment operation from all search results. (optional, default to 0)
     * @return BillingEntries
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public BillingEntries getBillingEntries(String marketplaceId, OffsetDateTime occurredAtGte, OffsetDateTime occurredAtLte, List<String> typeId, String offerId, UUID orderId, Integer limit, Integer offset) throws RestClientException {
        return getBillingEntriesWithHttpInfo(marketplaceId, occurredAtGte, occurredAtLte, typeId, offerId, orderId, limit, offset).getBody();
    }

    /**
     * Get a list of billing entries
     * The billing entries are sorted in a descending order (newest first) by date on which they occurred. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-sprawdzic-oplaty-nn9DOL5PASX#historia-operacji-billingowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-check-the-fees-3An6Wame3Um#billing-operations\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - List of billing entries returned successfully.
     * <p><b>401</b> - Unauthorized
     * <p><b>406</b> - Not Acceptable
     * <p><b>422</b> - Unprocessable Entity
     * @param marketplaceId The marketplace ID where operation was made. By default the marketplace ID where the user is registered. **Note:** Business marketplace is not a separate user&#39;s billing and defaults back to the main marketplace for given country. (optional)
     * @param occurredAtGte Date from which billing entries are filtered. If occurredAt.lte is also set, occurredAt.gte cannot be later. (optional)
     * @param occurredAtLte Date to which billing entries are filtered. If occurredAt.gte is also set, occurredAt.lte cannot be earlier. (optional)
     * @param typeId List of billing types by which billing entries are filtered. (optional)
     * @param offerId Offer ID by which billing entries are filtered. (optional)
     * @param orderId Order UUID by which billing entries are filtered. (optional)
     * @param limit Number of returned operations. (optional, default to 100)
     * @param offset Index of the first returned payment operation from all search results. (optional, default to 0)
     * @return ResponseEntity&lt;BillingEntries&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<BillingEntries> getBillingEntriesWithHttpInfo(String marketplaceId, OffsetDateTime occurredAtGte, OffsetDateTime occurredAtLte, List<String> typeId, String offerId, UUID orderId, Integer limit, Integer offset) throws RestClientException {
        Object localVarPostBody = null;
        

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "marketplaceId", marketplaceId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "occurredAt.gte", occurredAtGte));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "occurredAt.lte", occurredAtLte));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(ApiClient.CollectionFormat.valueOf("multi".toUpperCase(Locale.ROOT)), "type.id", typeId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offer.id", offerId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "order.id", orderId));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "limit", limit));
        localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "offset", offset));

        final String[] localVarAccepts = { 
            "application/vnd.allegro.public.v1+json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] { "bearer-token-for-user" };

        ParameterizedTypeReference<BillingEntries> localReturnType = new ParameterizedTypeReference<BillingEntries>() {};
        return apiClient.invokeAPI("/billing/billing-entries", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Get a list of billing types
     * List of all billing types. Type names are localized according to \&quot;Accept-Language\&quot; header. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-sprawdzic-oplaty-nn9DOL5PASX#historia-operacji-billingowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-check-the-fees-3An6Wame3Um#billing-operations\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - List of billing types returned successfully.
     * <p><b>401</b> - Unauthorized
     * @param acceptLanguage Expected language of name translations. (optional)
     * @return List&lt;BillingType&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public List<BillingType> getBillingTypes(String acceptLanguage) throws RestClientException {
        return getBillingTypesWithHttpInfo(acceptLanguage).getBody();
    }

    /**
     * Get a list of billing types
     * List of all billing types. Type names are localized according to \&quot;Accept-Language\&quot; header. Read more: &lt;a href&#x3D;\&quot;../../tutorials/jak-sprawdzic-oplaty-nn9DOL5PASX#historia-operacji-billingowych\&quot; target&#x3D;\&quot;_blank\&quot;&gt;PL&lt;/a&gt; / &lt;a href&#x3D;\&quot;../../tutorials/how-to-check-the-fees-3An6Wame3Um#billing-operations\&quot; target&#x3D;\&quot;_blank\&quot;&gt;EN&lt;/a&gt;.
     * <p><b>200</b> - List of billing types returned successfully.
     * <p><b>401</b> - Unauthorized
     * @param acceptLanguage Expected language of name translations. (optional)
     * @return ResponseEntity&lt;List&lt;BillingType&gt;&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<List<BillingType>> getBillingTypesWithHttpInfo(String acceptLanguage) throws RestClientException {
        Object localVarPostBody = null;
        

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

        String[] localVarAuthNames = new String[] { "bearer-token-for-user", "bearer-token-for-application" };

        ParameterizedTypeReference<List<BillingType>> localReturnType = new ParameterizedTypeReference<List<BillingType>>() {};
        return apiClient.invokeAPI("/billing/billing-types", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
}
