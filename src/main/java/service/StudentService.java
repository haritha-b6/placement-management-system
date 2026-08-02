package com.haritha.placementmanagementsystem.service;

import com.haritha.placementmanagementsystem.entity.Student;
import com.haritha.placementmanagementsystem.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    public Student updateStudent(Long id, Student student) {

        Student existingStudent = studentRepository.findById(id).orElse(null);

        if (existingStudent != null) {

            existingStudent.setStudentName(student.getStudentName());
            existingStudent.setRegistrationNumber(student.getRegistrationNumber());
            existingStudent.setCgpa(student.getCgpa());
            existingStudent.setSkills(student.getSkills());
            existingStudent.setGender(student.getGender());
            existingStudent.setDateOfBirth(student.getDateOfBirth());
            existingStudent.setPhoneNumber(student.getPhoneNumber());
            existingStudent.setAddress(student.getAddress());

            return studentRepository.save(existingStudent);
        }

        return null;
    }

    public String deleteStudent(Long id) {

        if(studentRepository.existsById(id)){

            studentRepository.deleteById(id);

            return "Student Deleted Successfully";
        }

        return "Student Not Found";
    }
    public List<Student> getStudentsByCgpa(Double cgpa) {

        return studentRepository.findByCgpaGreaterThanEqual(cgpa);
    }

    public List<Student> getStudentsBySkill(String skill) {

        return studentRepository.findBySkillsContainingIgnoreCase(skill);
    }

    public List<Student> getStudentsByName(String name) {

        return studentRepository.findByStudentNameContainingIgnoreCase(name);
    }

    public List<Student> getStudentsByGender(String gender) {

        return studentRepository.findByGenderIgnoreCase(gender);
    }
    public Page<Student> getStudents(Pageable pageable) {

        return studentRepository.findAll(pageable);

    }

}