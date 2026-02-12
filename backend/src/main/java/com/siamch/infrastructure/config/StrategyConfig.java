package com.siamch.infrastructure.config;

import com.siamch.domain.patterns.strategy.MockPredictionStrategy;
import com.siamch.domain.patterns.strategy.ThresholdStrategy;
import com.siamch.domain.patterns.strategy.ZScoreStrategy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StrategyConfig {
    @Bean
    public ThresholdStrategy thresholdStrategy() {
        return new ThresholdStrategy();
    }

    @Bean
    public ZScoreStrategy zScoreStrategy() {
        return new ZScoreStrategy();
    }

    @Bean
    public MockPredictionStrategy mockPredictionStrategy() {
        return new MockPredictionStrategy();
    }
}
