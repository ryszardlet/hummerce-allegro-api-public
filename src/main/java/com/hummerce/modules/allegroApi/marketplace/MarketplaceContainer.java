package com.hummerce.modules.allegroApi.marketplace;

import java.util.List;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
public class MarketplaceContainer {
	private List<Marketplace> marketplaces;

	public List<Marketplace> getMarketplaces() {
		return marketplaces;
	}

	public void setMarketplaces(List<Marketplace> marketplaces) {
		this.marketplaces = marketplaces;
	}
}
