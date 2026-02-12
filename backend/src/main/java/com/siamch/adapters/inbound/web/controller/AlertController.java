package com.siamch.adapters.inbound.web.controller;

import com.siamch.adapters.inbound.web.dto.AlertResponse;
import com.siamch.application.patterns.behavioral.command.AcknowledgeAlertCommand;
import com.siamch.application.patterns.behavioral.command.CommandBus;
import com.siamch.application.patterns.behavioral.command.ResolveAlertCommand;
import com.siamch.domain.model.Alert;
import com.siamch.ports.in.AlertUseCase;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/alerts")
public class AlertController {
    private final AlertUseCase alertUseCase;
    private final CommandBus commandBus;

    public AlertController(AlertUseCase alertUseCase, CommandBus commandBus) {
        this.alertUseCase = alertUseCase;
        this.commandBus = commandBus;
    }

    @GetMapping
    public List<AlertResponse> list(@RequestParam(required = false) UUID stationId) {
        return alertUseCase.list(stationId).stream().map(this::toResponse).toList();
    }

    @PatchMapping("/{id}/ack")
    public Map<String, UUID> ack(@PathVariable UUID id) {
        UUID result = commandBus.dispatch(new AcknowledgeAlertCommand(id));
        return Map.of("id", result);
    }

    @PatchMapping("/{id}/resolve")
    public Map<String, UUID> resolve(@PathVariable UUID id) {
        UUID result = commandBus.dispatch(new ResolveAlertCommand(id));
        return Map.of("id", result);
    }

    private AlertResponse toResponse(Alert alert) {
        return new AlertResponse(alert.id(), alert.stationId(), alert.timestamp(), alert.type(), alert.severity(),
                alert.message(), alert.state(), alert.triggeredByReadingId());
    }
}
