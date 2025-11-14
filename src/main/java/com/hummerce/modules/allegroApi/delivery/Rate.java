package com.hummerce.modules.allegroApi.delivery;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
public class Rate {
	private String min;
	private String max;
	private String currency;

	public String getMin() {
		return min;
	}

	public void setMin(String min) {
		this.min = min;
	}

	public String getMax() {
		return max;
	}

	public void setMax(String max) {
		this.max = max;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	@Override
	public String toString() {
		return "Rate{" +
				"min='" + min + '\'' +
				", max='" + max + '\'' +
				", currency='" + currency + '\'' +
				'}';
	}
}
