package com.example.doctor_appointment_backend.dto;

import java.time.LocalDateTime;

public class AppointmentResponse {
    private Long id;
    private Long doctorId;
    private Long patientId;
    private LocalDateTime appointmentDateTime;
    private String status;

    public AppointmentResponse() {}
    public AppointmentResponse(Long id, Long doctorId, Long patientId, LocalDateTime appointmentDateTime, String status) {
        this.id = id; this.doctorId = doctorId; this.patientId = patientId; this.appointmentDateTime = appointmentDateTime; this.status = status;
    }

    // getters & setters...
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }
    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }
    public LocalDateTime getAppointmentDateTime() { return appointmentDateTime; }
    public void setAppointmentDateTime(LocalDateTime appointmentDateTime) { this.appointmentDateTime = appointmentDateTime; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
