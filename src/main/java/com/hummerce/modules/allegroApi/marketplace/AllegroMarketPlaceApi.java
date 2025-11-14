package com.hummerce.modules.allegroApi.marketplace;

import com.google.gson.Gson;
import com.hummerce.modules.allegroApi.invoker.ApiClient;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import java.util.Collections;
import java.util.List;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
public class AllegroMarketPlaceApi {

	private ApiClient apiClient;

	public AllegroMarketPlaceApi() {
		this(new ApiClient());
	}

	public AllegroMarketPlaceApi(ApiClient apiClient) {
		this.apiClient = apiClient;
	}

	public ApiClient getApiClient() {
		return apiClient;
	}

	public void setApiClient(ApiClient apiClient) {
		this.apiClient = apiClient;
	}


	public List<Marketplace> getMarketPlaceList() {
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

		ParameterizedTypeReference<String> localReturnType = new ParameterizedTypeReference<String>() {};
		String resp = apiClient.invokeAPI("/marketplaces", HttpMethod.GET, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType).getBody();
		Gson gson = new Gson();
		MarketplaceContainer response = gson.fromJson(resp, MarketplaceContainer.class);
		return response.getMarketplaces();
	}
}
