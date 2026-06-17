package com.bloom.backend.dto;

import com.bloom.backend.model.Note;

public class NoteConverter {

    public static NoteDTO toDTO(Note note) {
        if (note == null) {
            return new NoteDTO();
        }

        return new NoteDTO(
            note.getId(),
            note.getDate(),
            note.getContent()
        );
    }

    public static Note toEntity(NoteDTO dto) {
        if (dto == null) {
            return new Note();
        }

        Note note = new Note();
        note.setId(dto.getId());
        note.setDate(dto.getDate());
        note.setContent(dto.getContent());

        return note;
    }
}
