package com.hummerce.modules.allegroApi.delivery;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
public class ShippingTime {
	private Time defaultTime;
	private boolean customizable;

	public Time getDefaultTime() {
		return defaultTime;
	}

	public void setDefaultTime(Time defaultTime) {
		this.defaultTime = defaultTime;
	}

	public boolean isCustomizable() {
		return customizable;
	}

	public void setCustomizable(boolean customizable) {
		this.customizable = customizable;
	}

	@Override
	public String toString() {
		return "ShippingTime{" +
				"defaultTime=" + defaultTime +
				", customizable=" + customizable +
				'}';
	}
}
