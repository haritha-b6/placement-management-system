package com.haritha.placementmanagementsystem.repository;

import com.haritha.placementmanagementsystem.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {

    List<Job> findByMinimumCgpaLessThanEqual(Double cgpa);

}