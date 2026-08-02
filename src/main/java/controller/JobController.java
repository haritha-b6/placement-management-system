package com.haritha.placementmanagementsystem.controller;

import com.haritha.placementmanagementsystem.entity.Job;
import com.haritha.placementmanagementsystem.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {

    @Autowired
    private JobService jobService;

    // Create
    @PostMapping
    public Job saveJob(@RequestBody Job job) {
        return jobService.saveJob(job);
    }

    // Read All
    @GetMapping
    public List<Job> getAllJobs() {
        return jobService.getAllJobs();
    }

    // Read By Id
    @GetMapping("/{id}")
    public Job getJobById(@PathVariable Long id) {
        return jobService.getJobById(id);
    }

    // Update
    @PutMapping("/{id}")
    public Job updateJob(@PathVariable Long id,
                         @RequestBody Job job) {

        return jobService.updateJob(id, job);
    }

    // Delete
    @DeleteMapping("/{id}")
    public String deleteJob(@PathVariable Long id) {
        return jobService.deleteJob(id);
    }
    // Eligible Jobs by CGPA
    @GetMapping("/eligible")
    public List<Job> getEligibleJobs(@RequestParam Double cgpa) {

        return jobService.getEligibleJobs(cgpa);
    }

}