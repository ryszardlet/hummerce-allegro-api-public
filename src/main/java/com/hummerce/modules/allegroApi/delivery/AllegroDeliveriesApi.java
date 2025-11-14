package com.hummerce.modules.allegroApi.delivery;

import com.google.gson.Gson;
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.util.StringUtils;

import java.util.Collections;
import java.util.List;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
public class AllegroDeliveriesApi {
	private ApiClient apiClient;

	public AllegroDeliveriesApi() {
		this(new ApiClient());
	}

	public AllegroDeliveriesApi(ApiClient apiClient) {
		this.apiClient = apiClient;
	}

	public ApiClient getApiClient() {
		return apiClient;
	}

	public void setApiClient(ApiClient apiClient) {
		this.apiClient = apiClient;
	}

	public AllegroDeliveryMethods getListOfDelivery() {
		return getListOfDelivery(null);
	}

	public AllegroDeliveryMethods getListOfDelivery(String marketPlaceId) {
		Object localVarPostBody = null;


		final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
		if (!StringUtils.isEmpty(marketPlaceId)) {
			localVarQueryParams.putAll(apiClient.parameterToMultiValueMap(null, "marketplace", marketPlaceId));
		}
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

		ParameterizedTypeReference<String> localReturnType = new ParameterizedTypeReference<String>() {};
		String resp = apiClient.invokeAPI("/sale/delivery-methods", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType).getBody();
		Gson gson = new Gson();
		AllegroDeliveryMethods response = gson.fromJson(resp, AllegroDeliveryMethods.class);
		return response;
	}
}
