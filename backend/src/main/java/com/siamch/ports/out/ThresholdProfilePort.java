package com.siamch.ports.out;

import com.siamch.domain.model.ThresholdProfile;

import java.util.UUID;

public interface ThresholdProfilePort {
    ThresholdProfile resolveForStation(UUID stationId);
}
