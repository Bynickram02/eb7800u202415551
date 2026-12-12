package com.agroflow.irrigation.platform.u202415551.irrigation.infrastructure.persistence.jpa.assemblers;

import com.agroflow.irrigation.platform.u202415551.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202415551.irrigation.infrastructure.persistence.jpa.entities.WaterStationPersistenceEntity;
import com.agroflow.irrigation.platform.u202415551.shared.domain.model.valueobjects.WaterVolume;

public final class WaterStationPersistenceAssembler {

    private WaterStationPersistenceAssembler() {
    }

    public static WaterStation toDomainFromPersistence(WaterStationPersistenceEntity entity) {
        return WaterStation.reconstitute(
                entity.getId(),
                entity.getVersion(),
                entity.getStationCode(),
                entity.getLocationCode(),
                new WaterVolume(entity.getAvailableVolumeAmount(), entity.getAvailableVolumeUnit()),
                entity.getActiveOrderId());
    }

    public static WaterStationPersistenceEntity toPersistenceFromDomain(WaterStation waterStation) {
        var entity = new WaterStationPersistenceEntity();
        entity.setId(waterStation.getId());
        entity.setVersion(waterStation.getVersion());
        entity.setStationCode(waterStation.getStationCode());
        entity.setLocationCode(waterStation.getLocationCode());
        entity.setAvailableVolumeAmount(waterStation.getAvailableVolume().amount());
        entity.setAvailableVolumeUnit(waterStation.getAvailableVolume().unit());
        entity.setActiveOrderId(waterStation.getActiveOrderId());
        return entity;
    }
}
