package com.institute.management.modules.student.service;

import com.institute.management.modules.student.entity.Student;
import org.springframework.stereotype.Service;
import com.institute.management.modules.student.dto.request.StudentRequest;
import com.institute.management.modules.student.dto.response.StudentResponse;

import java.util.List;

public interface StudentService {

    StudentResponse createStudent(StudentRequest request);

    StudentResponse getStudentById(Long id);

    List<StudentResponse> getAllStudents();

    StudentResponse updateStudent(Long id,StudentRequest request);

    void deleteStudent(Long id);
}
