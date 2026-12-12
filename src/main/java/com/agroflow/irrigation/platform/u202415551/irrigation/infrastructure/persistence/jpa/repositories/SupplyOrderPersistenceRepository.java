package com.agroflow.irrigation.platform.u202415551.irrigation.infrastructure.persistence.jpa.repositories;

import com.agroflow.irrigation.platform.u202415551.irrigation.infrastructure.persistence.jpa.entities.SupplyOrderPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SupplyOrderPersistenceRepository extends JpaRepository<SupplyOrderPersistenceEntity, Long> {
}
