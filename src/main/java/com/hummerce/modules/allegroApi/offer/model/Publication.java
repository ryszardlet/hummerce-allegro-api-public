package com.hummerce.modules.allegroApi.offer.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Publication {
	@JsonProperty("duration")
	private String duration;

	@JsonProperty("startingAt")
	private Instant startingAt;

	@JsonProperty("status")
	private String status;

	@JsonProperty("republish")
	private boolean republish;

	public String getDuration() {
		return duration;
	}

	public void setDuration(String duration) {
		this.duration = duration;
	}

	public Instant getStartingAt() {
		return startingAt;
	}

	public void setStartingAt(Instant startingAt) {
		this.startingAt = startingAt;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public boolean isRepublish() {
		return republish;
	}

	public void setRepublish(boolean republish) {
		this.republish = republish;
	}
}