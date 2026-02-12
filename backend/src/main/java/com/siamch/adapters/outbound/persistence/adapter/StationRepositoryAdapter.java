package com.siamch.adapters.outbound.persistence.adapter;

import com.siamch.adapters.outbound.persistence.mapper.StationMapper;
import com.siamch.adapters.outbound.persistence.repository.StationSpringRepository;
import com.siamch.domain.model.Station;
import com.siamch.ports.out.StationRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class StationRepositoryAdapter implements StationRepositoryPort {
    private final StationSpringRepository repository;

    public StationRepositoryAdapter(StationSpringRepository repository) {
        this.repository = repository;
    }

    @Override
    public Station save(Station station) {
        return StationMapper.toDomain(repository.save(StationMapper.toEntity(station)));
    }

    @Override
    public List<Station> findAll() {
        return repository.findAll().stream().map(StationMapper::toDomain).toList();
    }

    @Override
    public Optional<Station> findById(UUID id) {
        return repository.findById(id).map(StationMapper::toDomain);
    }

    @Override
    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
