package com.siamch.domain.model;

import java.math.BigDecimal;

public record ThresholdProfile(
        BigDecimal minPh,
        BigDecimal maxPh,
        BigDecimal maxTemperature,
        BigDecimal maxTurbidity,
        BigDecimal minDissolvedOxygen,
        BigDecimal maxConductivity,
        BigDecimal maxTds,
        BigDecimal minFreeChlorine,
        BigDecimal maxFreeChlorine
) {
    public static ThresholdProfile defaults() {
        return new ThresholdProfile(
                BigDecimal.valueOf(6.5),
                BigDecimal.valueOf(8.5),
                BigDecimal.valueOf(30),
                BigDecimal.valueOf(5),
                BigDecimal.valueOf(5),
                BigDecimal.valueOf(500),
                BigDecimal.valueOf(500),
                BigDecimal.valueOf(0.2),
                BigDecimal.valueOf(1.5)
        );
    }
}
