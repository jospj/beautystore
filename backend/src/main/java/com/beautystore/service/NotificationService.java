package com.beautystore.service;

import com.beautystore.domain.model.NotificationChannel;
import com.beautystore.domain.model.NotificationMessage;
import com.beautystore.domain.port.NotificationProviderPort;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class NotificationService {

    private final Map<NotificationChannel, NotificationProviderPort> providerByChannel;

    public NotificationService(java.util.List<NotificationProviderPort> providers) {
        this.providerByChannel = providers.stream()
                .collect(Collectors.toMap(NotificationProviderPort::supports, Function.identity()));
    }

    public void send(NotificationChannel channel, NotificationMessage message) {
        NotificationProviderPort provider = providerByChannel.get(channel);
        if (provider == null) {
            throw new IllegalStateException("No provider found for channel " + channel);
        }
        provider.send(message);
    }
}
