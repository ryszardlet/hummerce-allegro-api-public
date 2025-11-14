package com.hummerce.modules.allegroApi.delivery;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
public class ShippingRatesConstraints {
	private boolean allowed;
	private MaxQuantityPerPackage maxQuantityPerPackage;
	private MaxPackageWeight maxPackageWeight;
	private Rate firstItemRate;
	private Rate nextItemRate;
	private ShippingTime shippingTime;

	public boolean isAllowed() {
		return allowed;
	}

	public void setAllowed(boolean allowed) {
		this.allowed = allowed;
	}

	public MaxQuantityPerPackage getMaxQuantityPerPackage() {
		return maxQuantityPerPackage;
	}

	public void setMaxQuantityPerPackage(MaxQuantityPerPackage maxQuantityPerPackage) {
		this.maxQuantityPerPackage = maxQuantityPerPackage;
	}

	public MaxPackageWeight getMaxPackageWeight() {
		return maxPackageWeight;
	}

	public void setMaxPackageWeight(MaxPackageWeight maxPackageWeight) {
		this.maxPackageWeight = maxPackageWeight;
	}

	public Rate getFirstItemRate() {
		return firstItemRate;
	}

	public void setFirstItemRate(Rate firstItemRate) {
		this.firstItemRate = firstItemRate;
	}

	public Rate getNextItemRate() {
		return nextItemRate;
	}

	public void setNextItemRate(Rate nextItemRate) {
		this.nextItemRate = nextItemRate;
	}

	public ShippingTime getShippingTime() {
		return shippingTime;
	}

	public void setShippingTime(ShippingTime shippingTime) {
		this.shippingTime = shippingTime;
	}

	@Override
	public String toString() {
		return "ShippingRatesConstraints{" +
				"allowed=" + allowed +
				", maxQuantityPerPackage=" + maxQuantityPerPackage +
				", maxPackageWeight=" + maxPackageWeight +
				", firstItemRate=" + firstItemRate +
				", nextItemRate=" + nextItemRate +
				", shippingTime=" + shippingTime +
				'}';
	}
}
