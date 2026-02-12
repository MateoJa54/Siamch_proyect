package com.siamch.application.service;

import com.siamch.domain.model.Alert;
import com.siamch.domain.model.AlertSeverity;
import com.siamch.domain.model.WaterReading;
import com.siamch.ports.out.AlertRepositoryPort;
import com.siamch.ports.out.ReadingRepositoryPort;
import com.siamch.ports.out.StationRepositoryPort;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class DashboardService {
    private final StationRepositoryPort stationRepository;
    private final ReadingRepositoryPort readingRepository;
    private final AlertRepositoryPort alertRepository;

    public DashboardService(StationRepositoryPort stationRepository,
                            ReadingRepositoryPort readingRepository,
                            AlertRepositoryPort alertRepository) {
        this.stationRepository = stationRepository;
        this.readingRepository = readingRepository;
        this.alertRepository = alertRepository;
    }

    public DashboardSummary summary() {
        var stations = stationRepository.findAll();
        var alerts = alertRepository.findAll();

        Map<AlertSeverity, Long> severityCount = alerts.stream()
                .collect(Collectors.groupingBy(Alert::severity, Collectors.counting()));

        var latestReadings = stations.stream()
                .map(s -> readingRepository.findRecentByStation(s.id(), 1).stream().findFirst().orElse(null))
                .filter(r -> r != null)
                .sorted(Comparator.comparing(WaterReading::timestamp).reversed())
                .limit(5)
                .toList();

        long readingsLast24h = stations.stream()
                .map(s -> readingRepository.findByStationAndRange(s.id(), Instant.now().minus(1, ChronoUnit.DAYS), Instant.now()))
                .mapToLong(java.util.List::size)
                .sum();

        return new DashboardSummary(
                stations.size(),
                alerts.size(),
                readingsLast24h,
                severityCount.getOrDefault(AlertSeverity.CRITICAL, 0L),
                latestReadings
        );
    }

    public record DashboardSummary(
            int totalStations,
            int totalAlerts,
            long readingsLast24h,
            long criticalAlerts,
            java.util.List<WaterReading> latestReadings
    ) {}
}
