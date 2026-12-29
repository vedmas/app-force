package com.example.forceapp.controller;

import com.example.forceapp.model.Company;
import com.example.forceapp.service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/company")
@RequiredArgsConstructor
public class CompanyController {
    private final CompanyService companyService;

    @PostMapping
    public Company create(@RequestBody Company company) {
        return companyService.saveCompany(company.getName(), company.getDescription());
    }

    @GetMapping
    public List<Company> getAll() {
        return companyService.getAllCompanies();
    }
}
