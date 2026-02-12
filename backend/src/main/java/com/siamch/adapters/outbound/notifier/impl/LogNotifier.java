package com.siamch.adapters.outbound.notifier.impl;

import com.siamch.application.patterns.behavioral.observer.AlertCreatedEvent;
import com.siamch.application.patterns.behavioral.observer.AlertObserver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class LogNotifier implements AlertObserver {
    private static final Logger log = LoggerFactory.getLogger(LogNotifier.class);

    @Override
    public void onAlertCreated(AlertCreatedEvent event) {
        log.warn("[SIAM-CH ALERT] station={} severity={} message={}",
                event.alert().stationId(), event.alert().severity(), event.alert().message());
    }
}
