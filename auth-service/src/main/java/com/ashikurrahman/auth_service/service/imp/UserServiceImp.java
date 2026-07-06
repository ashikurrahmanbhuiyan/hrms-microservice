package com.ashikurrahman.auth_service.service.imp;

import com.ashikurrahman.auth_service.dto.UserCreateRequest;
import com.ashikurrahman.auth_service.dto.UserResponse;
import com.ashikurrahman.auth_service.entity.User;
import com.ashikurrahman.auth_service.repository.UserRepository;
import com.ashikurrahman.auth_service.service.UserService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class UserServiceImp implements UserService {

     private final UserRepository userRepository;

    @Override
    @Transactional
    public UserResponse createUser(UserCreateRequest request) {

        if(userRepository.existsByUsername(request.getUsername())){
            throw new RuntimeException("Username already exists");
        }

        if(userRepository.existsByEmployeeId(request.getEmployeeId())){
            throw new RuntimeException("Employee already has an account");
        }

        User user = User.builder()
                .employeeId(request.getEmployeeId())
                .username(request.getUsername())
                .password(request.getPassword())   // plain for now
                .enabled(true)
                .build();

        user = userRepository.save(user);

        return new UserResponse(
                user.getId(),
                user.getEmployeeId(),
                user.getUsername(),
                user.getEnabled()
        );
    }
}
