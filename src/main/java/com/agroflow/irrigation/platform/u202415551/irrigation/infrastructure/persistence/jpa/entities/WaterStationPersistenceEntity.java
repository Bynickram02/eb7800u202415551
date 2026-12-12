package com.agroflow.irrigation.platform.u202415551.irrigation.infrastructure.persistence.jpa.entities;

import com.agroflow.irrigation.platform.u202415551.shared.domain.model.valueobjects.VolumeUnit;
import com.agroflow.irrigation.platform.u202415551.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "water_stations")
@Getter
@Setter
@NoArgsConstructor
public class WaterStationPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Version
    private Long version;

    @Column(nullable = false, unique = true, length = 20)
    private String stationCode;

    @Column(nullable = false, length = 20)
    private String locationCode;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal availableVolumeAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private VolumeUnit availableVolumeUnit;

    private Long activeOrderId;
}
