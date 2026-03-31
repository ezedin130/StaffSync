package com.example.staffsync.mapper;

import com.example.staffsync.dto.companyDto.CompanyInDto;
import com.example.staffsync.dto.companyDto.CompanyOutDto;
import com.example.staffsync.model.Company;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
@Service
public class CompanyMapper {
    public Company toEntity(CompanyInDto dto){
        return Company.builder()
                .name(dto.getName())
                .address(dto.getAddress())
                .domain(dto.getDomain())
                .workingDays(dto.getWorkingDays())
                .createdAt(LocalDate.now())
                .status(dto.getStatus())
                .build();
    }
    public CompanyOutDto toDto(Company company){
        CompanyOutDto dto = new CompanyOutDto();
        dto.setId(company.getId());
        dto.setName(company.getName());
        dto.setAddress(company.getAddress());
        dto.setDomain(company.getDomain());
        dto.setWorkingDays(company.getWorkingDays());
        dto.setCreatedAt(company.getCreatedAt());
        dto.setStatus(company.getStatus());
        return dto;
    }
}
