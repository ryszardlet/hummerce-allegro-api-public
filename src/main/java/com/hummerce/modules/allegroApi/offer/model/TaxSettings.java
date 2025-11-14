package com.hummerce.modules.allegroApi.offer.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.constraints.NotNull;
import java.util.List;
/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TaxSettings {
	@JsonProperty("rates")
	@NotNull
	private List<TaxRate> rates;

	@JsonProperty("subject")
	private String subject;

	@JsonProperty("exemption")
	private String exemption;

	public List<TaxRate> getRates() {
		return rates;
	}

	public void setRates(List<TaxRate> rates) {
		this.rates = rates;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getExemption() {
		return exemption;
	}

	public void setExemption(String exemption) {
		this.exemption = exemption;
	}
}