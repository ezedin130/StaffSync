package com.example.staffsync.dto.companyDto;

import lombok.Data;

import java.time.LocalDate;
@Data
public class CompanyOutDto {
    private Long id;
    private String name;
    private String address;
    private String domain;
    private int workingDays;
    private LocalDate createdAt;
    private String status;
}
