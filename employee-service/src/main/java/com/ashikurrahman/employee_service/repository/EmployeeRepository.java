package com.ashikurrahman.employee_service.repository;


import com.ashikurrahman.employee_service.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {
//        Optional<Employee> findByUserUsername(String username);
        Optional<Employee> findByEmployeeCode(long employeeCode);
        Optional<Employee> findByEmail(String email);
        boolean existsByEmail(String email);

}
