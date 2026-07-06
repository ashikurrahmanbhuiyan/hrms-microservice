package com.ashikurrahman.auth_service.controller;

import com.ashikurrahman.auth_service.dto.UserCreateRequest;
import com.ashikurrahman.auth_service.dto.UserResponse;
import com.ashikurrahman.auth_service.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@AllArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/create")
    public ResponseEntity<UserResponse> create(
            @RequestBody @Valid UserCreateRequest request){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userService.createUser(request));
    }
}
