package com.ashikurrahman.employee_service.mapper;


import com.ashikurrahman.employee_service.dto.EmployeeRequest;
import com.ashikurrahman.employee_service.dto.EmployeeResponse;
import com.ashikurrahman.employee_service.entity.Employee;

import org.jspecify.annotations.NonNull;

public class EmployeeMapper {
    public static Employee toEntity(@NonNull EmployeeRequest request) {
        return Employee.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .employeeCode(request.getEmployeeCode())
                .dateOfJoining(request.getDateOfJoining())
                .phone(request.getPhone())
                .salary(request.getSalary())
                .designation(request.getDesignation())
                .build();
    }

    public static EmployeeResponse toResponse(@NonNull Employee employee) {
        return EmployeeResponse.builder()
                .id(employee.getId())
                .email(employee.getEmail())
                .employeeCode(employee.getEmployeeCode())
                .fullName(employee.getFirstName() + employee.getLastName())
                .salary(employee.getSalary())
                .designation(employee.getDesignation())
                .build();
    }
}
