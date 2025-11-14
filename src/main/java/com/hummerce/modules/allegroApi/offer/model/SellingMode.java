package com.hummerce.modules.allegroApi.offer.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SellingMode {
	@JsonProperty("format")
	private String format;

	@JsonProperty("price")
	private Price price;

	@JsonProperty("minimalPrice")
	private Price minimalPrice;

	@JsonProperty("startingPrice")
	private Price startingPrice;

	public String getFormat() {
		return format;
	}

	public void setFormat(String format) {
		this.format = format;
	}

	public Price getPrice() {
		return price;
	}

	public void setPrice(Price price) {
		this.price = price;
	}

	public Price getMinimalPrice() {
		return minimalPrice;
	}

	public void setMinimalPrice(Price minimalPrice) {
		this.minimalPrice = minimalPrice;
	}

	public Price getStartingPrice() {
		return startingPrice;
	}

	public void setStartingPrice(Price startingPrice) {
		this.startingPrice = startingPrice;
	}
}