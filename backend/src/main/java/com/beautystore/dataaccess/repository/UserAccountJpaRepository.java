package com.beautystore.dataaccess.repository;

import com.beautystore.dataaccess.entity.UserAccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserAccountJpaRepository extends JpaRepository<UserAccountEntity, Long> {
    Optional<UserAccountEntity> findByTenantIdAndEmail(String tenantId, String email);
}
