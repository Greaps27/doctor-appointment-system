package com.example.doctor_appointment_backend.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public class AppointmentRequest {
    @NotNull private Long doctorId;
    @NotNull private Long patientId;
    @NotNull private LocalDateTime appointmentDateTime;

    public AppointmentRequest() {}
    public AppointmentRequest(Long doctorId, Long patientId, LocalDateTime appointmentDateTime) {
        this.doctorId = doctorId; this.patientId = patientId; this.appointmentDateTime = appointmentDateTime;
    }

    // getters & setters...
    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }
    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }
    public LocalDateTime getAppointmentDateTime() { return appointmentDateTime; }
    public void setAppointmentDateTime(LocalDateTime appointmentDateTime) { this.appointmentDateTime = appointmentDateTime; }
}
