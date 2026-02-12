package com.siamch.unit;

import com.siamch.domain.model.ThresholdProfile;
import com.siamch.domain.model.WaterReading;
import com.siamch.domain.patterns.strategy.ThresholdStrategy;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ThresholdStrategyTest {

    @Test
    void shouldDetectPhOutOfRange() {
        ThresholdStrategy strategy = new ThresholdStrategy();
        WaterReading reading = new WaterReading(UUID.randomUUID(), UUID.randomUUID(), Instant.now(),
                BigDecimal.valueOf(9.2), BigDecimal.valueOf(22), BigDecimal.valueOf(1),
                BigDecimal.valueOf(7), BigDecimal.valueOf(100), BigDecimal.valueOf(120), BigDecimal.valueOf(0.5));

        var result = strategy.detect(reading, ThresholdProfile.defaults(), List.of());

        assertTrue(result.anomalous());
        assertEquals("pH out of range", result.message());
    }
}
