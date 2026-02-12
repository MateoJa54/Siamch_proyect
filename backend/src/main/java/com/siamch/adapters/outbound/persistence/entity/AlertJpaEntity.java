package com.siamch.adapters.outbound.persistence.entity;

import com.siamch.domain.model.AlertSeverity;
import com.siamch.domain.model.AlertState;
import com.siamch.domain.model.AlertType;
import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "alerts")
public class AlertJpaEntity {
    @Id
    private UUID id;

    @Column(nullable = false)
    private UUID stationId;

    @Column(nullable = false)
    private Instant timestamp;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AlertType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AlertSeverity severity;

    @Column(nullable = false, length = 1000)
    private String message;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AlertState state;

    @Column(nullable = false)
    private UUID triggeredByReadingId;

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public UUID getStationId() { return stationId; }
    public void setStationId(UUID stationId) { this.stationId = stationId; }
    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
    public AlertType getType() { return type; }
    public void setType(AlertType type) { this.type = type; }
    public AlertSeverity getSeverity() { return severity; }
    public void setSeverity(AlertSeverity severity) { this.severity = severity; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public AlertState getState() { return state; }
    public void setState(AlertState state) { this.state = state; }
    public UUID getTriggeredByReadingId() { return triggeredByReadingId; }
    public void setTriggeredByReadingId(UUID triggeredByReadingId) { this.triggeredByReadingId = triggeredByReadingId; }
}
