package com.example.doctor_appointment_backend.repository;

import com.example.doctor_appointment_backend.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    boolean existsByDoctor_IdAndAppointmentDateTime(Long doctorId, LocalDateTime dt);
}
