package com.siamch.adapters.inbound.web.adapter;

import com.siamch.adapters.inbound.web.dto.GatewayReadingPayload;
import com.siamch.application.patterns.behavioral.command.IngestReadingCommand;
import org.springframework.stereotype.Component;

@Component
public class GatewayReadingPayloadAdapter {

    public IngestReadingCommand adapt(GatewayReadingPayload payload) {
        return new IngestReadingCommand(
                payload.stationId(),
                payload.ts(),
                payload.metrics().ph(),
                payload.metrics().temperature(),
                payload.metrics().turbidity(),
                payload.metrics().dissolvedOxygen(),
                payload.metrics().conductivity(),
                payload.metrics().tds(),
                payload.metrics().freeChlorine()
        );
    }
}
