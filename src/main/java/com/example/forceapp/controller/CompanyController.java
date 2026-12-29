package com.example.forceapp.controller;

import com.example.forceapp.dto.CompanyDto;
import com.example.forceapp.service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/company")
@RequiredArgsConstructor
public class CompanyController {
    private final CompanyService companyService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CompanyDto create(@RequestBody CompanyDto companyDto) {
        return companyService.saveCompany(companyDto);
    }

    @GetMapping
    public List<CompanyDto> getAll() {
        return companyService.getAllCompanies();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        companyService.deleteCompany(id);
    }
}
