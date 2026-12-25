package com.institute.management.modules.student.dto.response;

import com.institute.management.modules.student.enums.Gender;
import com.institute.management.modules.student.enums.StudentStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record StudentResponse(
        Long id,
        String admissionNumber,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        LocalDate dateOfBirth,
        Gender gender,
        StudentStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
