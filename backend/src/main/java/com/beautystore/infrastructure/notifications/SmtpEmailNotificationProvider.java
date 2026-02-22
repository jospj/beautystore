package com.beautystore.infrastructure.notifications;

import com.beautystore.domain.model.NotificationChannel;
import com.beautystore.domain.model.NotificationMessage;
import com.beautystore.domain.port.NotificationProviderPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@ConditionalOnProperty(name = "providers.email", havingValue = "smtp", matchIfMissing = true)
public class SmtpEmailNotificationProvider implements NotificationProviderPort {

    @Override
    public NotificationChannel supports() {
        return NotificationChannel.EMAIL;
    }

    @Override
    public void send(NotificationMessage message) {
        log.info("SMTP email send for tenant={} recipient={} subject={}",
                message.tenantId(), message.recipient(), message.subject());
    }
}
