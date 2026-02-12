package com.siamch.adapters.outbound.persistence.adapter;

import com.siamch.adapters.outbound.persistence.mapper.AlertMapper;
import com.siamch.adapters.outbound.persistence.repository.AlertSpringRepository;
import com.siamch.domain.model.Alert;
import com.siamch.ports.out.AlertRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class AlertRepositoryAdapter implements AlertRepositoryPort {
    private final AlertSpringRepository repository;

    public AlertRepositoryAdapter(AlertSpringRepository repository) {
        this.repository = repository;
    }

    @Override
    public Alert save(Alert alert) {
        return AlertMapper.toDomain(repository.save(AlertMapper.toEntity(alert)));
    }

    @Override
    public Optional<Alert> findById(UUID id) {
        return repository.findById(id).map(AlertMapper::toDomain);
    }

    @Override
    public List<Alert> findByStation(UUID stationId) {
        return repository.findByStationIdOrderByTimestampDesc(stationId).stream().map(AlertMapper::toDomain).toList();
    }

    @Override
    public List<Alert> findAll() {
        return repository.findAll().stream().map(AlertMapper::toDomain).toList();
    }
}
