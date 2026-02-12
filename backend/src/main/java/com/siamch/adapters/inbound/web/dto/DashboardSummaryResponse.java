package com.siamch.adapters.inbound.web.dto;

import java.util.List;

public record DashboardSummaryResponse(
        int totalStations,
        int totalAlerts,
        long readingsLast24h,
        long criticalAlerts,
        List<ReadingResponse> latestReadings
) {
}
