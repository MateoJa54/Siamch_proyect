package com.siamch.application.patterns.behavioral.command;

import com.siamch.application.patterns.structural.WaterMonitoringFacade;
import com.siamch.domain.model.WaterReading;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class IngestReadingCommandHandler implements CommandHandler<IngestReadingCommand, UUID> {
    private final WaterMonitoringFacade facade;

    public IngestReadingCommandHandler(WaterMonitoringFacade facade) {
        this.facade = facade;
    }

    @Override
    public Class<IngestReadingCommand> commandType() {
        return IngestReadingCommand.class;
    }

    @Override
    public UUID handle(IngestReadingCommand command) {
        WaterReading reading = new WaterReading(
                UUID.randomUUID(),
                command.stationId(),
                command.timestamp(),
                command.ph(),
                command.temperature(),
                command.turbidity(),
                command.dissolvedOxygen(),
                command.conductivity(),
                command.tds(),
                command.freeChlorine()
        );
        return facade.ingest(reading).id();
    }
}
