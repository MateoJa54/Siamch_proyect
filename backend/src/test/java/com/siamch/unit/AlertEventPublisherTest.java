package com.siamch.unit;

import com.siamch.application.patterns.behavioral.observer.AlertCreatedEvent;
import com.siamch.application.patterns.behavioral.observer.AlertEventPublisher;
import com.siamch.application.patterns.behavioral.observer.AlertObserver;
import com.siamch.domain.model.*;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AlertEventPublisherTest {

    @Test
    void shouldNotifyAllObservers() {
        AtomicInteger count = new AtomicInteger(0);
        AlertObserver o1 = e -> count.incrementAndGet();
        AlertObserver o2 = e -> count.incrementAndGet();

        AlertEventPublisher publisher = new AlertEventPublisher(List.of(o1, o2));
        Alert alert = new Alert(UUID.randomUUID(), UUID.randomUUID(), Instant.now(), AlertType.THRESHOLD_BREACH,
                AlertSeverity.MEDIUM, "test", AlertState.NEW, UUID.randomUUID());

        publisher.publish(new AlertCreatedEvent(alert));

        assertEquals(2, count.get());
    }
}
