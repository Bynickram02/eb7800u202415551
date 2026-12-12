package com.agroflow.irrigation.platform.u202415551.irrigation.infrastructure.persistence.jpa.adapters;

import com.agroflow.irrigation.platform.u202415551.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202415551.irrigation.domain.repositories.WaterStationRepository;
import com.agroflow.irrigation.platform.u202415551.irrigation.infrastructure.persistence.jpa.assemblers.WaterStationPersistenceAssembler;
import com.agroflow.irrigation.platform.u202415551.irrigation.infrastructure.persistence.jpa.repositories.WaterStationPersistenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * @author Nickolas Ramirez
 */
@Repository
@RequiredArgsConstructor
public class WaterStationRepositoryImpl implements WaterStationRepository {

    private final WaterStationPersistenceRepository waterStationPersistenceRepository;

    @Override
    public Optional<WaterStation> findById(Long id) {
        return waterStationPersistenceRepository.findById(id).map(WaterStationPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<WaterStation> findAll() {
        return waterStationPersistenceRepository.findAll().stream()
                .map(WaterStationPersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    @Override
    public long count() {
        return waterStationPersistenceRepository.count();
    }

    @Override
    public WaterStation save(WaterStation waterStation) {
        var entity = WaterStationPersistenceAssembler.toPersistenceFromDomain(waterStation);
        return WaterStationPersistenceAssembler.toDomainFromPersistence(waterStationPersistenceRepository.saveAndFlush(entity));
    }
}
