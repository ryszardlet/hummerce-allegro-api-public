package com.hummerce.modules.allegroApi.offer.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CompatibilityList {
	@JsonProperty("items")
	@NotNull
	private List<CompatibilityListItem> items;

	public List<CompatibilityListItem> getItems() {
		return items;
	}

	public void setItems(List<CompatibilityListItem> items) {
		this.items = items;
	}
}