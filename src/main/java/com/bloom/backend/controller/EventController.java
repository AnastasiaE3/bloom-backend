package com.bloom.backend.controller;

import com.bloom.backend.model.Event;
import com.bloom.backend.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/events")
@CrossOrigin(origins = "${CORS_ALLOWED_ORIGINS:http://localhost:3000}")
public class EventController {

    @Autowired
    private EventRepository eventRepository;

    @GetMapping
    @ResponseBody
    public ResponseEntity<List<Event>> getEventsForRange(@RequestParam(required = false) String start,
                                                         @RequestParam(required = false) String end) {
        if (start == null || start.isEmpty() || end == null || end.isEmpty()) {
            return ResponseEntity.ok(Collections.emptyList());
        }
        try {
            LocalDate.parse(start);
            LocalDate.parse(end);
            List<Event> events = eventRepository.findByDateBetween(start, end);
            return ResponseEntity.ok(events);
        } catch (Exception ex) {
            return ResponseEntity.ok(Collections.emptyList());
        }
    }

    @PostMapping
    @ResponseBody
    public ResponseEntity<Event> createEvent(@RequestBody Event event) {
        if (event == null || event.getDay() == null || event.getDay().isEmpty() ||
            event.getStartHour() == null || event.getEndHour() == null ||
            event.getTitle() == null || event.getTitle().isEmpty() ||
            event.getColor() == null || event.getColor().isEmpty()) {
            return ResponseEntity.ok(new Event());
        }

        Event savedEvent = eventRepository.save(event);
        return ResponseEntity.ok(savedEvent);
    }

    @PutMapping("/{id}")
    @ResponseBody
    public ResponseEntity<Event> updateEvent(@PathVariable Long id, @RequestBody Event eventDetails) {
        Optional<Event> eventOptional = eventRepository.findById(id);
        if (!eventOptional.isPresent()) {
            return ResponseEntity.ok(new Event());
        }

        Event existingEvent = eventOptional.get();
        if (eventDetails != null) {
            if (eventDetails.getDay() != null) existingEvent.setDay(eventDetails.getDay());
            if (eventDetails.getStartHour() != null) existingEvent.setStartHour(eventDetails.getStartHour());
            if (eventDetails.getEndHour() != null) existingEvent.setEndHour(eventDetails.getEndHour());
            if (eventDetails.getTitle() != null) existingEvent.setTitle(eventDetails.getTitle());
            if (eventDetails.getColor() != null) existingEvent.setColor(eventDetails.getColor());
        }

        Event updatedEvent = eventRepository.save(existingEvent);
        return ResponseEntity.ok(updatedEvent);
    }

    @DeleteMapping("/{id}")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> deleteEvent(@PathVariable Long id) {
        Optional<Event> event = eventRepository.findById(id);
        if (event.isPresent()) {
            eventRepository.deleteById(id);
        }
        return ResponseEntity.ok(Collections.emptyMap());
    }
}
