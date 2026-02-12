package com.siamch.domain.patterns.strategy;

import com.siamch.domain.model.AlertSeverity;
import com.siamch.domain.model.AlertType;
import com.siamch.domain.model.ThresholdProfile;
import com.siamch.domain.model.WaterReading;

import java.util.List;

public class MockPredictionStrategy implements AnomalyDetectionStrategy {
    @Override
    public String key() {
        return "PREDICTIVE";
    }

    @Override
    public AnomalyDetectionResult detect(WaterReading reading, ThresholdProfile profile, List<WaterReading> recentReadings) {
        if (reading.conductivity().doubleValue() > profile.maxConductivity().doubleValue() * 0.95) {
            return new AnomalyDetectionResult(true, AlertType.PREDICTIVE_WARNING, AlertSeverity.MEDIUM,
                    "Predicted conductivity breach in next cycle");
        }
        return AnomalyDetectionResult.normal();
    }
}
