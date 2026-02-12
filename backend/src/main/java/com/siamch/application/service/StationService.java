package com.siamch.application.service;

import com.siamch.domain.model.Station;
import com.siamch.ports.in.StationUseCase;
import com.siamch.ports.out.StationRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class StationService implements StationUseCase {
    private final StationRepositoryPort stationRepository;

    public StationService(StationRepositoryPort stationRepository) {
        this.stationRepository = stationRepository;
    }

    @Override
    public Station create(Station station) {
        return stationRepository.save(station);
    }

    @Override
    public List<Station> list() {
        return stationRepository.findAll();
    }

    @Override
    public Station get(UUID id) {
        return stationRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Station not found"));
    }

    @Override
    public Station update(UUID id, Station station) {
        Station existing = get(id);
        Station updated = new Station(existing.id(), station.name(), station.location(), station.strategyKey());
        return stationRepository.save(updated);
    }

    @Override
    public void delete(UUID id) {
        stationRepository.delete(id);
    }
}
