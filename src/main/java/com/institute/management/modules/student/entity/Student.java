package com.institute.management.modules.student.entity;

import com.institute.management.modules.student.enums.Gender;
import com.institute.management.modules.student.enums.StudentStatus;
import jakarta.annotation.PreDestroy;
import jakarta.persistence.*;

import java.lang.reflect.GenericArrayType;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "students", uniqueConstraints = {
                @UniqueConstraint(name = "uk_student_admission_number", columnNames = "admission_number"),
                @UniqueConstraint(name="uk_student_email",columnNames = "email")
        }
)
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "admission_number",nullable = false, length = 30)
    private String admissionNumber;

    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 50)
    private String lastName;

    @Column(nullable = false, length = 100)
    private String email;

    @Column(name = "phone_number", length = 15)
    private String phoneNumber;

    @Column(name = "date_of_birth", nullable = false)
    private LocalDate dateOfBirth;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Enumerated(EnumType.STRING)
        @Column(nullable = false,length = 20)
        private StudentStatus status = StudentStatus.ACTIVE;

        @Column(nullable = false)
        private LocalDateTime createdAt;

        @Column(nullable = false)
        private LocalDateTime updatedAt;

        protected Student(){
            //Required by JPA
        }

        public Student(String admissionNumber,String firstName,String lastName,String email,String phoneNumber,LocalDate dateOfBirth,Gender gender){
            this.admissionNumber = admissionNumber;
            this.firstName = firstName;
            this.lastName = lastName;
            this.email = email;
            this.phoneNumber = phoneNumber;
            this.dateOfBirth = dateOfBirth;
            this.gender = gender;
        }

        @PrePersist
        protected void onCreate(){
            LocalDateTime now = LocalDateTime.now();
            createdAt = now;
            updatedAt = now;
        }

        @PreUpdate
        protected void onUpdate(){
            updatedAt = LocalDateTime.now();
        }

        //Getters and Setters
    public Long getId(){
            return id;
    }

    public String getAdmissionNumber() {
        return admissionNumber;
    }

    public void setAdmissionNumber(String admissionNumber) {
        this.admissionNumber = admissionNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public StudentStatus getStatus() {
        return status;
    }

    public void setStatus(StudentStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
