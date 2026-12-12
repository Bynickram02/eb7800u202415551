package com.agroflow.irrigation.platform.u202415551.irrigation.interfaces.rest.transform;

import com.agroflow.irrigation.platform.u202415551.irrigation.domain.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u202415551.irrigation.interfaces.rest.resources.SupplyOrderResource;
import com.agroflow.irrigation.platform.u202415551.irrigation.interfaces.rest.resources.WaterVolumeResource;

public final class SupplyOrderResourceFromEntityAssembler {

    private SupplyOrderResourceFromEntityAssembler() {
    }

    public static SupplyOrderResource toResourceFromEntity(SupplyOrder order) {
        return new SupplyOrderResource(
                order.getId(),
                order.getStationId(),
                order.getFarmCode(),
                new WaterVolumeResource(
                        order.getRequestedVolume().amount(),
                        order.getRequestedVolume().unit().name()),
                order.getRequestedAt().format(RegisterSupplyOrderCommandFromResourceAssembler.DATE_TIME_FORMAT),
                order.getOrderStatus().name());
    }
}
