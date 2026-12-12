package com.agroflow.irrigation.platform.u202415551.irrigation.application.commands;

import com.agroflow.irrigation.platform.u202415551.shared.domain.model.valueobjects.WaterVolume;

public record AssignOrderToWaterStationCommand(Long stationId, Long orderId, WaterVolume requestedVolume) {
}
