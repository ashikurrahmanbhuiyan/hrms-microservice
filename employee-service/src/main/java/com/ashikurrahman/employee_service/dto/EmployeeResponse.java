package com.ashikurrahman.employee_service.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EmployeeResponse {
    private Long id;
    private String fullName;
    private String email;
    private String employeeCode;
    private String designation;
    private Double salary;
}
