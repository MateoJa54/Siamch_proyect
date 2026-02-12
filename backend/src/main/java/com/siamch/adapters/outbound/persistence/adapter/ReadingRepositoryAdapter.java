package com.siamch.adapters.outbound.persistence.adapter;

import com.siamch.adapters.outbound.persistence.mapper.ReadingMapper;
import com.siamch.adapters.outbound.persistence.repository.ReadingSpringRepository;
import com.siamch.domain.model.WaterReading;
import com.siamch.ports.out.ReadingRepositoryPort;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Component
public class ReadingRepositoryAdapter implements ReadingRepositoryPort {
    private final ReadingSpringRepository repository;

    public ReadingRepositoryAdapter(ReadingSpringRepository repository) {
        this.repository = repository;
    }

    @Override
    public WaterReading save(WaterReading reading) {
        return ReadingMapper.toDomain(repository.save(ReadingMapper.toEntity(reading)));
    }

    @Override
    public List<WaterReading> findByStationAndRange(UUID stationId, Instant from, Instant to) {
        return repository.findByStationIdAndTimestampBetweenOrderByTimestampAsc(stationId, from, to)
                .stream().map(ReadingMapper::toDomain).toList();
    }

    @Override
    public List<WaterReading> findRecentByStation(UUID stationId, int limit) {
        return repository.findTop10ByStationIdOrderByTimestampDesc(stationId).stream().map(ReadingMapper::toDomain).toList();
    }
}
