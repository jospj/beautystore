package com.beautystore.security;

import com.beautystore.domain.model.UserRole;

public record AuthenticatedUser(
        Long id,
        String tenantId,
        String email,
        UserRole role
) {
}
