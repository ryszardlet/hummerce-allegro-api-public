package com.hummerce.modules.allegroApi.offer.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Delivery {
	@JsonProperty("handlingTime")
	private String handlingTime;

	@JsonProperty("shippingRates")
	private ShippingRates shippingRates;

	@JsonProperty("additionalInfo")
	private String additionalInfo;

	@JsonProperty("shipmentDate")
	private Instant shipmentDate;

	public String getHandlingTime() {
		return handlingTime;
	}

	public void setHandlingTime(String handlingTime) {
		this.handlingTime = handlingTime;
	}

	public ShippingRates getShippingRates() {
		return shippingRates;
	}

	public void setShippingRates(ShippingRates shippingRates) {
		this.shippingRates = shippingRates;
	}

	public String getAdditionalInfo() {
		return additionalInfo;
	}

	public void setAdditionalInfo(String additionalInfo) {
		this.additionalInfo = additionalInfo;
	}

	public Instant getShipmentDate() {
		return shipmentDate;
	}

	public void setShipmentDate(Instant shipmentDate) {
		this.shipmentDate = shipmentDate;
	}
}