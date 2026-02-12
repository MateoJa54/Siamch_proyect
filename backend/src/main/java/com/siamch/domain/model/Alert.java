package com.siamch.domain.model;

import java.time.Instant;
import java.util.UUID;

public final class Alert {
    private final UUID id;
    private final UUID stationId;
    private final Instant timestamp;
    private final AlertType type;
    private final AlertSeverity severity;
    private final String message;
    private final UUID triggeredByReadingId;
    private AlertState state;

    public Alert(UUID id,
                 UUID stationId,
                 Instant timestamp,
                 AlertType type,
                 AlertSeverity severity,
                 String message,
                 AlertState state,
                 UUID triggeredByReadingId) {
        this.id = id;
        this.stationId = stationId;
        this.timestamp = timestamp;
        this.type = type;
        this.severity = severity;
        this.message = message;
        this.state = state;
        this.triggeredByReadingId = triggeredByReadingId;
    }

    public void acknowledge() {
        if (state != AlertState.NEW) {
            throw new IllegalStateException("Only NEW alerts can be acknowledged");
        }
        this.state = AlertState.ACKED;
    }

    public void resolve() {
        if (state == AlertState.RESOLVED) {
            throw new IllegalStateException("Alert is already resolved");
        }
        this.state = AlertState.RESOLVED;
    }

    public UUID id() { return id; }
    public UUID stationId() { return stationId; }
    public Instant timestamp() { return timestamp; }
    public AlertType type() { return type; }
    public AlertSeverity severity() { return severity; }
    public String message() { return message; }
    public AlertState state() { return state; }
    public UUID triggeredByReadingId() { return triggeredByReadingId; }
}
