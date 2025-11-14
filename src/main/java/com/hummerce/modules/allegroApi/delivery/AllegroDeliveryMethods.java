package com.hummerce.modules.allegroApi.delivery;

import java.util.List;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
public class AllegroDeliveryMethods {
	private List<AllegroDeliveryMethod> deliveryMethods;

	public List<AllegroDeliveryMethod> getDeliveryMethods() {
		return deliveryMethods;
	}

	public void setDeliveryMethods(List<AllegroDeliveryMethod> deliveryMethods) {
		this.deliveryMethods = deliveryMethods;
	}

	@Override
	public String toString() {
		return "AllegroDeliveryMethods{" +
				"deliveryMethods=" + deliveryMethods +
				'}';
	}
}
