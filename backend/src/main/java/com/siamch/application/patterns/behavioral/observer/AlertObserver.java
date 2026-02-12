package com.siamch.application.patterns.behavioral.observer;

public interface AlertObserver {
    void onAlertCreated(AlertCreatedEvent event);
}
