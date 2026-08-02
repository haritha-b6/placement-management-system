package com.haritha.placementmanagementsystem.dto;

public class DashboardResponse {

    private Long totalStudents;
    private Long totalCompanies;
    private Long totalJobs;
    private Long totalApplications;

    public DashboardResponse() {
    }

    public DashboardResponse(Long totalStudents,
                             Long totalCompanies,
                             Long totalJobs,
                             Long totalApplications) {

        this.totalStudents = totalStudents;
        this.totalCompanies = totalCompanies;
        this.totalJobs = totalJobs;
        this.totalApplications = totalApplications;
    }

    public Long getTotalStudents() {
        return totalStudents;
    }

    public void setTotalStudents(Long totalStudents) {
        this.totalStudents = totalStudents;
    }

    public Long getTotalCompanies() {
        return totalCompanies;
    }

    public void setTotalCompanies(Long totalCompanies) {
        this.totalCompanies = totalCompanies;
    }

    public Long getTotalJobs() {
        return totalJobs;
    }

    public void setTotalJobs(Long totalJobs) {
        this.totalJobs = totalJobs;
    }

    public Long getTotalApplications() {
        return totalApplications;
    }

    public void setTotalApplications(Long totalApplications) {
        this.totalApplications = totalApplications;
    }
}