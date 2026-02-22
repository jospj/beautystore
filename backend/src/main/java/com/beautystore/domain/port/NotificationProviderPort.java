package com.beautystore.domain.port;

import com.beautystore.domain.model.NotificationChannel;
import com.beautystore.domain.model.NotificationMessage;

public interface NotificationProviderPort {
    NotificationChannel supports();
    void send(NotificationMessage message);
}
