package com.ashikurrahman.employee_service.service.imp;

import com.ashikurrahman.employee_service.dto.EmployeeRequest;
import com.ashikurrahman.employee_service.dto.EmployeeResponse;
import com.ashikurrahman.employee_service.dto.auth.UserCreateRequest;
import com.ashikurrahman.employee_service.entity.Employee;
import com.ashikurrahman.employee_service.exception.AuthServiceException;
import com.ashikurrahman.employee_service.exception.UserAlreadyExistException;
import com.ashikurrahman.employee_service.gateway.AuthenticationGateway;
import com.ashikurrahman.employee_service.mapper.EmployeeMapper;
import com.ashikurrahman.employee_service.repository.EmployeeRepository;
import com.ashikurrahman.employee_service.service.EmployeeService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@AllArgsConstructor
public class EmployeeServiceImp implements EmployeeService {
    private EmployeeRepository employeeRepository;
    private final AuthenticationGateway authenticationGateway;

    @Override
    @Transactional
    public EmployeeResponse createEmployee(EmployeeRequest request) {
        Employee employee = EmployeeMapper.toEntity(request);
        try {
            employeeRepository.save(employee);
        } catch (UserAlreadyExistException e) {
            throw new UserAlreadyExistException(e.getMessage());
        }

        try{
            authenticationGateway.createUser(
                new UserCreateRequest(
                        employee.getEmployeeCode(),
                        employee.getEmail(),
                        "123456"
                )
            );}
        catch (AuthServiceException e){
           employeeRepository.delete(employee);
            throw e;
        }
        return EmployeeMapper.toResponse(employee);
    }
    @Override
    public List<EmployeeResponse> getAllEmployees() {
        return employeeRepository.findAll().stream()
                .map(EmployeeMapper::toResponse).toList();
    }


//    public EmployeeResponse getMyProfile() {
//
//        String username = Objects.requireNonNull(SecurityContextHolder
//                        .getContext()
//                        .getAuthentication())
//                .getName();
//
//        Employee employee = employeeRepository
//                .findByUserUsername(username)
//                .orElseThrow(()-> new RuntimeException("Employee not found"));
//
//        return EmployeeMapper.toResponse(employee);
//    }

    public Employee employee(Long employeeCode) {
        return employeeRepository.findByEmployeeCode(employeeCode)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }
    @Override
    public EmployeeResponse update(Long id, EmployeeRequest request) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
}
