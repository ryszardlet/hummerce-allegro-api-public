package com.hummerce.modules.allegroApi.offer.model;

import com.fasterxml.jackson.annotation.*;
import com.hummerce.modules.allegroApi.model.ProductSetElementResponsibleProducerRequest;

import java.util.Objects;

@JsonTypeName("ID")
public class ResponsibleProducerId extends ResponsibleProducer {
	public static final String JSON_PROPERTY_TYPE = "type";
	protected String type;

	public static final String JSON_PROPERTY_ID = "id";
	private String id;

	public ResponsibleProducerId() {
	}

	public ResponsibleProducerId type(String type) {
		this.type = type;
		return this;
	}

	/**
	 * Get type
	 *
	 * @return type
	 **/
	@javax.annotation.Nullable
	@JsonProperty(JSON_PROPERTY_TYPE)
	@JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
	public String getType() {
		return type;
	}


	@JsonProperty(JSON_PROPERTY_TYPE)
	@JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
	public void setType(String type) {
		this.type = type;
	}

	public ResponsibleProducerId id(String id) {
		this.id = id;
		return this;
	}

	/**
	 * ID of responsible producer
	 *
	 * @return id
	 **/
	@javax.annotation.Nullable
	@JsonProperty(JSON_PROPERTY_ID)
	@JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
	public String getId() {
		return id;
	}


	@JsonProperty(JSON_PROPERTY_ID)
	@JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
	public void setId(String id) {
		this.id = id;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		ResponsibleProducerId responsibleProducerId = (ResponsibleProducerId) o;
		return Objects.equals(this.type, responsibleProducerId.type) &&
				Objects.equals(this.id, responsibleProducerId.id) &&
				super.equals(o);
	}

	@Override
	public int hashCode() {
		return Objects.hash(type, id, super.hashCode());
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ResponsibleProducerId {\n");
		sb.append("    ").append(toIndentedString(super.toString())).append("\n");
		sb.append("    type: ").append(toIndentedString(type)).append("\n");
		sb.append("    id: ").append(toIndentedString(id)).append("\n");
		sb.append("}");
		return sb.toString();
	}

	private String toIndentedString(Object o) {
		if (o == null) {
			return "null";
		}
		return o.toString().replace("\n", "\n    ");
	}
}