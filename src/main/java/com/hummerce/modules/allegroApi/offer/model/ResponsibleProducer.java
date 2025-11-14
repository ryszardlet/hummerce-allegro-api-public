package com.hummerce.modules.allegroApi.offer.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.constraints.NotNull;
import java.util.Objects;

public abstract class ResponsibleProducer {
	public static final String JSON_PROPERTY_TYPE = "type";

	@JsonProperty(JSON_PROPERTY_TYPE)
	@NotNull
	private String type;

	protected ResponsibleProducer(String type) {
		this.type = type;
	}

	protected ResponsibleProducer() {
	}

	@JsonProperty(JSON_PROPERTY_TYPE)
	public String getType() {
		return type;
	}

	@JsonProperty(JSON_PROPERTY_TYPE)
	public void setType(String type) {
		this.type = type;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		ResponsibleProducer responsibleProducer = (ResponsibleProducer) o;
		return Objects.equals(this.type, responsibleProducer.type);
	}
}