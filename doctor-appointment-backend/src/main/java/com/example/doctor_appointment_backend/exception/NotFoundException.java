package com.example.doctor_appointment_backend.exception;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) { super(message); }
}
