package com.siamch.application.patterns.behavioral.command;

import java.util.UUID;

public record AcknowledgeAlertCommand(UUID alertId) implements Command<UUID> {
}
