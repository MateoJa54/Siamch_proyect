package com.siamch.ports.in;

import com.siamch.domain.model.WaterReading;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface ReadingQueryUseCase {
    List<WaterReading> list(UUID stationId, Instant from, Instant to);
}
