package com.bloom.backend.controller;

import com.bloom.backend.model.Appointment;
import com.bloom.backend.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "http://localhost:3000")
public class AppointmentController {
    
    @Autowired
    private AppointmentRepository appointmentRepository;
    
    /**
     * GET /api/appointments?date=2026-05-27
     * Retrieves all appointments for a specific date
     */
    @GetMapping
    public ResponseEntity<List<Appointment>> getAppointmentsByDate(@RequestParam String date) {
        List<Appointment> appointments = appointmentRepository.findByDate(date);
        return ResponseEntity.ok(appointments);
    }
    
    /**
     * POST /api/appointments
     * Creates a new appointment
     */
    @PostMapping
    public ResponseEntity<Appointment> createAppointment(@RequestBody Appointment appointment) {
        if (appointment.getDate() == null || appointment.getDate().isEmpty() ||
            appointment.getTitle() == null || appointment.getTitle().isEmpty() ||
            appointment.getStartTime() == null || appointment.getStartTime().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
        
        Appointment savedAppointment = appointmentRepository.save(appointment);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedAppointment);
    }
    
    /**
     * PUT /api/appointments/{id}
     * Updates an existing appointment
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateAppointment(@PathVariable Long id, @RequestBody Appointment appointmentDetails) {
        Optional<Appointment> appointmentOptional = appointmentRepository.findById(id);
        
        if (!appointmentOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Appointment not found with id: " + id);
        }
        
        Appointment appointment = appointmentOptional.get();
        appointment.setDate(appointmentDetails.getDate());
        appointment.setTitle(appointmentDetails.getTitle());
        appointment.setStartTime(appointmentDetails.getStartTime());
        appointment.setReminderWeekBefore(appointmentDetails.isReminderWeekBefore());
        appointment.setReminderDayBefore(appointmentDetails.isReminderDayBefore());
        appointment.setReminder30MinBefore(appointmentDetails.isReminder30MinBefore());
        
        Appointment updatedAppointment = appointmentRepository.save(appointment);
        return ResponseEntity.ok(updatedAppointment);
    }
    
    /**
     * DELETE /api/appointments/{id}
     * Deletes an appointment
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAppointment(@PathVariable Long id) {
        Optional<Appointment> appointment = appointmentRepository.findById(id);
        
        if (!appointment.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Appointment not found with id: " + id);
        }
        
        appointmentRepository.deleteById(id);
        return ResponseEntity.ok("Appointment deleted successfully");
    }
}
