package com.sms.sms_backend.student.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import java.util.Map;

public record StudentDto(
        String id,
        String name,
        String governorate,
        String governorateCode,
        String year,
        String className,
        @NotBlank(message = "Phone number is required")
        @Pattern(regexp = "\\d{11}", message = "Phone number must be exactly 11 digits")
        String phone,
        @NotBlank(message = "Student email is required")
        @Email(message = "Student email must be valid")
        @Pattern(regexp = ".*@.*", message = "Student email must contain @")
        String email,
        String parentPhone,
        String photo,
        @NotBlank(message = "Father national ID is required")
        @Pattern(regexp = "\\d{14}", message = "Father national ID must be exactly 14 digits")
        String fatherNationalId,
        @NotBlank(message = "Mother national ID is required")
        @Pattern(regexp = "\\d{14}", message = "Mother national ID must be exactly 14 digits")
        String motherNationalId,
        Map<String, String> documents,
        String createdAt) {
}
