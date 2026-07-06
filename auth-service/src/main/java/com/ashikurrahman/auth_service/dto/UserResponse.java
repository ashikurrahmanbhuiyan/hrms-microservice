package com.ashikurrahman.auth_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserResponse {
    private Long id;
    private String employeeId;
    private String username;
    private Boolean enabled;
}
