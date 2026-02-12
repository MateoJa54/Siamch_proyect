package com.siamch.ports.in;

import com.siamch.domain.model.Station;

import java.util.List;
import java.util.UUID;

public interface StationUseCase {
    Station create(Station station);
    List<Station> list();
    Station get(UUID id);
    Station update(UUID id, Station station);
    void delete(UUID id);
}
