package com.siamch.adapters.outbound.persistence.mapper;

import com.siamch.adapters.outbound.persistence.entity.StationJpaEntity;
import com.siamch.domain.model.Station;

public final class StationMapper {
    private StationMapper() {}

    public static StationJpaEntity toEntity(Station station) {
        StationJpaEntity entity = new StationJpaEntity();
        entity.setId(station.id());
        entity.setName(station.name());
        entity.setLocation(station.location());
        entity.setStrategyKey(station.strategyKey());
        return entity;
    }

    public static Station toDomain(StationJpaEntity entity) {
        return new Station(entity.getId(), entity.getName(), entity.getLocation(), entity.getStrategyKey());
    }
}
