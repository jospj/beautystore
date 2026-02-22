package com.beautystore.domain.model;

public record NotificationMessage(
        String tenantId,
        String recipient,
        String subject,
        String body
) {
}
