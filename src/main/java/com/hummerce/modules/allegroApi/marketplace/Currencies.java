package com.hummerce.modules.allegroApi.marketplace;

import java.util.List;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
public class Currencies {
	private Currency base;
	private List<Currency> additional;

	public Currency getBase() {
		return base;
	}

	public void setBase(Currency base) {
		this.base = base;
	}

	@Override
	public String toString() {
		return "Currencies{" +
				"base=" + base +
				", additional=" + additional +
				'}';
	}
}
