package com.example.doctor_appointment_backend.controller;

import com.example.doctor_appointment_backend.dto.PatientDTO;
import com.example.doctor_appointment_backend.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/patients")
public class PatientController {
    private final PatientService service;
    public PatientController(PatientService service) { this.service = service; }

    @PostMapping
    public PatientDTO create(@Valid @RequestBody PatientDTO dto) { return service.create(dto); }

    @GetMapping
    public Page<PatientDTO> list(@RequestParam(defaultValue = "0") int page,
                                 @RequestParam(defaultValue = "10") int size) {
        return service.list(PageRequest.of(page, size, Sort.by("id").descending()));
    }

    @GetMapping("/{id}") public PatientDTO get(@PathVariable Long id) { return service.get(id); }
    @PutMapping("/{id}") public PatientDTO update(@PathVariable Long id, @Valid @RequestBody PatientDTO dto) { return service.update(id, dto); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}
