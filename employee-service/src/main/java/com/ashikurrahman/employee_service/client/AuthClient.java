package com.ashikurrahman.employee_service.client;

import com.ashikurrahman.employee_service.dto.auth.UserCreateRequest;
import com.ashikurrahman.employee_service.exception.AuthServiceException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
@AllArgsConstructor
public class AuthClient {
    private final RestClient authRestClient;

    public void createUser(UserCreateRequest userCreateRequest) {
        try {
            authRestClient.post()
                    .uri("api/users/create")
                    .body(userCreateRequest)
                    .retrieve()
                    .toBodilessEntity();
        } catch (Exception e) {
            throw new AuthServiceException("Unable to communicate with Auth Service",e);
        }
    }
}

// This class is not using anywhere now because we are now using gateway with resilience 4j.
//But currently I am not going to delete it, it is just a showcase.