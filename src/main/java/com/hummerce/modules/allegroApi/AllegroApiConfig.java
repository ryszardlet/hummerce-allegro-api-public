package com.hummerce.modules.allegroApi;

import java.util.Objects;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
public class AllegroApiConfig {
	private String oauthUrl;
	private String apiUrl;
	private String uploadApiUrl;
	private String clientId;
	private String clientSecret;
	private String redirectUri;

	private boolean enableLogging = true;


	public String getApiClientId() {
		return clientId;
	}

	public AllegroApiConfig setClientId(String clientId) {
		this.clientId = clientId;
		return this;
	}

	public String getClientSecret() {
		return clientSecret;
	}

	public AllegroApiConfig setClientSecret(String clientSecret) {
		this.clientSecret = clientSecret;
		return this;
	}

	public boolean isEnableLogging() {
		return enableLogging;
	}

	public AllegroApiConfig setEnableLogging(boolean enableLogging) {
		this.enableLogging = enableLogging;
		return this;
	}

	public String getRedirectUri() {
		return redirectUri;
	}

	public AllegroApiConfig setRedirectUri(String redirectUri) {
		this.redirectUri = redirectUri;
		return this;
	}

	public String getOauthUrl() {
		return oauthUrl;
	}

	public AllegroApiConfig setOauthUrl(String oauthUrl) {
		this.oauthUrl = oauthUrl;
		return this;
	}

	public String getApiUrl() {
		return apiUrl;
	}

	public AllegroApiConfig setApiUrl(String apiUrl) {
		this.apiUrl = apiUrl;
		return this;
	}

	public String getUploadApiUrl() {
		return uploadApiUrl;
	}

	public AllegroApiConfig setUploadApiUrl(String uploadApiUrl) {
		this.uploadApiUrl = uploadApiUrl;
		return this;
	}

	@Override
	public boolean equals(Object o) {
		if (!(o instanceof AllegroApiConfig)) {
			return false;
		}
		AllegroApiConfig that = (AllegroApiConfig) o;
		return enableLogging == that.enableLogging &&
				Objects.equals(oauthUrl, that.oauthUrl) &&
				Objects.equals(apiUrl, that.apiUrl) &&
				Objects.equals(uploadApiUrl, that.uploadApiUrl) &&
				Objects.equals(clientId, that.clientId) &&
				Objects.equals(clientSecret, that.clientSecret) &&
				Objects.equals(redirectUri, that.redirectUri);
	}

	@Override
	public int hashCode() {
		return Objects.hash(oauthUrl, apiUrl, uploadApiUrl, clientId, clientSecret, redirectUri, enableLogging);
	}
}