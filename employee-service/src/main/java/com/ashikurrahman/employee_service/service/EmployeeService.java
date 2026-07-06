package com.ashikurrahman.employee_service.service;

import com.ashikurrahman.employee_service.dto.EmployeeRequest;
import com.ashikurrahman.employee_service.dto.EmployeeResponse;

import java.util.List;

public interface EmployeeService {

    EmployeeResponse createEmployee(EmployeeRequest request);

    List<EmployeeResponse> getAllEmployees();

    EmployeeResponse update(Long id, EmployeeRequest request);

    void delete(Long id);
}