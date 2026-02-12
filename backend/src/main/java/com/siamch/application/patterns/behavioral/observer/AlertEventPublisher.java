package com.siamch.application.patterns.behavioral.observer;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AlertEventPublisher {
    private final List<AlertObserver> observers;

    public AlertEventPublisher(List<AlertObserver> observers) {
        this.observers = observers;
    }

    public void publish(AlertCreatedEvent event) {
        observers.forEach(o -> o.onAlertCreated(event));
    }
}
