package com.example.doctor_appointment_backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class DoctorDTO {
    private Long id;
    @NotBlank private String name;
    @NotBlank private String specialty;
    @Email @NotBlank private String email;
    @NotBlank private String phone;

    public DoctorDTO() {}
    public DoctorDTO(Long id, String name, String specialty, String email, String phone) {
        this.id = id; this.name = name; this.specialty = specialty; this.email = email; this.phone = phone;
    }

    // getters & setters...
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
