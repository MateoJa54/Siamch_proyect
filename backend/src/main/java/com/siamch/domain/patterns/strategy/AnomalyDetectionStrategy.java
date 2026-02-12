package com.siamch.domain.patterns.strategy;

import com.siamch.domain.model.ThresholdProfile;
import com.siamch.domain.model.WaterReading;

import java.util.List;

public interface AnomalyDetectionStrategy {
    String key();
    AnomalyDetectionResult detect(WaterReading reading, ThresholdProfile profile, List<WaterReading> recentReadings);
}
