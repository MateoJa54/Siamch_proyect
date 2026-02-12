package com.siamch.application.service;

import com.siamch.domain.model.WaterReading;
import com.siamch.ports.in.ReadingQueryUseCase;
import com.siamch.ports.out.ReadingRepositoryPort;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class ReadingQueryService implements ReadingQueryUseCase {
    private final ReadingRepositoryPort readingRepository;

    public ReadingQueryService(ReadingRepositoryPort readingRepository) {
        this.readingRepository = readingRepository;
    }

    @Override
    public List<WaterReading> list(UUID stationId, Instant from, Instant to) {
        return readingRepository.findByStationAndRange(stationId, from, to);
    }
}
