package com.beautystore.presentation.api;

import com.beautystore.service.AuthService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        String token = authService.login(request.tenantId(), request.email(), request.password());
        return new LoginResponse(token, "Bearer");
    }

    public record LoginRequest(
            @NotBlank String tenantId,
            @NotBlank @Email String email,
            @NotBlank String password
    ) {
    }

    public record LoginResponse(String accessToken, String tokenType) {
    }
}
