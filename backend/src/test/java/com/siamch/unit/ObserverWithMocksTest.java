package com.siamch.unit;

import com.siamch.application.patterns.behavioral.observer.AlertCreatedEvent;
import com.siamch.application.patterns.behavioral.observer.AlertEventPublisher;
import com.siamch.application.patterns.behavioral.observer.AlertObserver;
import com.siamch.domain.model.*;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import static org.mockito.Mockito.*;

class ObserverWithMocksTest {

    @Test
    void shouldCallObserverMocks() {
        AlertObserver o1 = mock(AlertObserver.class);
        AlertObserver o2 = mock(AlertObserver.class);
        AlertEventPublisher publisher = new AlertEventPublisher(List.of(o1, o2));

        AlertCreatedEvent event = new AlertCreatedEvent(new Alert(
                UUID.randomUUID(), UUID.randomUUID(), Instant.now(), AlertType.STATISTICAL_ANOMALY,
                AlertSeverity.HIGH, "anomalia", AlertState.NEW, UUID.randomUUID()
        ));

        publisher.publish(event);

        verify(o1, times(1)).onAlertCreated(event);
        verify(o2, times(1)).onAlertCreated(event);
    }
}
