package com.siamch.ports.out;

import com.siamch.domain.model.WaterReading;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface ReadingRepositoryPort {
    WaterReading save(WaterReading reading);
    List<WaterReading> findByStationAndRange(UUID stationId, Instant from, Instant to);
    List<WaterReading> findRecentByStation(UUID stationId, int limit);
}
