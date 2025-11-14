package com.hummerce.modules.allegroApi.offer.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.openapitools.jackson.nullable.JsonNullable;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductSetItem {
	@JsonProperty("product")
	private Product product;

	@JsonProperty("quantity")
	private Quantity quantity;

	@JsonProperty("responsiblePerson")
	private ResponsiblePerson responsiblePerson;

	@JsonProperty("responsibleProducer")
	private ResponsibleProducer responsibleProducer;

	@JsonProperty("safetyInformation")
	private SafetyInformation safetyInformation;

	@JsonProperty("marketedBeforeGPSRObligation")
	private Boolean marketedBeforeGPSRObligation;

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public Quantity getQuantity() {
		return quantity;
	}

	public void setQuantity(Quantity quantity) {
		this.quantity = quantity;
	}

	public ResponsiblePerson getResponsiblePerson() {
		return responsiblePerson;
	}

	public void setResponsiblePerson(ResponsiblePerson responsiblePerson) {
		this.responsiblePerson = responsiblePerson;
	}

	public ResponsibleProducer getResponsibleProducer() {
		return responsibleProducer;
	}

	public void setResponsibleProducer(ResponsibleProducer responsibleProducer) {
		this.responsibleProducer = responsibleProducer;
	}

	public SafetyInformation getSafetyInformation() {
		return safetyInformation;
	}

	public void setSafetyInformation(SafetyInformation safetyInformation) {
		this.safetyInformation = safetyInformation;
	}

	public Boolean getMarketedBeforeGPSRObligation() {
		return marketedBeforeGPSRObligation;
	}

	public void setMarketedBeforeGPSRObligation(Boolean marketedBeforeGPSRObligation) {
		this.marketedBeforeGPSRObligation = marketedBeforeGPSRObligation;
	}
}
