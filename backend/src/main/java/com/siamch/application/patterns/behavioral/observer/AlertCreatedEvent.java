package com.siamch.application.patterns.behavioral.observer;

import com.siamch.domain.model.Alert;

public record AlertCreatedEvent(Alert alert) {
}
