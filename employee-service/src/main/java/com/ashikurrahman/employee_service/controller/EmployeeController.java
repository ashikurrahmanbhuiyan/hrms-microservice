package com.ashikurrahman.employee_service.controller;


import com.ashikurrahman.employee_service.dto.EmployeeRequest;
import com.ashikurrahman.employee_service.dto.EmployeeResponse;
import com.ashikurrahman.employee_service.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping("/create")
//    @PreAuthorize("hasAuthority('EMPLOYEE_CREATE')")
    public EmployeeResponse createEmployee(@Valid @RequestBody EmployeeRequest request) {
        return employeeService.createEmployee(request);
    }

    @GetMapping("/all")
//    @PreAuthorize("hasAuthority('HR_VIEW')")
    public List<EmployeeResponse> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

//    @GetMapping("/myprofile")
//    @PreAuthorize("hasAnyAuthority('EMPLOYEE_VIEW')")
//    public EmployeeResponse getMyProfile(){
//        return employeeService.getMyProfile();
//    }
}
