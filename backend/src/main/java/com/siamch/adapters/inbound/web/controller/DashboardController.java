package com.siamch.adapters.inbound.web.controller;

import com.siamch.adapters.inbound.web.dto.DashboardSummaryResponse;
import com.siamch.adapters.inbound.web.dto.ReadingResponse;
import com.siamch.application.service.DashboardService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/summary")
    public DashboardSummaryResponse summary() {
        DashboardService.DashboardSummary s = dashboardService.summary();
        return new DashboardSummaryResponse(
                s.totalStations(),
                s.totalAlerts(),
                s.readingsLast24h(),
                s.criticalAlerts(),
                s.latestReadings().stream().map(r -> new ReadingResponse(
                        r.id(), r.stationId(), r.timestamp(), r.ph(), r.temperature(), r.turbidity(),
                        r.dissolvedOxygen(), r.conductivity(), r.tds(), r.freeChlorine())).toList()
        );
    }
}
