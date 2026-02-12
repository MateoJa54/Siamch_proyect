package com.siamch.adapters.outbound.persistence.repository;

import com.siamch.adapters.outbound.persistence.entity.WaterReadingJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface ReadingSpringRepository extends JpaRepository<WaterReadingJpaEntity, UUID> {
    List<WaterReadingJpaEntity> findByStationIdAndTimestampBetweenOrderByTimestampAsc(UUID stationId, Instant from, Instant to);
    List<WaterReadingJpaEntity> findTop10ByStationIdOrderByTimestampDesc(UUID stationId);
}
