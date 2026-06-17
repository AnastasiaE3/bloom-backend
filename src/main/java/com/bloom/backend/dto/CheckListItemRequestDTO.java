package com.bloom.backend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CheckListItemRequestDTO {
    @JsonProperty("text")
    private String text;
    
    private Boolean checked;

    public CheckListItemRequestDTO() {}

    public CheckListItemRequestDTO(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public Boolean getChecked() {
        return checked;
    }

    public void setChecked(Boolean checked) {
        this.checked = checked;
    }
}
