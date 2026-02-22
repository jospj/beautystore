package com.beautystore.domain.model;

import java.math.BigDecimal;

public record ServiceOffering(
        Long id,
        String tenantId,
        String name,
        String description,
        Integer durationMinutes,
        BigDecimal price
) {
}
