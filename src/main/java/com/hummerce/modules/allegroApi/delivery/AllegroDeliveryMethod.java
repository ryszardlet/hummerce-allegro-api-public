package com.hummerce.modules.allegroApi.delivery;

import java.util.List;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
public class AllegroDeliveryMethod {
	private String id;
	private String name;
	private String paymentPolicy;
	private boolean allegroEndorsed;
	private ShippingRatesConstraints shippingRatesConstraints;
	private List<String> marketplaces;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<String> getMarketplaces() {
		return marketplaces;
	}

	public void setMarketplaces(List<String> marketplaces) {
		this.marketplaces = marketplaces;
	}

	public String getPaymentPolicy() {
		return paymentPolicy;
	}

	public void setPaymentPolicy(String paymentPolicy) {
		this.paymentPolicy = paymentPolicy;
	}

	public boolean isAllegroEndorsed() {
		return allegroEndorsed;
	}

	public void setAllegroEndorsed(boolean allegroEndorsed) {
		this.allegroEndorsed = allegroEndorsed;
	}

	public ShippingRatesConstraints getShippingRatesConstraints() {
		return shippingRatesConstraints;
	}

	public void setShippingRatesConstraints(ShippingRatesConstraints shippingRatesConstraints) {
		this.shippingRatesConstraints = shippingRatesConstraints;
	}

	@Override
	public String toString() {
		return "AllegroDeliveryMethod{" +
				"id='" + id + '\'' +
				", name='" + name + '\'' +
				", paymentPolicy='" + paymentPolicy + '\'' +
				", allegroEndorsed=" + allegroEndorsed +
				", shippingRatesConstraints=" + shippingRatesConstraints +
				", marketplaces=" + marketplaces +
				'}';
	}
}
