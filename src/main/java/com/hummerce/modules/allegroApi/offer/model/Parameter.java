package com.hummerce.modules.allegroApi.offer.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * @author <a href="mailto:ryszard@best.net.pl">Ryszard Łęt</a>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Parameter {
	@JsonProperty("id")
	private String id;

	@JsonProperty("name")
	private String name;

	@JsonProperty("rangeValue")
	private RangeValue rangeValue;

	@JsonProperty("values")
	private List<String> values;

	@JsonProperty("valuesIds")
	private List<String> valuesIds;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public RangeValue getRangeValue() {
		return rangeValue;
	}

	public void setRangeValue(RangeValue rangeValue) {
		this.rangeValue = rangeValue;
	}

	public List<String> getValues() {
		return values;
	}

	public void setValues(List<String> values) {
		this.values = values;
	}

	public List<String> getValuesIds() {
		return valuesIds;
	}

	public void setValuesIds(List<String> valuesIds) {
		this.valuesIds = valuesIds;
	}
}
