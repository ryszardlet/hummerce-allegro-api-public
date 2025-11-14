package com.hummerce.modules.allegroApi.offer.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class B2B {
	@JsonProperty("buyableOnlyByBusiness")
	private boolean buyableOnlyByBusiness;

	public boolean isBuyableOnlyByBusiness() {
		return buyableOnlyByBusiness;
	}

	public void setBuyableOnlyByBusiness(boolean buyableOnlyByBusiness) {
		this.buyableOnlyByBusiness = buyableOnlyByBusiness;
	}
}