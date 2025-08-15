package com.example.doctor_appointment_backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

public class PatientDTO {
    private Long id;
    @NotBlank private String name;
    @Email @NotBlank private String email;
    @NotBlank private String phone;
    private LocalDate dateOfBirth;

    public PatientDTO() {}
    public PatientDTO(Long id, String name, String email, String phone, LocalDate dateOfBirth) {
        this.id = id; this.name = name; this.email = email; this.phone = phone; this.dateOfBirth = dateOfBirth;
    }

    // getters & setters...
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
}
