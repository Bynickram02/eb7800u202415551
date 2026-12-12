package com.agroflow.irrigation.platform.u202415551.irrigation.application.internal.commandservices;

import com.agroflow.irrigation.platform.u202415551.irrigation.domain.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202415551.shared.application.result.ApplicationError;
import com.agroflow.irrigation.platform.u202415551.shared.domain.model.valueobjects.WaterVolume;

import java.util.Optional;

final class WaterStationSupplyRules {

    private WaterStationSupplyRules() {
    }

    static Optional<ApplicationError> validate(WaterStation waterStation, WaterVolume requested) {
        if (!waterStation.isEligibleForSupply()) {
            return Optional.of(ApplicationError.conflict("water_station_unavailable", "Water station is unavailable."));
        }
        if (!waterStation.supportsUnitOf(requested)) {
            return Optional.of(ApplicationError.unprocessable("volume_unit_mismatch", "Volume unit does not match."));
        }
        if (!waterStation.hasEnoughVolumeFor(requested)) {
            return Optional.of(ApplicationError.unprocessable("insufficient_volume", "Insufficient available water volume."));
        }
        return Optional.empty();
    }
}
