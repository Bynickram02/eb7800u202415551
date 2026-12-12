package com.agroflow.irrigation.platform.u202415551.irrigation.domain.model.aggregates;

import com.agroflow.irrigation.platform.u202415551.irrigation.domain.model.events.SupplyOrderCreatedEvent;
import com.agroflow.irrigation.platform.u202415551.irrigation.domain.model.valueobjects.OrderStatus;
import com.agroflow.irrigation.platform.u202415551.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.agroflow.irrigation.platform.u202415551.shared.domain.model.valueobjects.WaterVolume;
import lombok.Getter;

import java.time.LocalDateTime;
import java.time.ZoneId;

/**
 * @author Nickolas Ramirez
 */
@Getter
public class SupplyOrder extends AbstractDomainAggregateRoot<SupplyOrder> {

    private static final ZoneId LIMA = ZoneId.of("America/Lima");

    private Long id;
    private Long stationId;
    private String farmCode;
    private WaterVolume requestedVolume;
    private OrderStatus orderStatus;
    private LocalDateTime requestedAt;

    public SupplyOrder(Long stationId, String farmCode, WaterVolume requestedVolume, LocalDateTime requestedAt) {
        if (stationId == null || stationId <= 0) {
            throw new IllegalArgumentException("irrigation.order.station-id.invalid");
        }
        if (farmCode == null || !farmCode.matches("[A-Z]{3}[0-9]{3}")) {
            throw new IllegalArgumentException("irrigation.order.farm-code.invalid");
        }
        if (requestedVolume == null || !requestedVolume.isPositive()) {
            throw new IllegalArgumentException("irrigation.order.volume.not-positive");
        }
        if (requestedAt == null || requestedAt.isAfter(LocalDateTime.now(LIMA))) {
            throw new IllegalArgumentException("irrigation.order.requested-at.invalid");
        }
        this.stationId = stationId;
        this.farmCode = farmCode;
        this.requestedVolume = requestedVolume;
        this.requestedAt = requestedAt;
        this.orderStatus = OrderStatus.PENDING;
    }

    public static SupplyOrder reconstitute(
            Long id,
            Long stationId,
            String farmCode,
            WaterVolume requestedVolume,
            OrderStatus orderStatus,
            LocalDateTime requestedAt) {
        var order = new SupplyOrder(stationId, farmCode, requestedVolume, LocalDateTime.now(LIMA));
        order.id = id;
        order.orderStatus = orderStatus;
        order.requestedAt = requestedAt;
        return order;
    }

    public void registerCreatedEvent() {
        registerDomainEvent(new SupplyOrderCreatedEvent(stationId, id, requestedVolume, requestedAt));
    }
}
