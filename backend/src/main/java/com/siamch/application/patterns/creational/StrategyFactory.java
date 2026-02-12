package com.siamch.application.patterns.creational;

import com.siamch.domain.patterns.strategy.AnomalyDetectionStrategy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class StrategyFactory {
    private final Map<String, AnomalyDetectionStrategy> strategies;
    private final String defaultStrategy;

    public StrategyFactory(List<AnomalyDetectionStrategy> strategies,
                           @Value("${siamch.strategy.default:THRESHOLD}") String defaultStrategy) {
        this.strategies = strategies.stream().collect(Collectors.toMap(s -> s.key().toUpperCase(), Function.identity()));
        this.defaultStrategy = defaultStrategy.toUpperCase();
    }

    public AnomalyDetectionStrategy resolve(String key) {
        String selected = key == null || key.isBlank() ? defaultStrategy : key.toUpperCase();
        return strategies.getOrDefault(selected, strategies.get(defaultStrategy));
    }
}
