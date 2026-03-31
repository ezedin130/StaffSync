package com.example.staffsync.controller;
import com.example.staffsync.dto.companyDto.CompanyInDto;
import com.example.staffsync.dto.companyDto.CompanyOutDto;
import com.example.staffsync.service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Validated
@RequiredArgsConstructor
public class CompanyController {
    @Autowired
    private final CompanyService service;
    @PostMapping("/company")
    public ResponseEntity<CompanyOutDto> createCompany(@RequestBody CompanyInDto dto){
        CompanyOutDto result = service.createCompany(dto);
        return ResponseEntity.ok(result);
    }
    @GetMapping("/company")
    public ResponseEntity<List<CompanyOutDto>> getAllCompanies(){
        List<CompanyOutDto> result = service.getAllCompanies();
        return ResponseEntity.ok(result);
    }
}
