package com.hummerce.modules.allegroApi.exceptions;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
public class AllegroTokenException extends Exception {
	private final AllegroTokenError allegroTokenError;

	public AllegroTokenException(AllegroTokenError allegroTokenError) {
		super(allegroTokenError.getError() + " " + allegroTokenError.getErrorDescription());
		this.allegroTokenError = allegroTokenError;
	}

	public AllegroTokenException(String message, AllegroTokenError allegroTokenError) {
		super(message);
		this.allegroTokenError = allegroTokenError;
	}

	public AllegroTokenException(String message, Throwable cause, AllegroTokenError allegroTokenError) {
		super(message, cause);
		this.allegroTokenError = allegroTokenError;
	}

	public AllegroTokenError getAllegroTokenError() {
		return allegroTokenError;
	}
}
