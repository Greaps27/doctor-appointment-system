package com.example.doctor_appointment_backend.service;

import com.example.doctor_appointment_backend.dto.DoctorDTO;
import com.example.doctor_appointment_backend.entity.Doctor;
import com.example.doctor_appointment_backend.exception.NotFoundException;
import com.example.doctor_appointment_backend.repository.DoctorRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class DoctorService {
    private final DoctorRepository repo;
    public DoctorService(DoctorRepository repo) { this.repo = repo; }

    public DoctorDTO create(DoctorDTO dto) {
        Doctor d = new Doctor(dto.getName(), dto.getSpecialty(), dto.getEmail(), dto.getPhone());
        d = repo.save(d);
        return new DoctorDTO(d.getId(), d.getName(), d.getSpecialty(), d.getEmail(), d.getPhone());
    }

    public Page<DoctorDTO> list(Pageable pageable) {
        return repo.findAll(pageable).map(d -> new DoctorDTO(d.getId(), d.getName(), d.getSpecialty(), d.getEmail(), d.getPhone()));
    }

    public DoctorDTO get(Long id) {
        Doctor d = repo.findById(id).orElseThrow(() -> new NotFoundException("Doctor not found"));
        return new DoctorDTO(d.getId(), d.getName(), d.getSpecialty(), d.getEmail(), d.getPhone());
    }

    public DoctorDTO update(Long id, DoctorDTO dto) {
        Doctor d = repo.findById(id).orElseThrow(() -> new NotFoundException("Doctor not found"));
        d.setName(dto.getName()); d.setSpecialty(dto.getSpecialty()); d.setEmail(dto.getEmail()); d.setPhone(dto.getPhone());
        d = repo.save(d);
        return new DoctorDTO(d.getId(), d.getName(), d.getSpecialty(), d.getEmail(), d.getPhone());
    }

    public void delete(Long id) { repo.deleteById(id); }
}
