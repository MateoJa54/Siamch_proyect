package com.siamch.domain.patterns.creational;

import com.siamch.domain.model.*;

import java.time.Instant;
import java.util.UUID;

public final class AlertBuilder {
    private UUID id = UUID.randomUUID();
    private UUID stationId;
    private Instant timestamp = Instant.now();
    private AlertType type = AlertType.THRESHOLD_BREACH;
    private AlertSeverity severity = AlertSeverity.LOW;
    private String message = "Generic SIAM-CH alert";
    private AlertState state = AlertState.NEW;
    private UUID triggeredByReadingId;

    public AlertBuilder stationId(UUID stationId) {
        this.stationId = stationId;
        return this;
    }

    public AlertBuilder type(AlertType type) {
        this.type = type;
        return this;
    }

    public AlertBuilder severity(AlertSeverity severity) {
        this.severity = severity;
        return this;
    }

    public AlertBuilder message(String message) {
        this.message = message;
        return this;
    }

    public AlertBuilder readingId(UUID readingId) {
        this.triggeredByReadingId = readingId;
        return this;
    }

    public Alert build() {
        if (stationId == null || triggeredByReadingId == null) {
            throw new IllegalArgumentException("stationId and readingId are required");
        }
        return new Alert(id, stationId, timestamp, type, severity, message, state, triggeredByReadingId);
    }
}
