package com.bloom.backend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "appointments")
public class Appointment {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String date;
    
    @Column(nullable = false)
    private String title;
    
    @Column(nullable = false)
    private String startTime;
    
    @Column(nullable = false)
    private boolean reminderWeekBefore;
    
    @Column(nullable = false)
    private boolean reminderDayBefore;
    
    @Column(nullable = false)
    private boolean reminder30MinBefore;
    
    @Column(nullable = false)
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
    
    // Constructors
    public Appointment() {}
    
    public Appointment(String date, String title, String startTime) {
        this.date = date;
        this.title = title;
        this.startTime = startTime;
        this.reminderWeekBefore = false;
        this.reminderDayBefore = false;
        this.reminder30MinBefore = false;
    }
    
    // Getters and Setters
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
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getStartTime() {
        return startTime;
    }
    
    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }
    
    public boolean isReminderWeekBefore() {
        return reminderWeekBefore;
    }
    
    public void setReminderWeekBefore(boolean reminderWeekBefore) {
        this.reminderWeekBefore = reminderWeekBefore;
    }
    
    public boolean isReminderDayBefore() {
        return reminderDayBefore;
    }
    
    public void setReminderDayBefore(boolean reminderDayBefore) {
        this.reminderDayBefore = reminderDayBefore;
    }
    
    public boolean isReminder30MinBefore() {
        return reminder30MinBefore;
    }
    
    public void setReminder30MinBefore(boolean reminder30MinBefore) {
        this.reminder30MinBefore = reminder30MinBefore;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
