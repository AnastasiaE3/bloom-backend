package com.bloom.backend.dto;

public class AppointmentDTO {
    private Long id;
    private String date;
    private String title;
    private String time;
    private RemindersDTO reminders;

    public AppointmentDTO() {
        this.reminders = new RemindersDTO();
    }

    public AppointmentDTO(Long id, String date, String title, String time, RemindersDTO reminders) {
        this.id = id;
        this.date = date;
        this.title = title;
        this.time = time;
        this.reminders = reminders != null ? reminders : new RemindersDTO();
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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public RemindersDTO getReminders() {
        return reminders;
    }

    public void setReminders(RemindersDTO reminders) {
        this.reminders = reminders != null ? reminders : new RemindersDTO();
    }

    public static class RemindersDTO {
        private boolean week;
        private boolean day;
        private boolean min30;

        public RemindersDTO() {
            this.week = false;
            this.day = false;
            this.min30 = false;
        }

        public RemindersDTO(boolean week, boolean day, boolean min30) {
            this.week = week;
            this.day = day;
            this.min30 = min30;
        }

        public boolean isWeek() {
            return week;
        }

        public void setWeek(boolean week) {
            this.week = week;
        }

        public boolean isDay() {
            return day;
        }

        public void setDay(boolean day) {
            this.day = day;
        }

        public boolean isMin30() {
            return min30;
        }

        public void setMin30(boolean min30) {
            this.min30 = min30;
        }
    }
}
