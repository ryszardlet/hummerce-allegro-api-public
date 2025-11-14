package com.hummerce.modules.allegroApi.delivery;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
public class MaxQuantityPerPackage {
	private int max;

	public int getMax() {
		return max;
	}

	public void setMax(int max) {
		this.max = max;
	}

	@Override
	public String toString() {
		return "MaxQuantityPerPackage{" +
				"max=" + max +
				'}';
	}
}
