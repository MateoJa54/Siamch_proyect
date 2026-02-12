package com.siamch.application.patterns.behavioral.command;

import com.siamch.domain.model.Alert;
import com.siamch.ports.out.AlertRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ResolveAlertCommandHandler implements CommandHandler<ResolveAlertCommand, UUID> {
    private final AlertRepositoryPort alertRepository;

    public ResolveAlertCommandHandler(AlertRepositoryPort alertRepository) {
        this.alertRepository = alertRepository;
    }

    @Override
    public Class<ResolveAlertCommand> commandType() {
        return ResolveAlertCommand.class;
    }

    @Override
    public UUID handle(ResolveAlertCommand command) {
        Alert alert = alertRepository.findById(command.alertId()).orElseThrow(() -> new IllegalArgumentException("Alert not found"));
        alert.resolve();
        alertRepository.save(alert);
        return alert.id();
    }
}
