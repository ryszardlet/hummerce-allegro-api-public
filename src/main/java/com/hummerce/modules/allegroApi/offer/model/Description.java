package com.hummerce.modules.allegroApi.offer.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Description {
	@JsonProperty("sections")
	private List<DescriptionSection> sections;

	public List<DescriptionSection> getSections() {
		return sections;
	}

	public void setSections(List<DescriptionSection> sections) {
		this.sections = sections;
	}
}
