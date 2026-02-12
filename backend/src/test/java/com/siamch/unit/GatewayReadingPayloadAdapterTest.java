package com.siamch.unit;

import com.siamch.adapters.inbound.web.adapter.GatewayReadingPayloadAdapter;
import com.siamch.adapters.inbound.web.dto.GatewayReadingPayload;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GatewayReadingPayloadAdapterTest {

    @Test
    void shouldAdaptGatewayPayload() {
        GatewayReadingPayload payload = new GatewayReadingPayload(
                UUID.randomUUID(),
                Instant.parse("2026-01-01T00:00:00Z"),
                new GatewayReadingPayload.GatewayMetrics(
                        BigDecimal.valueOf(7.2), BigDecimal.valueOf(21), BigDecimal.ONE,
                        BigDecimal.valueOf(6), BigDecimal.valueOf(120), BigDecimal.valueOf(180), BigDecimal.valueOf(0.4)
                )
        );

        var command = new GatewayReadingPayloadAdapter().adapt(payload);
        assertEquals(payload.stationId(), command.stationId());
        assertEquals(payload.ts(), command.timestamp());
    }
}
