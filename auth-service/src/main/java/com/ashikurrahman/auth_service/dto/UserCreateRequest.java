package com.ashikurrahman.auth_service.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserCreateRequest {
    @NotBlank
    private String employeeId;
    @NotBlank
    private String username;
    @NotBlank
    private String password;
}
