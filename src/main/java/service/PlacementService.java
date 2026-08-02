package com.haritha.placementmanagementsystem.service;

import com.haritha.placementmanagementsystem.entity.Placement;
import com.haritha.placementmanagementsystem.exception.ResourceNotFoundException;
import com.haritha.placementmanagementsystem.repository.PlacementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlacementService {

    @Autowired
    private PlacementRepository placementRepository;

    public Placement savePlacement(Placement placement) {
        return placementRepository.save(placement);
    }

    public List<Placement> getAllPlacements() {
        return placementRepository.findAll();
    }

    public Placement getPlacementById(Long id) {
        return placementRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Placement not found with id " + id));
    }

    public Placement updatePlacement(Long id, Placement placement) {

        Placement existingPlacement = placementRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Placement not found with id " + id));

        existingPlacement.setStudentId(placement.getStudentId());
        existingPlacement.setCompanyId(placement.getCompanyId());
        existingPlacement.setJobId(placement.getJobId());
        existingPlacement.setJoiningDate(placement.getJoiningDate());
        existingPlacement.setPackageOffered(placement.getPackageOffered());
        existingPlacement.setStatus(placement.getStatus());

        return placementRepository.save(existingPlacement);
    }

    public String deletePlacement(Long id) {

        Placement placement = placementRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Placement not found with id " + id));

        placementRepository.delete(placement);

        return "Placement deleted successfully.";
    }
}