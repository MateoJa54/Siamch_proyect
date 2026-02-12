package com.siamch.domain.patterns.strategy;

import com.siamch.domain.model.AlertSeverity;
import com.siamch.domain.model.AlertType;
import com.siamch.domain.model.ThresholdProfile;
import com.siamch.domain.model.WaterReading;

import java.util.List;

public class ThresholdStrategy implements AnomalyDetectionStrategy {
    @Override
    public String key() {
        return "THRESHOLD";
    }

    @Override
    public AnomalyDetectionResult detect(WaterReading reading, ThresholdProfile profile, List<WaterReading> recentReadings) {
        if (reading.ph().compareTo(profile.minPh()) < 0 || reading.ph().compareTo(profile.maxPh()) > 0) {
            return new AnomalyDetectionResult(true, AlertType.THRESHOLD_BREACH, AlertSeverity.HIGH, "pH out of range");
        }
        if (reading.turbidity().compareTo(profile.maxTurbidity()) > 0) {
            return new AnomalyDetectionResult(true, AlertType.THRESHOLD_BREACH, AlertSeverity.MEDIUM, "High turbidity detected");
        }
        if (reading.dissolvedOxygen().compareTo(profile.minDissolvedOxygen()) < 0) {
            return new AnomalyDetectionResult(true, AlertType.THRESHOLD_BREACH, AlertSeverity.CRITICAL, "Low dissolved oxygen");
        }
        return AnomalyDetectionResult.normal();
    }
}
