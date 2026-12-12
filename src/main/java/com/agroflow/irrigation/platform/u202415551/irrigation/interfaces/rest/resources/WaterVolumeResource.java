package com.agroflow.irrigation.platform.u202415551.irrigation.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Schema(name = "WaterVolume", description = "Water volume expressed as an amount and a unit")
public record WaterVolumeResource(
        @Schema(example = "18.5")
        @NotNull(message = "{validation.not-null}")
        BigDecimal amount,

        @Schema(example = "M3", allowableValues = {"M3", "L"})
        @NotBlank(message = "{validation.not-blank}")
        String unit) {
}
