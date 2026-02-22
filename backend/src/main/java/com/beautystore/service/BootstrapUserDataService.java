package com.beautystore.service;

import com.beautystore.dataaccess.entity.UserAccountEntity;
import com.beautystore.dataaccess.repository.UserAccountJpaRepository;
import com.beautystore.domain.model.UserRole;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class BootstrapUserDataService implements CommandLineRunner {

    private final UserAccountJpaRepository userAccountRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.bootstrap.admin.tenant-id:demo-salon}")
    private String tenantId;

    @Value("${app.bootstrap.admin.email:admin@beautystore.local}")
    private String email;

    @Value("${app.bootstrap.admin.password:admin123}")
    private String password;

    public BootstrapUserDataService(UserAccountJpaRepository userAccountRepository,
                                    PasswordEncoder passwordEncoder) {
        this.userAccountRepository = userAccountRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        userAccountRepository.findByTenantIdAndEmail(tenantId, email)
                .orElseGet(() -> {
                    UserAccountEntity user = new UserAccountEntity();
                    user.setTenantId(tenantId);
                    user.setEmail(email);
                    user.setPasswordHash(passwordEncoder.encode(password));
                    user.setRole(UserRole.ADMIN);
                    return userAccountRepository.save(user);
                });
    }
}
