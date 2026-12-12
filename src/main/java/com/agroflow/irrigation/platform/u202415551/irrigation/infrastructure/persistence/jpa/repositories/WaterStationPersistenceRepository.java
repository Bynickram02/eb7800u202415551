package com.agroflow.irrigation.platform.u202415551.irrigation.infrastructure.persistence.jpa.repositories;

import com.agroflow.irrigation.platform.u202415551.irrigation.infrastructure.persistence.jpa.entities.WaterStationPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WaterStationPersistenceRepository extends JpaRepository<WaterStationPersistenceEntity, Long> {
}
