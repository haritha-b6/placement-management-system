package com.haritha.placementmanagementsystem.repository;

import com.haritha.placementmanagementsystem.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {

}