package com.siamch.ports.out;

import com.siamch.domain.model.Alert;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AlertRepositoryPort {
    Alert save(Alert alert);
    Optional<Alert> findById(UUID id);
    List<Alert> findByStation(UUID stationId);
    List<Alert> findAll();
}
