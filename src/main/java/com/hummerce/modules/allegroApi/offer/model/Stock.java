package com.hummerce.modules.allegroApi.offer.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Stock {
	@JsonProperty("available")
	private int available;

	@JsonProperty("unit")
	private String unit;

	public int getAvailable() {
		return available;
	}

	public void setAvailable(int available) {
		this.available = available;
	}

	public String getUnit() {
		return unit;
	}

	public void setUnit(String unit) {
		this.unit = unit;
	}
}

