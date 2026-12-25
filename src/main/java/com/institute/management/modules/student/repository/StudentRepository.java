package com.institute.management.modules.student.repository;

import com.institute.management.modules.student.entity.Student;
import com.institute.management.modules.student.enums.StudentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {

    boolean existsByEmail(String email);
    boolean existsByAdmissionNumber(String admissionNumber);

    Optional<Student> findByEmail(String email);

    List<Student> findByStatus(StudentStatus status);

    boolean existsByEmailAndIdNot(String email, Long id);
    boolean existsByAdmissionNumberAndIdNot(String AdmissionNumber, Long id);
}