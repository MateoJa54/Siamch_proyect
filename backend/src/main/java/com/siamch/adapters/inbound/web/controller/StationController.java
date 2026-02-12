package com.siamch.adapters.inbound.web.controller;

import com.siamch.adapters.inbound.web.dto.StationRequest;
import com.siamch.adapters.inbound.web.dto.StationResponse;
import com.siamch.domain.model.Station;
import com.siamch.ports.in.StationUseCase;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/stations")
public class StationController {
    private final StationUseCase stationUseCase;

    public StationController(StationUseCase stationUseCase) {
        this.stationUseCase = stationUseCase;
    }

    @PostMapping
    public StationResponse create(@Valid @RequestBody StationRequest request) {
        Station created = stationUseCase.create(new Station(UUID.randomUUID(), request.name(), request.location(),
                request.strategyKey() == null ? "THRESHOLD" : request.strategyKey()));
        return toResponse(created);
    }

    @GetMapping
    public List<StationResponse> list() {
        return stationUseCase.list().stream().map(this::toResponse).toList();
    }

    @GetMapping("/{id}")
    public StationResponse get(@PathVariable UUID id) {
        return toResponse(stationUseCase.get(id));
    }

    @PutMapping("/{id}")
    public StationResponse update(@PathVariable UUID id, @Valid @RequestBody StationRequest request) {
        Station updated = stationUseCase.update(id, new Station(id, request.name(), request.location(),
                request.strategyKey() == null ? "THRESHOLD" : request.strategyKey()));
        return toResponse(updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        stationUseCase.delete(id);
    }

    private StationResponse toResponse(Station station) {
        return new StationResponse(station.id(), station.name(), station.location(), station.strategyKey());
    }
}
