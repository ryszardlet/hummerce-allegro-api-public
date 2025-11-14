package com.hummerce.modules.allegroApi.offer.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AfterSalesServices {
	@JsonProperty("impliedWarranty")
	private NamedEntity impliedWarranty;

	@JsonProperty("returnPolicy")
	private NamedEntity returnPolicy;

	@JsonProperty("warranty")
	private NamedEntity warranty;

	public NamedEntity getImpliedWarranty() {
		return impliedWarranty;
	}

	public void setImpliedWarranty(NamedEntity impliedWarranty) {
		this.impliedWarranty = impliedWarranty;
	}

	public NamedEntity getReturnPolicy() {
		return returnPolicy;
	}

	public void setReturnPolicy(NamedEntity returnPolicy) {
		this.returnPolicy = returnPolicy;
	}

	public NamedEntity getWarranty() {
		return warranty;
	}

	public void setWarranty(NamedEntity warranty) {
		this.warranty = warranty;
	}
}