package com.hummerce.modules.allegroApi.offer.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Discounts {
	@JsonProperty("wholesalePriceList")
	private NamedEntity wholesalePriceList;

	public NamedEntity getWholesalePriceList() {
		return wholesalePriceList;
	}

	public void setWholesalePriceList(NamedEntity wholesalePriceList) {
		this.wholesalePriceList = wholesalePriceList;
	}
}
