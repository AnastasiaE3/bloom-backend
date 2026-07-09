package com.bloom.backend.controller;

import com.bloom.backend.dto.NoteConverter;
import com.bloom.backend.dto.NoteDTO;
import com.bloom.backend.model.Note;
import com.bloom.backend.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/notes")
@CrossOrigin(origins = "${CORS_ALLOWED_ORIGINS:http://localhost:3000}")
public class NoteController {
    
    @Autowired
    private NoteRepository noteRepository;
    
    /**
     * GET /api/notes?date=2026-05-27
     * Retrieves a note for a specific date
     */
    @GetMapping
    @ResponseBody
    public ResponseEntity<NoteDTO> getNoteByDate(@RequestParam(required = false) String date) {
        if (date == null || date.isEmpty()) {
            return ResponseEntity.ok(new NoteDTO());
        }
        Optional<Note> note = noteRepository.findByDate(date);
        NoteDTO dto = note.map(NoteConverter::toDTO).orElse(new NoteDTO());
        return ResponseEntity.ok(dto);
    }
    
    /**
     * POST /api/notes
     * Creates a new note or updates an existing note for a date
     */
    @PostMapping
    @ResponseBody
    public ResponseEntity<NoteDTO> createOrUpdateNote(@RequestBody NoteDTO noteDTO) {
        if (noteDTO == null || noteDTO.getDate() == null || noteDTO.getDate().isEmpty()) {
            return ResponseEntity.ok(new NoteDTO());
        }
        
        Optional<Note> existingNote = noteRepository.findByDate(noteDTO.getDate());
        Note note;
        if (existingNote.isPresent()) {
            note = existingNote.get();
            note.setContent(noteDTO.getContent());
        } else {
            note = new Note(noteDTO.getDate(), noteDTO.getContent());
        }
        
        Note savedNote = noteRepository.save(note);
        NoteDTO resultDTO = NoteConverter.toDTO(savedNote);
        return ResponseEntity.ok(resultDTO);
    }
    
    /**
     * DELETE /api/notes/{id}
     * Deletes a note by ID
     */
    @DeleteMapping("/{id}")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> deleteNote(@PathVariable Long id) {
        Optional<Note> note = noteRepository.findById(id);
        if (note.isPresent()) {
            noteRepository.deleteById(id);
        }
        return ResponseEntity.ok(Collections.emptyMap());
    }
}
