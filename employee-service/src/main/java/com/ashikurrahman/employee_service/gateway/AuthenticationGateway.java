package com.ashikurrahman.employee_service.gateway;

import com.ashikurrahman.employee_service.dto.auth.UserCreateRequest;

public interface AuthenticationGateway {

    void createUser(UserCreateRequest request);

}
