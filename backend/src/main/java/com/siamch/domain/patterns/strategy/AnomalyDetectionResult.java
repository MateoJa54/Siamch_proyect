package com.siamch.domain.patterns.strategy;

import com.siamch.domain.model.AlertSeverity;
import com.siamch.domain.model.AlertType;

public record AnomalyDetectionResult(
        boolean anomalous,
        AlertType type,
        AlertSeverity severity,
        String message
) {
    public static AnomalyDetectionResult normal() {
        return new AnomalyDetectionResult(false, AlertType.THRESHOLD_BREACH, AlertSeverity.LOW, "Normal");
    }
}
