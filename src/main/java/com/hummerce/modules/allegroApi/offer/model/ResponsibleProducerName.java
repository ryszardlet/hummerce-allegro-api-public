package com.hummerce.modules.allegroApi.offer.model;

import com.fasterxml.jackson.annotation.*;

import java.util.Objects;

@JsonTypeName("NAME")
public class ResponsibleProducerName extends ResponsibleProducer {
	public static final String JSON_PROPERTY_TYPE = "type";
	protected String type;

	public static final String JSON_PROPERTY_NAME = "name";
	private String name;

	public ResponsibleProducerName() {

	}

	public ResponsibleProducerName type(String type) {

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

	public ResponsibleProducerName name(String name) {
		this.name = name;
		return this;
	}

	/**
	 * Name of responsible producer. NOTE: This refers to the &lt;code&gt;name&lt;/code&gt; property and not the &lt;code&gt;producerData.tradeName&lt;/code&gt; property of responsible producer defined using &lt;a href&#x3D;\&quot;https://developer.allegro.pl/documentation#tag/Responsible-producers\&quot;&gt;Responsible Producers API&lt;/a&gt;.
	 *
	 * @return name
	 **/
	@javax.annotation.Nullable
	@JsonProperty(JSON_PROPERTY_NAME)
	@JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
	public String getName() {
		return name;
	}

	@JsonProperty(JSON_PROPERTY_NAME)
	@JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
	public void setName(String name) {
		this.name = name;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		ResponsibleProducerName productSetElementResponsibleProducerNameRequest = (ResponsibleProducerName) o;
		return Objects.equals(this.type, productSetElementResponsibleProducerNameRequest.type) &&
				Objects.equals(this.name, productSetElementResponsibleProducerNameRequest.name) &&
				super.equals(o);
	}

	@Override
	public int hashCode() {
		return Objects.hash(type, name, super.hashCode());
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ProductSetElementResponsibleProducerNameRequest {\n");
		sb.append("    ").append(toIndentedString(super.toString())).append("\n");
		sb.append("    type: ").append(toIndentedString(type)).append("\n");
		sb.append("    name: ").append(toIndentedString(name)).append("\n");
		sb.append("}");
		return sb.toString();
	}

	/**
	 * Convert the given object to string with each line indented by 4 spaces
	 * (except the first line).
	 */
	private String toIndentedString(Object o) {
		if (o == null) {
			return "null";
		}
		return o.toString().replace("\n", "\n    ");
	}
}