package com.hummerce.modules.allegroApi;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
public interface LogsSaver {
	void saveResponse(String response, String method);

	void saveRequest(String request, String method);

	void saveException(Throwable e);

	void saveException(String message);
}
