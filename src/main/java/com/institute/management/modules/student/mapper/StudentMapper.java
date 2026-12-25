package com.institute.management.modules.student.mapper;

import com.institute.management.modules.student.dto.request.StudentRequest;
import com.institute.management.modules.student.dto.response.StudentResponse;
import com.institute.management.modules.student.entity.Student;

import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

    public Student toEntity(StudentRequest request){
        return new Student(request.admissionNumber(), request.firstName(), request.lastName(), request.email(), request.phoneNumber(), request.dateOfBirth(),request.gender());
    }

    public StudentResponse toResponse(Student student)
    {
              return new StudentResponse(
                  student.getId(),
                  student.getAdmissionNumber(),
                  student.getFirstName(),
                  student.getLastName(),
                  student.getEmail(),
                  student.getPhoneNumber(),
                  student.getDateOfBirth(),
                  student.getGender(),
                  student.getStatus(),
                  student.getCreatedAt(),
                  student.getUpdatedAt());
    }

    public void updateEntity(Student student, StudentRequest request)
    {
        student.setAdmissionNumber(request.admissionNumber());
        student.setFirstName(request.firstName());
        student.setLastName(request.lastName());
        student.setEmail(request.email());
        student.setPhoneNumber(request.phoneNumber());
        student.setDateOfBirth(request.dateOfBirth());
        student.setGender(request.gender());
    }
}
