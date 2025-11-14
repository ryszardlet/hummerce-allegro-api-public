package com.hummerce.modules.allegroApi.delivery;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
public class MaxPackageWeight {
	private boolean supported;

	public boolean isSupported() {
		return supported;
	}

	public void setSupported(boolean supported) {
		this.supported = supported;
	}

	@Override
	public String toString() {
		return "MaxPackageWeight{" +
				"supported=" + supported +
				'}';
	}
}
