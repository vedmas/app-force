package com.example.forceapp.service;

import com.example.forceapp.model.Company;
import com.example.forceapp.repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CompanyService {
    private final CompanyRepository companyRepository;

    public Company saveCompany(String name, String description) {
        Company company = Company.builder()
                .name(name)
                .description(description)
                .build();
        return companyRepository.save(company);
    }

    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }
}
