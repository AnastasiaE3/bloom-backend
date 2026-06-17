package com.bloom.backend.dto;

public class NoteDTO {
    private Long id;
    private String date;
    private String content;

    public NoteDTO() {}

    public NoteDTO(Long id, String date, String content) {
        this.id = id;
        this.date = date;
        this.content = content;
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

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
