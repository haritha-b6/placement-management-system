package com.haritha.placementmanagementsystem.controller;

import com.haritha.placementmanagementsystem.entity.Student;
import com.haritha.placementmanagementsystem.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import com.haritha.placementmanagementsystem.service.FileStorageService;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;
    @Autowired
    private FileStorageService fileStorageService;

    // Only ADMIN can add a student
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    // ADMIN and STUDENT can view all students
    @PreAuthorize("hasAnyRole('ADMIN','STUDENT')")
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // ADMIN and STUDENT can view a student by ID
    @PreAuthorize("hasAnyRole('ADMIN','STUDENT')")
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    // Only ADMIN can update a student
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id,
                                 @RequestBody Student student) {

        return studentService.updateStudent(id, student);
    }

    // Only ADMIN can delete a student
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {

        return studentService.deleteStudent(id);
    }
    @PostMapping("/{id}/uploadResume")
    public String uploadResume(@PathVariable Long id,
                               @RequestParam("file") MultipartFile file)
            throws IOException {

        Student student = studentService.getStudentById(id);

        String fileName = fileStorageService.uploadResume(file);

        student.setResumePath(fileName);

        studentService.updateStudent(id, student);

        return "Resume uploaded successfully: " + fileName;
    }
    // Search by CGPA
    @GetMapping("/search/cgpa")
    public List<Student> searchByCgpa(@RequestParam Double cgpa) {

        return studentService.getStudentsByCgpa(cgpa);
    }

    // Search by Skill
    @GetMapping("/search/skill")
    public List<Student> searchBySkill(@RequestParam String skill) {

        return studentService.getStudentsBySkill(skill);
    }

    // Search by Name
    @GetMapping("/search/name")
    public List<Student> searchByName(@RequestParam String name) {

        return studentService.getStudentsByName(name);
    }

    // Search by Gender
    @GetMapping("/search/gender")
    public List<Student> searchByGender(@RequestParam String gender) {

        return studentService.getStudentsByGender(gender);
    }

    @GetMapping("/page")
    public Page<Student> getStudents(Pageable pageable) {

        return studentService.getStudents(pageable);

    }
}