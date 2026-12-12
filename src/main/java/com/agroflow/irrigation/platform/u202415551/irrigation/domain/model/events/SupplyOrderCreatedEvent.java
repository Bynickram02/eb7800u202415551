package com.agroflow.irrigation.platform.u202415551.irrigation.domain.model.events;

import com.agroflow.irrigation.platform.u202415551.shared.domain.model.valueobjects.WaterVolume;

import java.time.LocalDateTime;

public record SupplyOrderCreatedEvent(
        Long stationId,
        Long orderId,
        WaterVolume requestedVolume,
        LocalDateTime requestedAt) {
}
