package com.siamch.adapters.inbound.web.dto;

import jakarta.validation.constraints.NotBlank;

public record StationRequest(
        @NotBlank String name,
        @NotBlank String location,
        String strategyKey
) {
}
