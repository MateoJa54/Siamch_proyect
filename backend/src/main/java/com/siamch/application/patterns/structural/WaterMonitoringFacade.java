package com.siamch.application.patterns.structural;

import com.siamch.application.patterns.behavioral.observer.AlertCreatedEvent;
import com.siamch.application.patterns.behavioral.observer.AlertEventPublisher;
import com.siamch.application.patterns.creational.StrategyFactory;
import com.siamch.domain.model.Alert;
import com.siamch.domain.model.Station;
import com.siamch.domain.model.ThresholdProfile;
import com.siamch.domain.model.WaterReading;
import com.siamch.domain.patterns.creational.AlertBuilder;
import com.siamch.domain.patterns.strategy.AnomalyDetectionResult;
import com.siamch.domain.patterns.strategy.AnomalyDetectionStrategy;
import com.siamch.ports.out.AlertRepositoryPort;
import com.siamch.ports.out.ReadingRepositoryPort;
import com.siamch.ports.out.StationRepositoryPort;
import com.siamch.ports.out.ThresholdProfilePort;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class WaterMonitoringFacade {
    private final ReadingRepositoryPort readingRepository;
    private final AlertRepositoryPort alertRepository;
    private final StationRepositoryPort stationRepository;
    private final ThresholdProfilePort thresholdProfilePort;
    private final StrategyFactory strategyFactory;
    private final AlertEventPublisher eventPublisher;

    public WaterMonitoringFacade(ReadingRepositoryPort readingRepository,
                                 AlertRepositoryPort alertRepository,
                                 StationRepositoryPort stationRepository,
                                 ThresholdProfilePort thresholdProfilePort,
                                 StrategyFactory strategyFactory,
                                 AlertEventPublisher eventPublisher) {
        this.readingRepository = readingRepository;
        this.alertRepository = alertRepository;
        this.stationRepository = stationRepository;
        this.thresholdProfilePort = thresholdProfilePort;
        this.strategyFactory = strategyFactory;
        this.eventPublisher = eventPublisher;
    }

    public WaterReading ingest(WaterReading reading) {
        stationRepository.findById(reading.stationId())
                .orElseThrow(() -> new IllegalArgumentException("Station not found"));

        WaterReading persisted = readingRepository.save(reading);
        Station station = stationRepository.findById(reading.stationId()).orElseThrow();
        ThresholdProfile profile = thresholdProfilePort.resolveForStation(station.id());
        List<WaterReading> recent = readingRepository.findRecentByStation(station.id(), 10);
        AnomalyDetectionStrategy strategy = strategyFactory.resolve(station.strategyKey());
        AnomalyDetectionResult result = strategy.detect(persisted, profile, recent);

        if (result.anomalous()) {
            Alert alert = new AlertBuilder()
                    .stationId(station.id())
                    .type(result.type())
                    .severity(result.severity())
                    .message(result.message())
                    .readingId(persisted.id())
                    .build();
            Alert saved = alertRepository.save(alert);
            eventPublisher.publish(new AlertCreatedEvent(saved));
        }
        return persisted;
    }
}
