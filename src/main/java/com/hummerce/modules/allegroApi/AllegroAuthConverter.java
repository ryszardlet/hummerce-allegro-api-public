package com.hummerce.modules.allegroApi;

import com.google.gson.Gson;
import com.hummerce.modules.allegroApi.exceptions.AllegroError;
import com.hummerce.modules.allegroApi.exceptions.AllegroTokenError;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
public class AllegroAuthConverter {
	private static Gson gson = new Gson();

	public AllegroDeviceResponse getDeviceResponse(String json) {
		return gson.fromJson(json, AllegroDeviceResponse.class);
	}

	public AllegroTokenResponse getTokenResponse(String body) {
		return gson.fromJson(body, AllegroTokenResponse.class);
	}

	public AllegroTokenError getErrorResponse(String responseBodyAsString) {
		return gson.fromJson(responseBodyAsString, AllegroTokenError.class);
	}

	public AllegroError getGenericErrorResponse(String responseBodyAsString) {
		return gson.fromJson(responseBodyAsString, AllegroError.class);
	}
}
