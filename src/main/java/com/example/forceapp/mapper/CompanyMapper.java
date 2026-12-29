package com.example.forceapp.mapper;

import com.example.forceapp.dto.CompanyDto;
import com.example.forceapp.model.Company;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CompanyMapper {
    CompanyDto toDto(Company company);
    Company toEntity(CompanyDto companyDto);
}
