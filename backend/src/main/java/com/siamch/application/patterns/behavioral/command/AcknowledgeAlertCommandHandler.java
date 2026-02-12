package com.siamch.application.patterns.behavioral.command;

import com.siamch.domain.model.Alert;
import com.siamch.ports.out.AlertRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class AcknowledgeAlertCommandHandler implements CommandHandler<AcknowledgeAlertCommand, UUID> {
    private final AlertRepositoryPort alertRepository;

    public AcknowledgeAlertCommandHandler(AlertRepositoryPort alertRepository) {
        this.alertRepository = alertRepository;
    }

    @Override
    public Class<AcknowledgeAlertCommand> commandType() {
        return AcknowledgeAlertCommand.class;
    }

    @Override
    public UUID handle(AcknowledgeAlertCommand command) {
        Alert alert = alertRepository.findById(command.alertId()).orElseThrow(() -> new IllegalArgumentException("Alert not found"));
        alert.acknowledge();
        alertRepository.save(alert);
        return alert.id();
    }
}
