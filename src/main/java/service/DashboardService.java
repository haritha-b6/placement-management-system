package com.haritha.placementmanagementsystem.service;

import com.haritha.placementmanagementsystem.repository.ApplicationRepository;
import com.haritha.placementmanagementsystem.repository.CompanyRepository;
import com.haritha.placementmanagementsystem.repository.JobRepository;
import com.haritha.placementmanagementsystem.repository.PlacementRepository;
import com.haritha.placementmanagementsystem.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private PlacementRepository placementRepository;

    public Map<String, Long> getDashboardDetails() {

        Map<String, Long> dashboard = new HashMap<>();

        dashboard.put("Total Students", studentRepository.count());
        dashboard.put("Total Companies", companyRepository.count());
        dashboard.put("Total Jobs", jobRepository.count());
        dashboard.put("Total Applications", applicationRepository.count());
        dashboard.put("Total Placements", placementRepository.count());

        return dashboard;
    }
}