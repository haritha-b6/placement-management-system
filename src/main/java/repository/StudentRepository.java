package com.haritha.placementmanagementsystem.repository;

import com.haritha.placementmanagementsystem.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByRegistrationNumber(String registrationNumber);
    List<Student> findByCgpaGreaterThanEqual(Double cgpa);
    List<Student> findBySkillsContainingIgnoreCase(String skill);

    List<Student> findByStudentNameContainingIgnoreCase(String name);

    List<Student> findByGenderIgnoreCase(String gender);
}