package com.bloom.backend.controller;

import com.bloom.backend.dto.AppointmentConverter;
import com.bloom.backend.dto.AppointmentDTO;
import com.bloom.backend.model.Appointment;
import com.bloom.backend.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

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
    @ResponseBody
    public ResponseEntity<List<AppointmentDTO>> getAppointmentsByDate(@RequestParam(required = false) String date) {
        if (date == null || date.isEmpty()) {
            return ResponseEntity.ok(Collections.emptyList());
        }
        List<Appointment> appointments = appointmentRepository.findByDate(date);
        List<AppointmentDTO> dtos = appointments.stream()
            .map(AppointmentConverter::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
    
    /**
     * POST /api/appointments
     * Creates a new appointment
     */
    @PostMapping
    @ResponseBody
    public ResponseEntity<AppointmentDTO> createAppointment(@RequestBody AppointmentDTO appointmentDTO) {
        if (appointmentDTO == null || appointmentDTO.getDate() == null || appointmentDTO.getDate().isEmpty() ||
            appointmentDTO.getTitle() == null || appointmentDTO.getTitle().isEmpty() ||
            appointmentDTO.getTime() == null || appointmentDTO.getTime().isEmpty()) {
            return ResponseEntity.ok(new AppointmentDTO());
        }
        
        Appointment appointment = AppointmentConverter.toEntity(appointmentDTO);
        Appointment savedAppointment = appointmentRepository.save(appointment);
        AppointmentDTO resultDTO = AppointmentConverter.toDTO(savedAppointment);
        return ResponseEntity.ok(resultDTO);
    }
    
    /**
     * PUT /api/appointments/{id}
     * Updates an existing appointment
     */
    @PutMapping("/{id}")
    @ResponseBody
    public ResponseEntity<AppointmentDTO> updateAppointment(@PathVariable Long id, @RequestBody AppointmentDTO appointmentDTO) {
        Optional<Appointment> appointmentOptional = appointmentRepository.findById(id);
        if (!appointmentOptional.isPresent()) {
            return ResponseEntity.ok(new AppointmentDTO());
        }
        
        Appointment appointment = appointmentOptional.get();
        if (appointmentDTO != null) {
            appointment.setDate(appointmentDTO.getDate());
            appointment.setTitle(appointmentDTO.getTitle());
            appointment.setStartTime(appointmentDTO.getTime());
            if (appointmentDTO.getReminders() != null) {
                appointment.setReminderWeekBefore(appointmentDTO.getReminders().isWeek());
                appointment.setReminderDayBefore(appointmentDTO.getReminders().isDay());
                appointment.setReminder30MinBefore(appointmentDTO.getReminders().isMin30());
            }
        }
        
        Appointment updatedAppointment = appointmentRepository.save(appointment);
        AppointmentDTO resultDTO = AppointmentConverter.toDTO(updatedAppointment);
        return ResponseEntity.ok(resultDTO);
    }
    
    /**
     * DELETE /api/appointments/{id}
     * Deletes an appointment
     */
    @DeleteMapping("/{id}")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> deleteAppointment(@PathVariable Long id) {
        Optional<Appointment> appointment = appointmentRepository.findById(id);
        if (appointment.isPresent()) {
            appointmentRepository.deleteById(id);
        }
        return ResponseEntity.ok(Collections.emptyMap());
    }
}
