package com.haritha.placementmanagementsystem.service;

import com.haritha.placementmanagementsystem.entity.Company;
import com.haritha.placementmanagementsystem.repository.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyService {

    @Autowired
    private CompanyRepository companyRepository;

    public Company saveCompany(Company company) {
        return companyRepository.save(company);
    }

    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }

    public Company getCompanyById(Long id) {
        return companyRepository.findById(id).orElse(null);
    }

    public Company updateCompany(Long id, Company company) {

        Company existing = companyRepository.findById(id).orElse(null);

        if (existing != null) {

            existing.setCompanyName(company.getCompanyName());
            existing.setIndustry(company.getIndustry());
            existing.setLocation(company.getLocation());
            existing.setPackageOffered(company.getPackageOffered());
            existing.setEligibilityCriteria(company.getEligibilityCriteria());
            existing.setVacancies(company.getVacancies());
            existing.setEmail(company.getEmail());
            existing.setPhoneNumber(company.getPhoneNumber());

            return companyRepository.save(existing);
        }

        return null;
    }

    public String deleteCompany(Long id) {

        companyRepository.deleteById(id);

        return "Company Deleted Successfully";
    }
}