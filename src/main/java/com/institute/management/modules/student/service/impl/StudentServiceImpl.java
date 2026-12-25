
package com.institute.management.modules.student.service.impl;

import com.institute.management.modules.student.dto.request.StudentRequest;
import com.institute.management.modules.student.dto.response.StudentResponse;
import com.institute.management.modules.student.entity.Student;
import com.institute.management.modules.student.mapper.StudentMapper;
import com.institute.management.modules.student.repository.StudentRepository;
import com.institute.management.modules.student.service.StudentService;
import com.institute.management.common.exception.StudentNotFoundException;
import com.institute.management.common.exception.DuplicateResourceException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public StudentServiceImpl(
            StudentRepository studentRepository,
            StudentMapper studentMapper) {

        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
    }

    @Override
    public StudentResponse createStudent(StudentRequest request) {

        checkDuplicateEmail(request.email());
        checkDuplicateAdmissionNumber(request.admissionNumber());

        Student student = studentMapper.toEntity(request);

        Student savedStudent = studentRepository.save(student);

        return studentMapper.toResponse(savedStudent);
    }

    @Override
    @Transactional(readOnly = true)
    public StudentResponse getStudentById(Long id) {

        Student student = findStudentOrThrow(id);

        return studentMapper.toResponse(student);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentResponse> getAllStudents() {

        return studentRepository.findAll()
                .stream()
                .map(studentMapper::toResponse)
                .toList();
    }

    @Override
    public StudentResponse updateStudent(
            Long id,
            StudentRequest request) {

        Student existingStudent = findStudentOrThrow(id);

        checkDuplicateEmailForUpdate(request.email(), id);
        checkDuplicateAdmissionNumberForUpdate(
                request.admissionNumber(), id);

        studentMapper.updateEntity(existingStudent, request);

        Student updatedStudent = studentRepository.save(existingStudent);

        return studentMapper.toResponse(updatedStudent);
    }

    @Override
    public void deleteStudent(Long id) {

        Student student = findStudentOrThrow(id);

        studentRepository.delete(student);
    }

    private Student findStudentOrThrow(Long id) {

        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with ID: " + id
                        )
                );
    }

    private void checkDuplicateEmail(String email) {

        if (studentRepository.existsByEmail(email)) {
            throw new DuplicateResourceException(
                    "Email is already registered: " + email
            );
        }
    }

    private void checkDuplicateAdmissionNumber(String admissionNumber) {

        if (studentRepository.existsByAdmissionNumber(admissionNumber)) {
            throw new DuplicateResourceException(
                    "Admission number already exists: " + admissionNumber
            );
        }
    }

    private void checkDuplicateEmailForUpdate(String email, Long id) {

        if (studentRepository.existsByEmailAndIdNot(email, id)) {
            throw new DuplicateResourceException(
                    "Email is already registered: " + email
            );
        }
    }

    private void checkDuplicateAdmissionNumberForUpdate(
            String admissionNumber, Long id) {

        if (studentRepository.existsByAdmissionNumberAndIdNot(
                admissionNumber, id)) {

            throw new DuplicateResourceException(
                    "Admission number already exists: " + admissionNumber
            );
        }
    }
}
