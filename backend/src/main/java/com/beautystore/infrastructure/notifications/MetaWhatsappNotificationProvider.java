package com.beautystore.infrastructure.notifications;

import com.beautystore.domain.model.NotificationChannel;
import com.beautystore.domain.model.NotificationMessage;
import com.beautystore.domain.port.NotificationProviderPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@ConditionalOnProperty(name = "providers.whatsapp", havingValue = "meta", matchIfMissing = true)
public class MetaWhatsappNotificationProvider implements NotificationProviderPort {

    @Override
    public NotificationChannel supports() {
        return NotificationChannel.WHATSAPP;
    }

    @Override
    public void send(NotificationMessage message) {
        log.info("Meta WhatsApp send for tenant={} recipient={} body={}",
                message.tenantId(), message.recipient(), message.body());
    }
}
