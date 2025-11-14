package com.hummerce.modules.allegroApi.marketplace;

import java.util.List;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
public class Languages {
	private List<Language> offerCreation;
	private List<Language> offerDisplay;

	public List<Language> getOfferCreation() {
		return offerCreation;
	}

	public void setOfferCreation(List<Language> offerCreation) {
		this.offerCreation = offerCreation;
	}

	public List<Language> getOfferDisplay() {
		return offerDisplay;
	}

	public void setOfferDisplay(List<Language> offerDisplay) {
		this.offerDisplay = offerDisplay;
	}

	@Override
	public String toString() {
		return "Languages{" +
				"offerCreation=" + offerCreation +
				", offerDisplay=" + offerDisplay +
				'}';
	}
}
