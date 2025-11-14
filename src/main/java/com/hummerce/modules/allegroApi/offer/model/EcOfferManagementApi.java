package com.hummerce.modules.allegroApi.offer.model;

import com.hummerce.modules.allegroApi.OfferManagementApi;
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import com.hummerce.modules.allegroApi.model.SaleProductOfferResponseV1;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;

import java.util.Collections;
import java.util.List;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
public class EcOfferManagementApi extends OfferManagementApi {
	public EcOfferManagementApi(ApiClient apiClient) {
		super(apiClient);
	}

	public SaleProductOfferResponseV1 createProductOffers(SaleProductOffer offerRequest) {
		return createProductOffersWithHttpInfo(offerRequest).getBody();
	}

	public ResponseEntity<SaleProductOfferResponseV1> createProductOffersWithHttpInfo(SaleProductOffer offerRequest) throws RestClientException {
		Object localVarPostBody = offerRequest;
		ApiClient apiClient = getApiClient();

		// verify the required parameter 'offerRequest' is set
		if (offerRequest == null) {
			throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'offerRequest' when calling createProductOffers");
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

		ParameterizedTypeReference<SaleProductOfferResponseV1> localReturnType = new ParameterizedTypeReference<SaleProductOfferResponseV1>() {};
		return apiClient.invokeAPI("/sale/product-offers", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
	}
}
