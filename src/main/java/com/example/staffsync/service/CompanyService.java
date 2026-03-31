package com.example.staffsync.service;
import com.example.staffsync.dto.companyDto.CompanyInDto;
import com.example.staffsync.dto.companyDto.CompanyOutDto;
import com.example.staffsync.mapper.CompanyMapper;
import com.example.staffsync.model.Company;
import com.example.staffsync.repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CompanyService {
    @Autowired
    private final CompanyRepository repo;
    @Autowired
    private final CompanyMapper mapper;

    public CompanyOutDto createCompany(CompanyInDto dto){
        Company company = mapper.toEntity(dto);
        Company savedCompany = repo.save(company);
        return mapper.toDto(savedCompany);
    }
    public List<CompanyOutDto> getAllCompanies(){
        return repo.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }
}
