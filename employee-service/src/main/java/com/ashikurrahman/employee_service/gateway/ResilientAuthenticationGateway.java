package com.ashikurrahman.employee_service.gateway;

import com.ashikurrahman.employee_service.dto.auth.UserCreateRequest;
import com.ashikurrahman.employee_service.exception.AuthServiceException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
@RequiredArgsConstructor
public class ResilientAuthenticationGateway implements AuthenticationGateway {

    private final RestClient authRestClient;

    @Override
    @Retry(name = "auth-service")
    @CircuitBreaker(
            name = "auth-service",
            fallbackMethod = "fallbackCreateUser"
    )
    public void createUser(UserCreateRequest request) {

        authRestClient.post()
                .uri("/api/users/create")
                .body(request)
                .retrieve()
                .toBodilessEntity();

    }

    public void fallbackCreateUser(
            UserCreateRequest request,
            Throwable throwable) {

        throw new AuthServiceException(
                "Authentication service unavailable.",
                throwable
        );

    }
}
