package com.siamch.application.patterns.behavioral.command;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record IngestReadingCommand(
        UUID stationId,
        Instant timestamp,
        BigDecimal ph,
        BigDecimal temperature,
        BigDecimal turbidity,
        BigDecimal dissolvedOxygen,
        BigDecimal conductivity,
        BigDecimal tds,
        BigDecimal freeChlorine
) implements Command<UUID> {
}
