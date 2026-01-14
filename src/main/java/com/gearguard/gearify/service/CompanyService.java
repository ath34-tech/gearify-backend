package com.gearguard.gearify.service;

import com.gearguard.gearify.dto.company.CompanyRequestDto;
import com.gearguard.gearify.dto.company.CompanyResponseDto;

import java.util.List;

public interface CompanyService {
    List<CompanyResponseDto> fetchAllCompanies();
    CompanyResponseDto fetchCompanyById(Long id);
    CompanyResponseDto addCompany(CompanyRequestDto companyRequestDto);
}
