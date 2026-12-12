package com.agroflow.irrigation.platform.u202415551.irrigation.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "WaterStation", description = "Water station with its available volume")
public record WaterStationResource(
        Long id,
        @Schema(example = "AF-310001") String stationCode,
        @Schema(example = "ICA01") String locationCode,
        WaterVolumeResource availableVolume,
        Long activeOrderId,
        @Schema(example = "AVAILABLE") String stationStatus) {
}
