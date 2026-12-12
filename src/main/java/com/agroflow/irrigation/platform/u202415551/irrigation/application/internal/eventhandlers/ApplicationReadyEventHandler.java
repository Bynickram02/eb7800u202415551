package com.agroflow.irrigation.platform.u202415551.irrigation.application.internal.eventhandlers;

import com.agroflow.irrigation.platform.u202415551.irrigation.application.commands.SeedWaterStationsCommand;
import com.agroflow.irrigation.platform.u202415551.irrigation.application.commandservices.WaterStationCommandService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ApplicationReadyEventHandler {

    private final WaterStationCommandService waterStationCommandService;

    @EventListener(ApplicationReadyEvent.class)
    public void on(ApplicationReadyEvent event) {
        waterStationCommandService.handle(new SeedWaterStationsCommand());
    }
}
