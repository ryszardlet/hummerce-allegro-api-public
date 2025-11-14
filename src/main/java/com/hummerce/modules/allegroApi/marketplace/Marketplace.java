package com.hummerce.modules.allegroApi.marketplace;

import java.util.List;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
public class Marketplace {
	private String id;
	private Languages languages;
	private Currencies currencies;
	private List<Country> shippingCountries;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Languages getLanguages() {
		return languages;
	}

	public void setLanguages(Languages languages) {
		this.languages = languages;
	}

	public Currencies getCurrencies() {
		return currencies;
	}

	public void setCurrencies(Currencies currencies) {
		this.currencies = currencies;
	}

	public List<Country> getShippingCountries() {
		return shippingCountries;
	}

	public void setShippingCountries(List<Country> shippingCountries) {
		this.shippingCountries = shippingCountries;
	}

	@Override
	public String toString() {
		return "Marketplace{" +
				"id='" + id + '\'' +
				", languages=" + languages +
				", currencies=" + currencies +
				", shippingCountries=" + shippingCountries +
				'}';
	}
}
