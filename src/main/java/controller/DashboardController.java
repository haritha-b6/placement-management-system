package com.haritha.placementmanagementsystem.controller;

import com.haritha.placementmanagementsystem.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @GetMapping
    public Map<String, Long> getDashboard() {

        return dashboardService.getDashboardDetails();

    }

}