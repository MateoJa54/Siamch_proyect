package com.siamch.adapters.outbound.persistence.adapter;

import com.siamch.domain.model.ThresholdProfile;
import com.siamch.ports.out.ThresholdProfilePort;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class DefaultThresholdProfileAdapter implements ThresholdProfilePort {
    @Override
    public ThresholdProfile resolveForStation(UUID stationId) {
        return ThresholdProfile.defaults();
    }
}
