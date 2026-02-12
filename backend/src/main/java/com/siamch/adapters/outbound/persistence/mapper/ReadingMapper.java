package com.siamch.adapters.outbound.persistence.mapper;

import com.siamch.adapters.outbound.persistence.entity.WaterReadingJpaEntity;
import com.siamch.domain.model.WaterReading;

public final class ReadingMapper {
    private ReadingMapper() {}

    public static WaterReadingJpaEntity toEntity(WaterReading reading) {
        WaterReadingJpaEntity entity = new WaterReadingJpaEntity();
        entity.setId(reading.id());
        entity.setStationId(reading.stationId());
        entity.setTimestamp(reading.timestamp());
        entity.setPh(reading.ph());
        entity.setTemperature(reading.temperature());
        entity.setTurbidity(reading.turbidity());
        entity.setDissolvedOxygen(reading.dissolvedOxygen());
        entity.setConductivity(reading.conductivity());
        entity.setTds(reading.tds());
        entity.setFreeChlorine(reading.freeChlorine());
        return entity;
    }

    public static WaterReading toDomain(WaterReadingJpaEntity entity) {
        return new WaterReading(
                entity.getId(),
                entity.getStationId(),
                entity.getTimestamp(),
                entity.getPh(),
                entity.getTemperature(),
                entity.getTurbidity(),
                entity.getDissolvedOxygen(),
                entity.getConductivity(),
                entity.getTds(),
                entity.getFreeChlorine()
        );
    }
}
