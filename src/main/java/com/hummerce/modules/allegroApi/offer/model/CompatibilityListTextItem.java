package com.hummerce.modules.allegroApi.offer.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CompatibilityListTextItem extends CompatibilityListItem {
    @JsonProperty("text")
    private String text;

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
