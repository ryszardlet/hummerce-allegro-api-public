package com.hummerce.modules.allegroApi;

import com.google.gson.annotations.SerializedName;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
public class AllegroTokenResponse {
	@SerializedName("access_token")
	private String accessToken;

	@SerializedName("token_type")
	private String tokenType;

	@SerializedName("refresh_token")
	private String refreshToken;

	@SerializedName("expires_in")
	private int expiresIn; // how log both codes are valid (in seconds)

	@SerializedName("scope")
	private String scope;

	@SerializedName("allegro_api")
	private boolean allegroApi;

	@SerializedName("iss")
	private String iss;

	@SerializedName("jti")
	private String jti;

	@SerializedName("interval")
	private int interval; // Required interval (in seconds) between consecutive authorization status inquiries. If you inquire more frequently, you will receive a response with HTTP 400 status code: "slow_down"

	public String getAccessToken() {
		return accessToken;
	}

	public void setAccessToken(String accessToken) {
		this.accessToken = accessToken;
	}

	public int getExpiresIn() {
		return expiresIn;
	}

	public void setExpiresIn(int expiresIn) {
		this.expiresIn = expiresIn;
	}

	public String getScope() {
		return scope;
	}

	public void setScope(String scope) {
		this.scope = scope;
	}

	public boolean isAllegroApi() {
		return allegroApi;
	}

	public void setAllegroApi(boolean allegroApi) {
		this.allegroApi = allegroApi;
	}

	public String getIss() {
		return iss;
	}

	public void setIss(String iss) {
		this.iss = iss;
	}

	public String getJti() {
		return jti;
	}

	public void setJti(String jti) {
		this.jti = jti;
	}

	public String getTokenType() {
		return tokenType;
	}

	public void setTokenType(String tokenType) {
		this.tokenType = tokenType;
	}

	public String getRefreshToken() {
		return refreshToken;
	}

	public void setRefreshToken(String refreshToken) {
		this.refreshToken = refreshToken;
	}

	public int getInterval() {
		return interval;
	}

	public void setInterval(int interval) {
		this.interval = interval;
	}

	@Override
	public String toString() {
		return "AllegroTokenResponse{" +
				"accessToken='" + accessToken + '\'' +
				", tokenType='" + tokenType + '\'' +
				", refreshToken='" + refreshToken + '\'' +
				", expiresIn=" + expiresIn +
				", scope='" + scope + '\'' +
				", allegroApi=" + allegroApi +
				", iss='" + iss + '\'' +
				", jti='" + jti + '\'' +
				", interval=" + interval +
				'}';
	}
}
