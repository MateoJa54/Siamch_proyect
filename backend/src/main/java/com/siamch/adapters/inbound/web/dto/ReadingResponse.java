package com.siamch.adapters.inbound.web.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record ReadingResponse(
        UUID id,
        UUID stationId,
        Instant timestamp,
        BigDecimal ph,
        BigDecimal temperature,
        BigDecimal turbidity,
        BigDecimal dissolvedOxygen,
        BigDecimal conductivity,
        BigDecimal tds,
        BigDecimal freeChlorine
) {
}
