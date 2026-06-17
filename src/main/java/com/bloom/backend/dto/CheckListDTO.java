package com.bloom.backend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.List;

public class CheckListDTO {
    private Long id;
    private String date;
    private String name;
    private List<CheckListItemDTO> items;

    public CheckListDTO() {
        this.items = new ArrayList<>();
    }

    public CheckListDTO(Long id, String date, String name, List<CheckListItemDTO> items) {
        this.id = id;
        this.date = date;
        this.name = name;
        this.items = items != null ? items : new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<CheckListItemDTO> getItems() {
        return items;
    }

    public void setItems(List<CheckListItemDTO> items) {
        this.items = items != null ? items : new ArrayList<>();
    }

    public static class CheckListItemDTO {
        private Long id;
        @JsonProperty("text")
        private String content;
        private boolean checked;

        public CheckListItemDTO() {
            this.checked = false;
        }

        public CheckListItemDTO(Long id, String content, boolean checked) {
            this.id = id;
            this.content = content;
            this.checked = checked;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public boolean isChecked() {
            return checked;
        }

        public void setChecked(boolean checked) {
            this.checked = checked;
        }
    }
}
