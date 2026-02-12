package com.siamch.adapters.outbound.persistence.mapper;

import com.siamch.adapters.outbound.persistence.entity.AlertJpaEntity;
import com.siamch.domain.model.Alert;

public final class AlertMapper {
    private AlertMapper() {}

    public static AlertJpaEntity toEntity(Alert alert) {
        AlertJpaEntity entity = new AlertJpaEntity();
        entity.setId(alert.id());
        entity.setStationId(alert.stationId());
        entity.setTimestamp(alert.timestamp());
        entity.setType(alert.type());
        entity.setSeverity(alert.severity());
        entity.setMessage(alert.message());
        entity.setState(alert.state());
        entity.setTriggeredByReadingId(alert.triggeredByReadingId());
        return entity;
    }

    public static Alert toDomain(AlertJpaEntity entity) {
        return new Alert(
                entity.getId(),
                entity.getStationId(),
                entity.getTimestamp(),
                entity.getType(),
                entity.getSeverity(),
                entity.getMessage(),
                entity.getState(),
                entity.getTriggeredByReadingId()
        );
    }
}
