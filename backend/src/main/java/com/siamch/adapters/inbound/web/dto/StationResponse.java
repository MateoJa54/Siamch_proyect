package com.siamch.adapters.inbound.web.dto;

import java.util.UUID;

public record StationResponse(
        UUID id,
        String name,
        String location,
        String strategyKey
) {
}
