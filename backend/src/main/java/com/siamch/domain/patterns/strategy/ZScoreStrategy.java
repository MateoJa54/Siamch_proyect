package com.siamch.domain.patterns.strategy;

import com.siamch.domain.model.AlertSeverity;
import com.siamch.domain.model.AlertType;
import com.siamch.domain.model.ThresholdProfile;
import com.siamch.domain.model.WaterReading;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class ZScoreStrategy implements AnomalyDetectionStrategy {
    @Override
    public String key() {
        return "ZSCORE";
    }

    @Override
    public AnomalyDetectionResult detect(WaterReading reading, ThresholdProfile profile, List<WaterReading> recentReadings) {
        if (recentReadings.size() < 3) {
            return AnomalyDetectionResult.normal();
        }
        BigDecimal avg = recentReadings.stream()
                .map(WaterReading::temperature)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .divide(BigDecimal.valueOf(recentReadings.size()), 4, RoundingMode.HALF_UP);
        BigDecimal delta = reading.temperature().subtract(avg).abs();
        if (delta.compareTo(BigDecimal.valueOf(8)) > 0) {
            return new AnomalyDetectionResult(true, AlertType.STATISTICAL_ANOMALY, AlertSeverity.HIGH,
                    "Temperature z-score anomaly");
        }
        return AnomalyDetectionResult.normal();
    }
}
