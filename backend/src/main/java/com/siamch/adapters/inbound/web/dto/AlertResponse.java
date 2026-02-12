package com.siamch.adapters.inbound.web.dto;

import com.siamch.domain.model.AlertSeverity;
import com.siamch.domain.model.AlertState;
import com.siamch.domain.model.AlertType;

import java.time.Instant;
import java.util.UUID;

public record AlertResponse(
        UUID id,
        UUID stationId,
        Instant timestamp,
        AlertType type,
        AlertSeverity severity,
        String message,
        AlertState state,
        UUID triggeredByReadingId
) {
}
