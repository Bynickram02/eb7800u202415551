package com.agroflow.irrigation.platform.u202415551.irrigation.application.commands;

import com.agroflow.irrigation.platform.u202415551.shared.domain.model.valueobjects.WaterVolume;

import java.time.LocalDateTime;

public record RegisterSupplyOrderCommand(
        Long stationId,
        String farmCode,
        WaterVolume requestedVolume,
        LocalDateTime requestedAt) {
}
