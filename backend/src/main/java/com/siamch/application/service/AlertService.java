package com.siamch.application.service;

import com.siamch.domain.model.Alert;
import com.siamch.ports.in.AlertUseCase;
import com.siamch.ports.out.AlertRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class AlertService implements AlertUseCase {
    private final AlertRepositoryPort alertRepository;

    public AlertService(AlertRepositoryPort alertRepository) {
        this.alertRepository = alertRepository;
    }

    @Override
    public List<Alert> list(UUID stationId) {
        return stationId == null ? alertRepository.findAll() : alertRepository.findByStation(stationId);
    }

    @Override
    public Alert get(UUID id) {
        return alertRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Alert not found"));
    }
}
