package com.siamch.adapters.inbound.web.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record GatewayReadingPayload(
        @NotNull UUID stationId,
        @NotNull Instant ts,
        @NotNull @Valid GatewayMetrics metrics
) {
    public record GatewayMetrics(
            @NotNull BigDecimal ph,
            @NotNull BigDecimal temperature,
            @NotNull BigDecimal turbidity,
            @NotNull BigDecimal dissolvedOxygen,
            @NotNull BigDecimal conductivity,
            @NotNull BigDecimal tds,
            @NotNull BigDecimal freeChlorine
    ) {}
}
