package com.siamch.unit;

import com.siamch.application.patterns.behavioral.command.AcknowledgeAlertCommand;
import com.siamch.application.patterns.behavioral.command.AcknowledgeAlertCommandHandler;
import com.siamch.domain.model.*;
import com.siamch.ports.out.AlertRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AcknowledgeAlertCommandHandlerTest {

    @Mock
    AlertRepositoryPort alertRepository;

    @InjectMocks
    AcknowledgeAlertCommandHandler handler;

    @Test
    void shouldAcknowledgeAlert() {
        UUID id = UUID.randomUUID();
        Alert alert = new Alert(id, UUID.randomUUID(), Instant.now(), AlertType.THRESHOLD_BREACH,
                AlertSeverity.MEDIUM, "m", AlertState.NEW, UUID.randomUUID());

        when(alertRepository.findById(id)).thenReturn(Optional.of(alert));

        UUID result = handler.handle(new AcknowledgeAlertCommand(id));

        assertEquals(id, result);
        assertEquals(AlertState.ACKED, alert.state());
        verify(alertRepository).save(alert);
    }
}
