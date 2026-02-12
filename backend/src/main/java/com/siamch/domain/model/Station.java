package com.siamch.domain.model;

import java.util.UUID;

public record Station(
        UUID id,
        String name,
        String location,
        String strategyKey
) {
}
