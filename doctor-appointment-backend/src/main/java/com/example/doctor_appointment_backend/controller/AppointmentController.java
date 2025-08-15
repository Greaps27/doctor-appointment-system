package com.example.doctor_appointment_backend.controller;

import com.example.doctor_appointment_backend.dto.AppointmentRequest;
import com.example.doctor_appointment_backend.dto.AppointmentResponse;
import com.example.doctor_appointment_backend.service.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {
    private final AppointmentService service;
    public AppointmentController(AppointmentService service) { this.service = service; }

    @PostMapping public AppointmentResponse book(@Valid @RequestBody AppointmentRequest req) { return service.book(req); }

    @GetMapping
    public Page<AppointmentResponse> list(@RequestParam(defaultValue = "0") int page,
                                          @RequestParam(defaultValue = "10") int size) {
        return service.list(PageRequest.of(page, size, Sort.by("appointmentDateTime").descending()));
    }

    @GetMapping("/{id}") public AppointmentResponse get(@PathVariable Long id) { return service.get(id); }

    @DeleteMapping("/{id}") public void cancel(@PathVariable Long id) { service.cancel(id); }
}
