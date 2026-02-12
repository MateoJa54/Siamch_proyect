package com.siamch.adapters.outbound.persistence.repository;

import com.siamch.adapters.outbound.persistence.entity.StationJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface StationSpringRepository extends JpaRepository<StationJpaEntity, UUID> {
}
