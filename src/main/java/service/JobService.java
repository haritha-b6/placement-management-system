package com.haritha.placementmanagementsystem.service;

import com.haritha.placementmanagementsystem.entity.Job;
import com.haritha.placementmanagementsystem.exception.ResourceNotFoundException;
import com.haritha.placementmanagementsystem.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    // Create
    public Job saveJob(Job job) {
        return jobRepository.save(job);
    }

    // Read All
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    // Read By Id
    public Job getJobById(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Job not found with id " + id));
    }

    // Update
    public Job updateJob(Long id, Job job) {

        Job existingJob = jobRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Job not found with id " + id));

        existingJob.setJobTitle(job.getJobTitle());
        existingJob.setCompanyName(job.getCompanyName());
        existingJob.setPackageOffered(job.getPackageOffered());
        existingJob.setLocation(job.getLocation());
        existingJob.setJobType(job.getJobType());
        existingJob.setVacancies(job.getVacancies());
        existingJob.setMinimumCgpa(job.getMinimumCgpa());
        existingJob.setSkillsRequired(job.getSkillsRequired());

        return jobRepository.save(existingJob);
    }

    // Delete
    public String deleteJob(Long id) {

        Job existingJob = jobRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Job not found with id " + id));

        jobRepository.delete(existingJob);

        return "Job deleted successfully.";
    }
    // Get jobs eligible for a student's CGPA
    public List<Job> getEligibleJobs(Double cgpa) {

        return jobRepository.findByMinimumCgpaLessThanEqual(cgpa);
    }

}