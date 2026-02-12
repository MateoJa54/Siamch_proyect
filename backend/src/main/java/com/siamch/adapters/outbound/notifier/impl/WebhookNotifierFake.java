package com.siamch.adapters.outbound.notifier.impl;

import com.siamch.application.patterns.behavioral.observer.AlertCreatedEvent;
import com.siamch.application.patterns.behavioral.observer.AlertObserver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class WebhookNotifierFake implements AlertObserver {
    private static final Logger log = LoggerFactory.getLogger(WebhookNotifierFake.class);

    @Override
    public void onAlertCreated(AlertCreatedEvent event) {
        log.info("Simulated webhook POST for alert {}", event.alert().id());
    }
}
