package com.example.doctor_appointment_backend.service;

import com.example.doctor_appointment_backend.dto.PatientDTO;
import com.example.doctor_appointment_backend.entity.Patient;
import com.example.doctor_appointment_backend.exception.NotFoundException;
import com.example.doctor_appointment_backend.repository.PatientRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class PatientService {
    private final PatientRepository repo;
    public PatientService(PatientRepository repo) { this.repo = repo; }

    public PatientDTO create(PatientDTO dto) {
        Patient p = new Patient(dto.getName(), dto.getEmail(), dto.getPhone(), dto.getDateOfBirth());
        p = repo.save(p);
        return new PatientDTO(p.getId(), p.getName(), p.getEmail(), p.getPhone(), p.getDateOfBirth());
    }

    public Page<PatientDTO> list(Pageable pageable) {
        return repo.findAll(pageable).map(p -> new PatientDTO(p.getId(), p.getName(), p.getEmail(), p.getPhone(), p.getDateOfBirth()));
    }

    public PatientDTO get(Long id) {
        Patient p = repo.findById(id).orElseThrow(() -> new NotFoundException("Patient not found"));
        return new PatientDTO(p.getId(), p.getName(), p.getEmail(), p.getPhone(), p.getDateOfBirth());
    }

    public PatientDTO update(Long id, PatientDTO dto) {
        Patient p = repo.findById(id).orElseThrow(() -> new NotFoundException("Patient not found"));
        p.setName(dto.getName()); p.setEmail(dto.getEmail()); p.setPhone(dto.getPhone()); p.setDateOfBirth(dto.getDateOfBirth());
        p = repo.save(p);
        return new PatientDTO(p.getId(), p.getName(), p.getEmail(), p.getPhone(), p.getDateOfBirth());
    }

    public void delete(Long id) { repo.deleteById(id); }
}
