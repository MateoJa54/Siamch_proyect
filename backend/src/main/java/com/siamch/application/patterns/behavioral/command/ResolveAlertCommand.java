package com.siamch.application.patterns.behavioral.command;

import java.util.UUID;

public record ResolveAlertCommand(UUID alertId) implements Command<UUID> {
}
