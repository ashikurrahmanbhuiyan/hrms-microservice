package com.ashikurrahman.employee_service.dto.auth;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserCreateRequest {
    @NotBlank
    private String employeeId;
    @NotBlank
    private String username;
    @NotBlank
    private String password;
}
