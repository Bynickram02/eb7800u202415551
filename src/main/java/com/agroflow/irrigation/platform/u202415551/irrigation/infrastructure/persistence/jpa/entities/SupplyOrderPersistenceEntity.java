package com.agroflow.irrigation.platform.u202415551.irrigation.infrastructure.persistence.jpa.entities;

import com.agroflow.irrigation.platform.u202415551.irrigation.domain.model.valueobjects.OrderStatus;
import com.agroflow.irrigation.platform.u202415551.shared.domain.model.valueobjects.VolumeUnit;
import com.agroflow.irrigation.platform.u202415551.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "supply_orders")
@Getter
@Setter
@NoArgsConstructor
public class SupplyOrderPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(nullable = false)
    private Long stationId;

    @Column(nullable = false, length = 6)
    private String farmCode;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal requestedVolumeAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private VolumeUnit requestedVolumeUnit;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private OrderStatus orderStatus;

    @Column(nullable = false)
    private LocalDateTime requestedAt;
}
