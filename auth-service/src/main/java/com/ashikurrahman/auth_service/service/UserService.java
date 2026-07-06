package com.ashikurrahman.auth_service.service;

import com.ashikurrahman.auth_service.dto.UserCreateRequest;
import com.ashikurrahman.auth_service.dto.UserResponse;
import org.springframework.stereotype.Service;


public interface UserService {

    UserResponse createUser(UserCreateRequest request);

}