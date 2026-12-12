package com.agroflow.irrigation.platform.u202415551.irrigation.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "SupplyOrder", description = "Registered supply order")
public record SupplyOrderResource(
        Long id,
        Long stationId,
        String farmCode,
        WaterVolumeResource requestedVolume,
        @Schema(example = "2026-12-01 07:00:00") String requestedAt,
        @Schema(example = "PENDING") String orderStatus) {
}
