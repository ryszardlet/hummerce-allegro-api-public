package com.hummerce.modules.allegroApi;

import com.google.common.collect.Lists;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpRequest;
import org.springframework.http.MediaType;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class LoggingInterceptor implements ClientHttpRequestInterceptor {
	private final LogsSaver logsSaver;
	private final boolean enableLogging;
	private List<String> headersToIgnore = Lists.newArrayList();
	private List<String> paramsToIgnore = Lists.newArrayList();
	private List<String> actionsToIgnore = Lists.newArrayList();

	public LoggingInterceptor(LogsSaver logsSaver, boolean enableLogging) {
		this.logsSaver = logsSaver;
		this.enableLogging = enableLogging;
	}

	@Override
	public ClientHttpResponse intercept(HttpRequest request, byte[] body, ClientHttpRequestExecution execution) throws IOException {
		try {
			if (!enableLogging) {
				return execution.execute(request, body);
			}
			if (!actionsToIgnore.isEmpty()) {
				String action = request.getURI().getPath();
				for (String actionToIgnore : actionsToIgnore) {
					if (StringUtils.containsIgnoreCase(action, actionToIgnore)) {
						logsSaver.saveRequest(">> Ignored Request: " + request.getMethod() + " " + actionToIgnore + "\n", request.getMethod().name());
						return execution.execute(request, body);
					}
				}
			}

			CustomClientHttpResponseWrapper responseWrapper = null;
			try {
				responseWrapper = new CustomClientHttpResponseWrapper(execution.execute(request, body));
				logRequestDetails(request, body);
				logResponseDetails(responseWrapper);
				return responseWrapper;
			} catch (IOException e) {
				// Złapano wyjątek, więc zaloguj informacje o błędzie
				logRequestDetails(request, body);
				logsSaver.saveException(e);
				throw e; // Rzuć ponownie wyjątek, aby nie przerwać normalnego przepływu
			} finally {
				if (responseWrapper != null) {
					responseWrapper.close();
				}
			}
		} finally {
			onFinally();
		}
	}

	protected void onFinally() {}

	private void logResponseDetails(CustomClientHttpResponseWrapper responseWrapper) throws IOException {
		StringBuilder builder = new StringBuilder();
		builder.append("<< Response: ").append(responseWrapper.getStatusCode()).append("\n");
		HttpHeaders headers = responseWrapper.getHeaders();
		headers.forEach((key, value) -> {
			if (StringUtils.equalsIgnoreCase(key, "Authorization")) {
				builder.append("<< ").append(key).append(": ").append("********").append("\n");
			} else {
				if (headersToIgnore.isEmpty()) {
					builder.append("<< ").append(key).append(": ").append(value).append("\n");
				} else {
					for (String headerToIgnore : headersToIgnore) {
						if (!StringUtils.equalsIgnoreCase(key, headerToIgnore)) {
							builder.append("<< ").append(key).append(": ").append(value).append("\n");
						}
					}
				}
			}
		});
		builder.append("\n");

		// Odczytaj treść odpowiedzi
		byte[] responseBodyBytes = responseWrapper.getResponseBodyBytes();
		String responseBody = new String(responseBodyBytes, StandardCharsets.UTF_8);

		builder.append("<< Body: ").append(responseBody).append("\n");
		logsSaver.saveResponse(builder.toString(), null);

		// Obsługa błędów
		if (responseWrapper.getStatusCode().is4xxClientError() || responseWrapper.getStatusCode().is5xxServerError()) {
			logsSaver.saveException("HTTP Error - Status Code: " + responseWrapper.getStatusCode());
		}
	}

	private void logRequestDetails(HttpRequest request, byte[] body) {
		if (!actionsToIgnore.isEmpty()) {
			String action = request.getURI().getPath();
			for (String actionToIgnore : actionsToIgnore) {
				if (StringUtils.containsIgnoreCase(action, actionToIgnore)) {
					StringBuilder builder = new StringBuilder();
					builder.append(">> Ignored Request: ").append(request.getMethod()).append(" ").append(actionToIgnore).append("\n");
					logsSaver.saveRequest(builder.toString(), request.getMethod().name());
					return;
				}
			}
		}
		StringBuilder builder = new StringBuilder();
		builder.append(">> Request: ").append(request.getMethod()).append(" ").append(request.getURI()).append("\n");
		HttpHeaders headers = request.getHeaders();
		headers.forEach((key, value) -> {
			if (StringUtils.equalsIgnoreCase(key, "Authorization")) {
				builder.append(">> ").append(key).append(": ").append("********").append("\n");
			} else if (headersToIgnore.isEmpty()) {
				builder.append(">> ").append(key).append(": ").append(value).append("\n");
			} else {
				for (String headerToIgnore : headersToIgnore) {
					if (!StringUtils.equalsIgnoreCase(key, headerToIgnore)) {
						builder.append(">> ").append(key).append(": ").append(value).append("\n");
					}
				}
			}
		});
		String bodyAsString = new String(body, StandardCharsets.UTF_8);
		if (MediaType.APPLICATION_FORM_URLENCODED.equals(headers.getContentType()) && !paramsToIgnore.isEmpty()) {
			for (String paramToIgnore : paramsToIgnore) {
				bodyAsString = bodyAsString.replaceAll("(?<=" + paramToIgnore + "=)[^&]*(?=&|$)", "******");
			}
		}

		builder.append(">> Body: ").append(bodyAsString).append("\n");
		logsSaver.saveRequest(builder.toString(), request.getMethod().name());
	}

	public List<String> getHeadersToIgnore() {
		return headersToIgnore;
	}

	public LoggingInterceptor withHeadersToIgnore(List<String> headersToIgnore) {
		this.headersToIgnore = headersToIgnore;
		return this;
	}

	public void setHeadersToIgnore(List<String> headersToIgnore) {
		this.headersToIgnore = headersToIgnore;
	}

	public List<String> getParamsToIgnore() {
		return paramsToIgnore;
	}

	public LoggingInterceptor withParamsToIgnore(List<String> paramsToIgnore) {
		this.paramsToIgnore = paramsToIgnore;
		return this;
	}

	public void setParamsToIgnore(List<String> paramsToIgnore) {
		this.paramsToIgnore = paramsToIgnore;
	}

	public List<String> getActionsToIgnore() {
		return actionsToIgnore;
	}

	public void setActionsToIgnore(List<String> actionsToIgnore) {
		this.actionsToIgnore = actionsToIgnore;
	}

	public LoggingInterceptor withActionsToIgnore(List<String> actionsToIgnore) {
		this.actionsToIgnore = actionsToIgnore;
		return this;
	}

	/*
	private void logResponseDetails(CustomClientHttpResponseWrapper responseWrapper) throws IOException {
		StringBuilder builder = new StringBuilder();
		builder.append("<< Response: ").append(responseWrapper.getStatusCode()).append("\n");
		HttpHeaders headers = responseWrapper.getHeaders();
		//builder.append("<< Headers: ").append(headers).append("\n");
		headers.forEach((key, value) -> {
			builder.append("<< ").append(key).append(": ");
			if (value != null) {
				if (value.size() == 1) {
					builder.append(value.get(0));
				} else {
					builder.append(Joiner.on(", ").join(value));
				}
			} else {
				builder.append("null");
			}
			builder.append("\n");
		});
		builder.append("\n");



		// Odczytaj treść odpowiedzi
		byte[] responseBodyBytes = responseWrapper.getResponseBodyBytes();
		String responseBody = new String(responseBodyBytes, StandardCharsets.UTF_8);

		builder.append("<< Body: ").append(responseBody).append("\n");
		logsSaver.saveResponse(builder.toString(), null);
	}

	private void logRequestDetails(HttpRequest request, byte[] body) {
		StringBuilder builder = new StringBuilder();
		builder.append(">> Request: ").append(request.getMethod()).append(" ").append(request.getURI()).append("\n");
		HttpHeaders headers = request.getHeaders();
		headers.forEach((key, value) -> {
			builder.append(">> ").append(key).append(": ");
			if (value != null) {
				if (value.size() == 1) {
					builder.append(value.get(0));
				} else {
					builder.append(Joiner.on(", ").join(value));
				}
			} else {
				builder.append("null");
			}
			builder.append("\n");
		});

		builder.append(">> Body: ").append(new String(body)).append("\n");
		logsSaver.saveRequest(builder.toString(), request.getMethod().name());
	}
	 */
}
