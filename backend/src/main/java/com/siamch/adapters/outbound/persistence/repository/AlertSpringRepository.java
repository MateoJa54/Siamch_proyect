package com.siamch.adapters.outbound.persistence.repository;

import com.siamch.adapters.outbound.persistence.entity.AlertJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AlertSpringRepository extends JpaRepository<AlertJpaEntity, UUID> {
    List<AlertJpaEntity> findByStationIdOrderByTimestampDesc(UUID stationId);
}
