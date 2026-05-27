package com.bloom.backend.controller;

import com.bloom.backend.model.Note;
import com.bloom.backend.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/notes")
@CrossOrigin(origins = "http://localhost:3000")
public class NoteController {
    
    @Autowired
    private NoteRepository noteRepository;
    
    /**
     * GET /api/notes?date=2026-05-27
     * Retrieves a note for a specific date
     */
    @GetMapping
    public ResponseEntity<?> getNoteByDate(@RequestParam String date) {
        Optional<Note> note = noteRepository.findByDate(date);
        if (note.isPresent()) {
            return ResponseEntity.ok(note.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Note not found for date: " + date);
        }
    }
    
    /**
     * POST /api/notes
     * Creates a new note or updates an existing note for a date
     */
    @PostMapping
    public ResponseEntity<Note> createOrUpdateNote(@RequestBody Note note) {
        if (note.getDate() == null || note.getDate().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
        
        // Check if note for this date already exists
        Optional<Note> existingNote = noteRepository.findByDate(note.getDate());
        
        if (existingNote.isPresent()) {
            // Update existing note
            Note noteToUpdate = existingNote.get();
            noteToUpdate.setContent(note.getContent());
            Note savedNote = noteRepository.save(noteToUpdate);
            return ResponseEntity.ok(savedNote);
        } else {
            // Create new note
            Note newNote = new Note(note.getDate(), note.getContent());
            Note savedNote = noteRepository.save(newNote);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedNote);
        }
    }
    
    /**
     * DELETE /api/notes/{id}
     * Deletes a note by ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteNote(@PathVariable Long id) {
        Optional<Note> note = noteRepository.findById(id);
        if (note.isPresent()) {
            noteRepository.deleteById(id);
            return ResponseEntity.ok("Note deleted successfully");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Note not found with id: " + id);
        }
    }
}
