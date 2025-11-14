package com.hummerce.modules.allegroApi.offer.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.hummerce.modules.allegroApi.model.DescriptionSectionItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * DescriptionSection
 */
@JsonPropertyOrder({
  DescriptionSection.JSON_PROPERTY_ITEMS
})
public class DescriptionSection {
  public static final String JSON_PROPERTY_ITEMS = "items";
  private List<DescriptionSectionItem> items;

	public DescriptionSection() {
	}

  public DescriptionSection items(List<DescriptionSectionItem> items) {
    this.items = items;
    return this;
  }

  public DescriptionSection addItemsItem(DescriptionSectionItem itemsItem) {
    if (this.items == null) {
      this.items = new ArrayList<>();
    }
    this.items.add(itemsItem);
    return this;
  }

   /**
   * Get items
   * @return items
  **/
  @javax.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ITEMS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public List<DescriptionSectionItem> getItems() {
    return items;
  }


  @JsonProperty(JSON_PROPERTY_ITEMS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setItems(List<DescriptionSectionItem> items) {
    this.items = items;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DescriptionSection descriptionSection = (DescriptionSection) o;
    return Objects.equals(this.items, descriptionSection.items);
  }

  @Override
  public int hashCode() {
    return Objects.hash(items);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DescriptionSection {\n");
    sb.append("    items: ").append(toIndentedString(items)).append("\n");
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

