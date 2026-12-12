package com.agroflow.irrigation.platform.u202415551.irrigation.interfaces.rest.resources;

import com.agroflow.irrigation.platform.u202415551.irrigation.interfaces.rest.resources.WaterVolumeResource;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

@Schema(name = "RegisterSupplyOrder", description = "Request payload to register a supply order")
public record RegisterSupplyOrderResource(
        @Schema(example = "1")
        @NotNull(message = "{validation.not-null}")
        @Positive(message = "{validation.positive}")
        Long stationId,

        @Schema(example = "AGR456")
        @NotBlank(message = "{validation.not-blank}")
        @Pattern(regexp = "[A-Z]{3}[0-9]{3}", message = "{validation.farm-code}")
        String farmCode,

        @NotNull(message = "{validation.not-null}")
        @Valid
        WaterVolumeResource requestedVolume,

        @Schema(example = "2026-12-01 07:00:00")
        @NotBlank(message = "{validation.not-blank}")
        String requestedAt) {
}
