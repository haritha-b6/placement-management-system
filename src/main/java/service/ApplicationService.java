package com.haritha.placementmanagementsystem.service;

import com.haritha.placementmanagementsystem.entity.Application;
import com.haritha.placementmanagementsystem.exception.ResourceNotFoundException;
import com.haritha.placementmanagementsystem.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    // Create
    public Application saveApplication(Application application) {
        return applicationRepository.save(application);
    }

    // Get All
    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    // Get By Id
    public Application getApplicationById(Long id) {
        return applicationRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Application not found with id " + id));
    }

    // Update
    public Application updateApplication(Long id, Application application) {

        Application existingApplication =
                applicationRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Application not found with id " + id));

        existingApplication.setStudentId(application.getStudentId());
        existingApplication.setJobId(application.getJobId());
        existingApplication.setApplicationDate(application.getApplicationDate());
        existingApplication.setStatus(application.getStatus());

        return applicationRepository.save(existingApplication);
    }

    // Delete
    public String deleteApplication(Long id) {

        Application application =
                applicationRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Application not found with id " + id));

        applicationRepository.delete(application);

        return "Application deleted successfully.";
    }
}