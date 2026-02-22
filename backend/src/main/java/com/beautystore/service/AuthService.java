package com.beautystore.service;

import com.beautystore.dataaccess.entity.UserAccountEntity;
import com.beautystore.dataaccess.repository.UserAccountJpaRepository;
import com.beautystore.security.jwt.JwtService;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AuthService {

    private final UserAccountJpaRepository userAccountRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserAccountJpaRepository userAccountRepository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService) {
        this.userAccountRepository = userAccountRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public String login(String tenantId, String email, String password) {
        UserAccountEntity user = userAccountRepository.findByTenantIdAndEmail(tenantId, email)
                .orElseThrow(() -> new BadCredentialsException("Invalid credentials"));

        if (!passwordEncoder.matches(password, user.getPasswordHash())) {
            throw new BadCredentialsException("Invalid credentials");
        }

        return jwtService.generateToken(user.getEmail(), Map.of(
                "userId", user.getId(),
                "tenantId", user.getTenantId(),
                "role", user.getRole().name()
        ));
    }
}
