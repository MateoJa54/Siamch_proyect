package com.siamch.adapters.inbound.web.controller;

import com.siamch.adapters.inbound.web.adapter.GatewayReadingPayloadAdapter;
import com.siamch.adapters.inbound.web.dto.GatewayReadingPayload;
import com.siamch.adapters.inbound.web.dto.ReadingIngestRequest;
import com.siamch.adapters.inbound.web.dto.ReadingResponse;
import com.siamch.application.patterns.behavioral.command.CommandBus;
import com.siamch.application.patterns.behavioral.command.IngestReadingCommand;
import com.siamch.domain.model.WaterReading;
import com.siamch.ports.in.ReadingQueryUseCase;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/readings")
public class ReadingController {
    private final CommandBus commandBus;
    private final ReadingQueryUseCase readingQueryUseCase;
    private final GatewayReadingPayloadAdapter gatewayAdapter;

    public ReadingController(CommandBus commandBus,
                             ReadingQueryUseCase readingQueryUseCase,
                             GatewayReadingPayloadAdapter gatewayAdapter) {
        this.commandBus = commandBus;
        this.readingQueryUseCase = readingQueryUseCase;
        this.gatewayAdapter = gatewayAdapter;
    }

    @PostMapping
    public Map<String, UUID> ingest(@Valid @RequestBody ReadingIngestRequest request) {
        UUID id = commandBus.dispatch(new IngestReadingCommand(
                request.stationId(), request.timestamp(), request.ph(), request.temperature(), request.turbidity(),
                request.dissolvedOxygen(), request.conductivity(), request.tds(), request.freeChlorine()
        ));
        return Map.of("id", id);
    }

    @PostMapping("/gateway")
    public Map<String, UUID> ingestGateway(@Valid @RequestBody GatewayReadingPayload payload) {
        UUID id = commandBus.dispatch(gatewayAdapter.adapt(payload));
        return Map.of("id", id);
    }

    @GetMapping
    public List<ReadingResponse> list(@RequestParam UUID stationId,
                                      @RequestParam Instant from,
                                      @RequestParam Instant to) {
        return readingQueryUseCase.list(stationId, from, to).stream().map(this::toResponse).toList();
    }

    private ReadingResponse toResponse(WaterReading reading) {
        return new ReadingResponse(
                reading.id(), reading.stationId(), reading.timestamp(), reading.ph(), reading.temperature(),
                reading.turbidity(), reading.dissolvedOxygen(), reading.conductivity(), reading.tds(), reading.freeChlorine()
        );
    }
}
