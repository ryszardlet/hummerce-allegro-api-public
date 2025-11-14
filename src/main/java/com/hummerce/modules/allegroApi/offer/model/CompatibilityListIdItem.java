package com.hummerce.modules.allegroApi.offer.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class CompatibilityListIdItem extends CompatibilityListItem {
    @JsonProperty("id")
    private String id;
    @JsonProperty("text")
    private String text;
    @JsonProperty("additionalInfo")
    private List<CompatibilityListIdItemAdditionalInfo> additionalInfo;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public List<CompatibilityListIdItemAdditionalInfo> getAdditionalInfo() {
        return additionalInfo;
    }

    public void setAdditionalInfo(List<CompatibilityListIdItemAdditionalInfo> additionalInfo) {
        this.additionalInfo = additionalInfo;
    }
}
