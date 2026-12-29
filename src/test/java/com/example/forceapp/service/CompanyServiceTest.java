package com.example.forceapp.service;

import com.example.forceapp.dto.CompanyDto;
import com.example.forceapp.mapper.CompanyMapper;
import com.example.forceapp.model.Company;
import com.example.forceapp.repository.CompanyRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CompanyServiceTest {

    @Mock
    private CompanyRepository companyRepository;

    @Mock
    private CompanyMapper companyMapper;

    @InjectMocks
    private CompanyService companyService;

    private Company company;
    private CompanyDto companyDto;

    @BeforeEach
    void setUp() {
        company = new Company();
        company.setId(1L);
        company.setName("Test Company");
        company.setDescription("Test Description");

        companyDto = new CompanyDto();
        companyDto.setId(1L);
        companyDto.setName("Test Company");
        companyDto.setDescription("Test Description");
    }

    @Test
    @DisplayName("Should save company successfully (Positive)")
    void saveCompany_Success() {
        // Arrange
        when(companyMapper.toEntity(any(CompanyDto.class))).thenReturn(company);
        when(companyRepository.save(any(Company.class))).thenReturn(company);
        when(companyMapper.toDto(any(Company.class))).thenReturn(companyDto);

        // Act
        CompanyDto result = companyService.saveCompany(companyDto);

        // Assert
        assertNotNull(result);
        assertEquals(companyDto.getName(), result.getName());
        assertEquals(companyDto.getId(), result.getId());
        verify(companyRepository, times(1)).save(any(Company.class));
        verify(companyMapper, times(1)).toEntity(companyDto);
        verify(companyMapper, times(1)).toDto(company);
    }

    @Test
    @DisplayName("Should return all companies (Positive)")
    void getAllCompanies_Success() {
        // Arrange
        List<Company> companies = Arrays.asList(company, company);
        when(companyRepository.findAll()).thenReturn(companies);
        when(companyMapper.toDto(any(Company.class))).thenReturn(companyDto);

        // Act
        List<CompanyDto> result = companyService.getAllCompanies();

        // Assert
        assertEquals(2, result.size());
        verify(companyRepository, times(1)).findAll();
        verify(companyMapper, times(2)).toDto(any(Company.class));
    }

    @Test
    @DisplayName("Should return empty list when no companies exist (Positive)")
    void getAllCompanies_Empty() {
        // Arrange
        when(companyRepository.findAll()).thenReturn(Collections.emptyList());

        // Act
        List<CompanyDto> result = companyService.getAllCompanies();

        // Assert
        assertTrue(result.isEmpty());
        verify(companyRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should delete company successfully (Positive)")
    void deleteCompany_Success() {
        // Arrange
        Long id = 1L;
        when(companyRepository.existsById(id)).thenReturn(true);
        doNothing().when(companyRepository).deleteById(id);

        // Act
        companyService.deleteCompany(id);

        // Assert
        verify(companyRepository, times(1)).existsById(id);
        verify(companyRepository, times(1)).deleteById(id);
    }

    @Test
    @DisplayName("Should throw exception when deleting non-existent company (Negative)")
    void deleteCompany_NotFound() {
        // Arrange
        Long id = 99L;
        when(companyRepository.existsById(id)).thenReturn(false);

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            companyService.deleteCompany(id);
        });

        assertEquals("Company not found with id: 99", exception.getMessage());
        verify(companyRepository, times(1)).existsById(id);
        verify(companyRepository, never()).deleteById(anyLong());
    }
}
