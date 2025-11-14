package com.hummerce.modules.allegroApi;

import com.google.gson.annotations.SerializedName;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
public class AllegroDeviceResponse {
	@SerializedName("user_code")
	private String userCode;
	@SerializedName("device_code")
	private String deviceCode;
	@SerializedName("verification_uri")
	private String verificationUri;
	@SerializedName("verification_uri_complete")
	private String verificationUriComplete;
	@SerializedName("expires_in")
	private Integer expiresIn;
	@SerializedName("interval")
	private Integer interval;

	public String getUserCode() {
		return userCode;
	}

	public void setUserCode(String userCode) {
		this.userCode = userCode;
	}

	public String getDeviceCode() {
		return deviceCode;
	}

	public void setDeviceCode(String deviceCode) {
		this.deviceCode = deviceCode;
	}

	public String getVerificationUri() {
		return verificationUri;
	}

	public void setVerificationUri(String verificationUri) {
		this.verificationUri = verificationUri;
	}

	public String getVerificationUriComplete() {
		return verificationUriComplete;
	}

	public void setVerificationUriComplete(String verificationUriComplete) {
		this.verificationUriComplete = verificationUriComplete;
	}

	public Integer getExpiresIn() {
		return expiresIn;
	}

	public void setExpiresIn(Integer expiresIn) {
		this.expiresIn = expiresIn;
	}

	public Integer getInterval() {
		return interval;
	}

	public void setInterval(Integer interval) {
		this.interval = interval;
	}

	@Override
	public String toString() {
		return "AllegroDeviceResponse{" +
				"userCode='" + userCode + '\'' +
				", deviceCode='" + deviceCode + '\'' +
				", verificationUri='" + verificationUri + '\'' +
				", verificationUriComplete='" + verificationUriComplete + '\'' +
				", expiresIn=" + expiresIn +
				", interval=" + interval +
				'}';
	}
}
