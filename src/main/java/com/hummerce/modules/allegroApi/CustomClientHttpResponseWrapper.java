package com.hummerce.modules.allegroApi;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.util.StreamUtils;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class CustomClientHttpResponseWrapper implements ClientHttpResponse {
	private final ClientHttpResponse response;
	private byte[] body;

	public CustomClientHttpResponseWrapper(ClientHttpResponse response) {
		this.response = response;
	}

	@Override
	public HttpStatus getStatusCode() throws IOException {
		return response.getStatusCode();
	}

	@Override
	public int getRawStatusCode() throws IOException {
		return response.getRawStatusCode();
	}

	@Override
	public String getStatusText() throws IOException {
		return response.getStatusText();
	}

	@Override
	public HttpHeaders getHeaders() {
		return response.getHeaders();
	}

	@Override
	public InputStream getBody() throws IOException {
		if (body == null) {
			body = StreamUtils.copyToByteArray(response.getBody());
		}
		return new ByteArrayInputStream(body);
	}

	public byte[] getResponseBodyBytes() throws IOException {
		if (body == null) {
			body = StreamUtils.copyToByteArray(response.getBody());
		}
		return body;
	}

	@Override
	public void close() {
		response.close();
	}

	public static CustomClientHttpResponseWrapper createWithException(HttpStatus status, String errorMessage) {
		return new CustomClientHttpResponseWrapper(new ClientHttpResponse() {
			@Override
			public HttpStatus getStatusCode() throws IOException {
				return status;
			}

			@Override
			public int getRawStatusCode() throws IOException {
				return status.value();
			}

			@Override
			public String getStatusText() throws IOException {
				return status.getReasonPhrase();
			}

			@Override
			public HttpHeaders getHeaders() {
				return new HttpHeaders();
			}

			@Override
			public InputStream getBody() throws IOException {
				return new ByteArrayInputStream(errorMessage.getBytes(StandardCharsets.UTF_8));
			}

			@Override
			public void close() {
			}
		});
	}
}