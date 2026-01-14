package com.gearguard.gearify.service.impl;

import com.gearguard.gearify.dto.company.CompanyRequestDto;
import com.gearguard.gearify.dto.company.CompanyResponseDto;
import com.gearguard.gearify.model.Company;
import com.gearguard.gearify.repository.CompanyRepository;
import com.gearguard.gearify.service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {


    private final CompanyRepository companyRepository;
    private final ModelMapper modelMapper;
    @Override
    public List<CompanyResponseDto> fetchAllCompanies() {
    List<Company> companies=companyRepository.findAll();
        return companies
                .stream()
                .map(company -> modelMapper.map(company, CompanyResponseDto.class))
                .toList();
    }

    @Override
    public CompanyResponseDto fetchCompanyById(Long id) {
        Company company=companyRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Company not found"));
        return modelMapper.map(company,CompanyResponseDto.class);
    }

    @Override
    public CompanyResponseDto addCompany(CompanyRequestDto companyRequestDto) {
        Company newCompany= modelMapper.map(companyRequestDto,Company.class);
        Company company=companyRepository.save(newCompany);

        return modelMapper.map(company,CompanyResponseDto.class);
    }
}
