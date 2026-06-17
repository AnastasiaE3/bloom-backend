package com.bloom.backend.dto;

import com.bloom.backend.model.Appointment;

public class AppointmentConverter {
    
    public static AppointmentDTO toDTO(Appointment appointment) {
        if (appointment == null) {
            return new AppointmentDTO();
        }
        
        AppointmentDTO.RemindersDTO reminders = new AppointmentDTO.RemindersDTO(
            appointment.isReminderWeekBefore(),
            appointment.isReminderDayBefore(),
            appointment.isReminder30MinBefore()
        );
        
        return new AppointmentDTO(
            appointment.getId(),
            appointment.getDate(),
            appointment.getTitle(),
            appointment.getStartTime(),
            reminders
        );
    }
    
    public static Appointment toEntity(AppointmentDTO dto) {
        if (dto == null) {
            return new Appointment();
        }
        
        Appointment appointment = new Appointment();
        appointment.setId(dto.getId());
        appointment.setDate(dto.getDate());
        appointment.setTitle(dto.getTitle());
        appointment.setStartTime(dto.getTime());
        
        if (dto.getReminders() != null) {
            appointment.setReminderWeekBefore(dto.getReminders().isWeek());
            appointment.setReminderDayBefore(dto.getReminders().isDay());
            appointment.setReminder30MinBefore(dto.getReminders().isMin30());
        }
        
        return appointment;
    }
}
