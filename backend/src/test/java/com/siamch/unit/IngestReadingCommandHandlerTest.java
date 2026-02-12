package com.siamch.unit;

import com.siamch.application.patterns.behavioral.command.IngestReadingCommand;
import com.siamch.application.patterns.behavioral.command.IngestReadingCommandHandler;
import com.siamch.application.patterns.structural.WaterMonitoringFacade;
import com.siamch.domain.model.WaterReading;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class IngestReadingCommandHandlerTest {
    @Mock
    private WaterMonitoringFacade facade;

    @InjectMocks
    private IngestReadingCommandHandler handler;

    @Test
    void shouldDispatchToFacade() {
        UUID stationId = UUID.randomUUID();
        UUID readingId = UUID.randomUUID();
        IngestReadingCommand command = new IngestReadingCommand(
                stationId, Instant.now(), BigDecimal.valueOf(7), BigDecimal.valueOf(20), BigDecimal.ONE,
                BigDecimal.valueOf(6), BigDecimal.valueOf(100), BigDecimal.valueOf(120), BigDecimal.valueOf(0.4)
        );

        when(facade.ingest(org.mockito.ArgumentMatchers.any()))
                .thenReturn(new WaterReading(readingId, stationId, command.timestamp(), command.ph(), command.temperature(),
                        command.turbidity(), command.dissolvedOxygen(), command.conductivity(), command.tds(), command.freeChlorine()));

        UUID result = handler.handle(command);

        ArgumentCaptor<WaterReading> captor = ArgumentCaptor.forClass(WaterReading.class);
        verify(facade).ingest(captor.capture());
        assertEquals(stationId, captor.getValue().stationId());
        assertEquals(readingId, result);
    }
}
