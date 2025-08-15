package com.example.doctor_appointment_backend.service;

import com.example.doctor_appointment_backend.dto.AppointmentRequest;
import com.example.doctor_appointment_backend.dto.AppointmentResponse;
import com.example.doctor_appointment_backend.entity.Appointment;
import com.example.doctor_appointment_backend.entity.Doctor;
import com.example.doctor_appointment_backend.entity.Patient;
import com.example.doctor_appointment_backend.exception.ConflictException;
import com.example.doctor_appointment_backend.exception.NotFoundException;
import com.example.doctor_appointment_backend.repository.AppointmentRepository;
import com.example.doctor_appointment_backend.repository.DoctorRepository;
import com.example.doctor_appointment_backend.repository.PatientRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class AppointmentService {
    private final AppointmentRepository apptRepo;
    private final DoctorRepository doctorRepo;
    private final PatientRepository patientRepo;

    public AppointmentService(AppointmentRepository apptRepo, DoctorRepository doctorRepo, PatientRepository patientRepo) {
        this.apptRepo = apptRepo; this.doctorRepo = doctorRepo; this.patientRepo = patientRepo;
    }

    @Transactional
    public AppointmentResponse book(AppointmentRequest req) {
        Doctor doctor = doctorRepo.findById(req.getDoctorId()).orElseThrow(() -> new NotFoundException("Doctor not found"));
        Patient patient = patientRepo.findById(req.getPatientId()).orElseThrow(() -> new NotFoundException("Patient not found"));

        LocalDateTime dt = req.getAppointmentDateTime();
        if (dt.isBefore(LocalDateTime.now())) throw new ConflictException("Appointment must be in the future");

        if (apptRepo.existsByDoctor_IdAndAppointmentDateTime(doctor.getId(), dt))
            throw new ConflictException("Doctor already booked at this time");

        Appointment saved = apptRepo.save(new Appointment(doctor, patient, dt));
        return new AppointmentResponse(saved.getId(), doctor.getId(), patient.getId(), saved.getAppointmentDateTime(), saved.getStatus().name());
    }

    public Page<AppointmentResponse> list(Pageable pageable) {
        return apptRepo.findAll(pageable).map(a -> new AppointmentResponse(
                a.getId(), a.getDoctor().getId(), a.getPatient().getId(), a.getAppointmentDateTime(), a.getStatus().name()));
    }

    public AppointmentResponse get(Long id) {
        Appointment a = apptRepo.findById(id).orElseThrow(() -> new NotFoundException("Appointment not found"));
        return new AppointmentResponse(a.getId(), a.getDoctor().getId(), a.getPatient().getId(), a.getAppointmentDateTime(), a.getStatus().name());
    }

    @Transactional
    public void cancel(Long id) {
        Appointment a = apptRepo.findById(id).orElseThrow(() -> new NotFoundException("Appointment not found"));
        a.setStatus(Appointment.Status.CANCELED);
        apptRepo.save(a);
    }
}
