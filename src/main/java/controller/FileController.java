package com.haritha.placementmanagementsystem.controller;

import com.haritha.placementmanagementsystem.entity.Student;
import com.haritha.placementmanagementsystem.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.MalformedURLException;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/files")
public class FileController {

    @Autowired
    private StudentService studentService;

    @Value("${file.upload-dir}")
    private String uploadDir;

    @GetMapping("/resume/{studentId}")
    public ResponseEntity<Resource> downloadResume(@PathVariable Long studentId)
            throws MalformedURLException {

        Student student = studentService.getStudentById(studentId);

        Path path = Paths.get(uploadDir)
                .resolve(student.getResumePath());

        Resource resource = new UrlResource(path.toUri());

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" +
                                resource.getFilename() + "\"")
                .body(resource);
    }
}