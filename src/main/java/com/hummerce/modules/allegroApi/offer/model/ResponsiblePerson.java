package com.hummerce.modules.allegroApi.offer.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.util.Objects;

/**
 * Reference to the responsible person configured using &lt;a href&#x3D;\&quot;https://developer.allegro.pl/documentation#tag/Responsible-persons\&quot;&gt;Responsible Persons API&lt;/a&gt;. Provide either id or name - id will be used if both are provided. Setting this object to null will result in no responsible person assigned to this product.&lt;br/&gt; &lt;b&gt;This property is valid only for the first product in the product set.&lt;/b&gt;
 */
@JsonPropertyOrder({
		ResponsiblePerson.JSON_PROPERTY_ID,
		ResponsiblePerson.JSON_PROPERTY_NAME
})
public class ResponsiblePerson {
	public static final String JSON_PROPERTY_ID = "id";
	private String id;

	public static final String JSON_PROPERTY_NAME = "name";
	private String name;

	public ResponsiblePerson() {
	}

	public ResponsiblePerson id(String id) {
		this.id = id;
		return this;
	}

	/**
	 * Identifier of a responsible person.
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

	public ResponsiblePerson name(String name) {
		this.name = name;
		return this;
	}

	/**
	 * Name of a responsible person. Note that this references name of the person object, not the name in their personal data section.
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
		ResponsiblePerson responsiblePerson = (ResponsiblePerson) o;
		return Objects.equals(this.id, responsiblePerson.id) &&
				Objects.equals(this.name, responsiblePerson.name);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, name);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class ResponsiblePerson {\n");
		sb.append("    id: ").append(toIndentedString(id)).append("\n");
		sb.append("    name: ").append(toIndentedString(name)).append("\n");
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

