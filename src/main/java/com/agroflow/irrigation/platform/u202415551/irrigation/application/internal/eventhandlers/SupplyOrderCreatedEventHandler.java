package com.agroflow.irrigation.platform.u202415551.irrigation.application.internal.eventhandlers;

import com.agroflow.irrigation.platform.u202415551.irrigation.application.commands.AssignOrderToWaterStationCommand;
import com.agroflow.irrigation.platform.u202415551.irrigation.application.commandservices.WaterStationCommandService;
import com.agroflow.irrigation.platform.u202415551.irrigation.domain.model.events.SupplyOrderCreatedEvent;
import com.agroflow.irrigation.platform.u202415551.shared.application.result.ApplicationError;
import com.agroflow.irrigation.platform.u202415551.shared.application.result.ApplicationErrorException;
import com.agroflow.irrigation.platform.u202415551.shared.application.result.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

/**
 * @author Nickolas Ramirez
 */
@Service
@RequiredArgsConstructor
public class SupplyOrderCreatedEventHandler {

    private final WaterStationCommandService waterStationCommandService;

    @EventListener
    public void on(SupplyOrderCreatedEvent event) {
        var command = new AssignOrderToWaterStationCommand(event.stationId(), event.orderId(), event.requestedVolume());
        var result = waterStationCommandService.handle(command);
        if (result instanceof Result.Failure<Long, ApplicationError> failure) {
            throw new ApplicationErrorException(failure.error());
        }
    }
}
