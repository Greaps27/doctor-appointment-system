package com.example.doctor_appointment_backend.controller;

import com.example.doctor_appointment_backend.dto.DoctorDTO;
import com.example.doctor_appointment_backend.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/doctors")
public class DoctorController {
    private final DoctorService service;
    public DoctorController(DoctorService service) { this.service = service; }

    @PostMapping
    public DoctorDTO create(@Valid @RequestBody DoctorDTO dto) { return service.create(dto); }

    @GetMapping
    public Page<DoctorDTO> list(@RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size) {
        return service.list(PageRequest.of(page, size, Sort.by("id").descending()));
    }

    @GetMapping("/{id}") public DoctorDTO get(@PathVariable Long id) { return service.get(id); }
    @PutMapping("/{id}") public DoctorDTO update(@PathVariable Long id, @Valid @RequestBody DoctorDTO dto) { return service.update(id, dto); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}
