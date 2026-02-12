package com.siamch.ports.out;

import com.siamch.domain.model.Station;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface StationRepositoryPort {
    Station save(Station station);
    List<Station> findAll();
    Optional<Station> findById(UUID id);
    void delete(UUID id);
}
