package com.hummerce.modules.allegroApi;

import com.hummerce.modules.allegroApi.exceptions.AllegroTokenError;
import com.hummerce.modules.allegroApi.exceptions.AllegroTokenException;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.*;
import org.springframework.util.Base64Utils;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestOperations;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
public class OAuthService {
	private final RestOperations restTemplate;
	private final AllegroApiConfig config;
	private final AllegroAuthConverter authConverter = new AllegroAuthConverter();


	public OAuthService(AllegroApiConfig config, LoggingInterceptor loggingInterceptor) {
		this.config = config;
		this.restTemplate = new RestTemplate();
		if (loggingInterceptor != null) {
			((RestTemplate) this.restTemplate).getInterceptors().add(loggingInterceptor);
		}
	}

	public OAuthService(AllegroApiConfig config, RestOperations restTemplate) {
		this.config = config;
		this.restTemplate = restTemplate;
	}

	public AllegroDeviceResponse obtainDeviceCode() throws AllegroTokenException, HttpClientErrorException {
		String credentials = config.getApiClientId() + ":" + config.getClientSecret();
		String encodedCredentials = Base64Utils.encodeToString(credentials.getBytes());
		HttpHeaders headers = new HttpHeaders();
		headers.add("Authorization", "Basic " + encodedCredentials);
		headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
		//headers.add("Accept", "application/vnd.allegro.public.v1+json");

		HttpEntity<String> request = new HttpEntity<>("client_id=" + config.getApiClientId(), headers);
		String deviceAuthUrl = config.getOauthUrl() + "/auth/oauth/device?client_id=" + config.getApiClientId();
		try {
			ResponseEntity<String> response = restTemplate.postForEntity(deviceAuthUrl, request, String.class);
			return authConverter.getDeviceResponse(response.getBody());
		} catch (HttpClientErrorException e) {
			AllegroTokenError errorResponse = null;
			try {
				errorResponse = authConverter.getErrorResponse(e.getResponseBodyAsString());
			} catch (Throwable e2) {
				// ignore
			}
			if (errorResponse != null) {
				throw new AllegroTokenException(errorResponse.getError() + " " + errorResponse.getErrorDescription(), e, errorResponse);
			}
			throw e;
		}
	}

	public AllegroTokenResponse refreshToken(String refreshToken) throws AllegroTokenException {
		String credentials = config.getApiClientId() + ":" + config.getClientSecret();
		String encodedCredentials = Base64Utils.encodeToString(credentials.getBytes());
		String tokenUrl = config.getOauthUrl() + "/auth/oauth/token";
		HttpHeaders headers = new HttpHeaders();
		headers.add("Authorization", "Basic " + encodedCredentials);
		headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
		String requestBody = "grant_type=refresh_token&refresh_token=" + refreshToken + (StringUtils.isNotBlank(config.getRedirectUri()) ? "&redirect_uri=" + config.getRedirectUri() : "");
		HttpEntity<String> request = new HttpEntity<>(requestBody, headers);

		try {
			ResponseEntity<String> response = restTemplate.postForEntity(tokenUrl, request, String.class);
			if (response.getStatusCode() == HttpStatus.OK) {
				AllegroTokenResponse tokenResponse = authConverter.getTokenResponse(response.getBody());
				return tokenResponse;
			}
		} catch (HttpClientErrorException e) {
			AllegroTokenError errorResponse = null;
			try {
				errorResponse = authConverter.getErrorResponse(e.getResponseBodyAsString());
				errorResponse.setStatus(e.getStatusCode());
			} catch (Exception e2) {
				// ignore
			}
			if (errorResponse != null) {
				throw new AllegroTokenException(errorResponse);
			}
			throw e;
		}
		return null;
	}

	public AllegroTokenResponse obtainAccessToken(AllegroDeviceResponse deviceResponse) throws AllegroTokenException {
		String credentials = config.getApiClientId() + ":" + config.getClientSecret();
		String encodedCredentials = Base64Utils.encodeToString(credentials.getBytes());

		String tokenUrl = config.getOauthUrl() + "/auth/oauth/token";
		HttpHeaders headers = new HttpHeaders();
		headers.add("Authorization", "Basic " + encodedCredentials);
		headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

		String requestBody = "grant_type=urn:ietf:params:oauth:grant-type:device_code&device_code=" + deviceResponse.getDeviceCode();
		HttpEntity<String> request = new HttpEntity<>(requestBody, headers);

		try {
			ResponseEntity<String> response = restTemplate.postForEntity(tokenUrl, request, String.class);
			if (response.getStatusCode() == HttpStatus.OK) {
				AllegroTokenResponse tokenResponse = authConverter.getTokenResponse(response.getBody());
				return tokenResponse;
			}
		} catch (HttpClientErrorException e) {
			AllegroTokenError errorResponse = null;
			try {
				errorResponse = authConverter.getErrorResponse(e.getResponseBodyAsString());
				errorResponse.setStatus(e.getStatusCode());
			} catch (Exception e2) {
				// ignore
			}
			if (errorResponse != null) {
				throw new AllegroTokenException(errorResponse);
			}
			throw e;
		}
		return null;
	}
}
