package com.agroflow.irrigation.platform.u202415551.irrigation.interfaces.rest.transform;

import com.agroflow.irrigation.platform.u202415551.irrigation.domain.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202415551.irrigation.interfaces.rest.resources.WaterStationResource;
import com.agroflow.irrigation.platform.u202415551.irrigation.interfaces.rest.resources.WaterVolumeResource;

public final class WaterStationResourceFromEntityAssembler {

    private WaterStationResourceFromEntityAssembler() {
    }

    public static WaterStationResource toResourceFromEntity(WaterStation waterStation) {
        return new WaterStationResource(
                waterStation.getId(),
                waterStation.getStationCode(),
                waterStation.getLocationCode(),
                new WaterVolumeResource(
                        waterStation.getAvailableVolume().amount(),
                        waterStation.getAvailableVolume().unit().name()),
                waterStation.getActiveOrderId(),
                waterStation.getStationStatus().name());
    }
}
