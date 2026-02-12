package com.siamch.adapters.outbound.notifier.factory;

import com.siamch.application.patterns.behavioral.observer.AlertObserver;
import com.siamch.adapters.outbound.notifier.impl.EmailNotifierFake;
import com.siamch.adapters.outbound.notifier.impl.LogNotifier;
import com.siamch.adapters.outbound.notifier.impl.WebhookNotifierFake;
import org.springframework.stereotype.Component;

@Component
public class NotifierFactory {
    private final LogNotifier logNotifier;
    private final EmailNotifierFake emailNotifier;
    private final WebhookNotifierFake webhookNotifier;

    public NotifierFactory(LogNotifier logNotifier,
                           EmailNotifierFake emailNotifier,
                           WebhookNotifierFake webhookNotifier) {
        this.logNotifier = logNotifier;
        this.emailNotifier = emailNotifier;
        this.webhookNotifier = webhookNotifier;
    }

    public AlertObserver create(NotifierChannel channel) {
        return switch (channel) {
            case LOG -> logNotifier;
            case EMAIL -> emailNotifier;
            case WEBHOOK -> webhookNotifier;
        };
    }
}
