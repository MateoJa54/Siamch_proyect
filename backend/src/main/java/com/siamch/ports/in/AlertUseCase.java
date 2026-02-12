package com.siamch.ports.in;

import com.siamch.domain.model.Alert;

import java.util.List;
import java.util.UUID;

public interface AlertUseCase {
    List<Alert> list(UUID stationId);
    Alert get(UUID id);
}
