package com.agroflow.irrigation.platform.u202415551.irrigation.infrastructure.persistence.jpa.assemblers;

import com.agroflow.irrigation.platform.u202415551.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u202415551.irrigation.infrastructure.persistence.jpa.entities.SupplyOrderPersistenceEntity;
import com.agroflow.irrigation.platform.u202415551.shared.domain.model.valueobjects.WaterVolume;

public final class SupplyOrderPersistenceAssembler {

    private SupplyOrderPersistenceAssembler() {
    }

    public static SupplyOrder toDomainFromPersistence(SupplyOrderPersistenceEntity entity) {
        return SupplyOrder.reconstitute(
                entity.getId(),
                entity.getStationId(),
                entity.getFarmCode(),
                new WaterVolume(entity.getRequestedVolumeAmount(), entity.getRequestedVolumeUnit()),
                entity.getOrderStatus(),
                entity.getRequestedAt());
    }

    public static SupplyOrderPersistenceEntity toPersistenceFromDomain(SupplyOrder order) {
        var entity = new SupplyOrderPersistenceEntity();
        entity.setId(order.getId());
        entity.setStationId(order.getStationId());
        entity.setFarmCode(order.getFarmCode());
        entity.setRequestedVolumeAmount(order.getRequestedVolume().amount());
        entity.setRequestedVolumeUnit(order.getRequestedVolume().unit());
        entity.setOrderStatus(order.getOrderStatus());
        entity.setRequestedAt(order.getRequestedAt());
        return entity;
    }
}
