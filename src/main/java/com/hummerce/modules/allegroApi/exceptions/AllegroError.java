package com.hummerce.modules.allegroApi.exceptions;

import com.google.gson.annotations.SerializedName;
import org.springframework.http.HttpStatus;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
public class AllegroError {
	private HttpStatus status;
	@SerializedName("error")
	private String error;

	@SerializedName("error_description")
	private String errorDescription;

	public HttpStatus getStatus() {
		return status;
	}

	public void setStatus(HttpStatus status) {
		this.status = status;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	public String getErrorDescription() {
		return errorDescription;
	}

	public void setErrorDescription(String errorDescription) {
		this.errorDescription = errorDescription;
	}
}
