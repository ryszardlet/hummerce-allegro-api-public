package com.hummerce.modules.allegroApi.offer.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdditionalMarketplace {
	@JsonProperty("sellingMode")
	private AdditionalMarketplaceSellingMode sellingMode;

	public AdditionalMarketplaceSellingMode getSellingMode() {
		return sellingMode;
	}

	public void setSellingMode(AdditionalMarketplaceSellingMode sellingMode) {
		this.sellingMode = sellingMode;
	}
}