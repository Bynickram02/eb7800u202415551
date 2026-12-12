package com.agroflow.irrigation.platform.u202415551.irrigation.infrastructure.persistence.jpa.adapters;

import com.agroflow.irrigation.platform.u202415551.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u202415551.irrigation.domain.repositories.SupplyOrderRepository;
import com.agroflow.irrigation.platform.u202415551.irrigation.infrastructure.persistence.jpa.assemblers.SupplyOrderPersistenceAssembler;
import com.agroflow.irrigation.platform.u202415551.irrigation.infrastructure.persistence.jpa.repositories.SupplyOrderPersistenceRepository;
import com.agroflow.irrigation.platform.u202415551.shared.infrastructure.events.DomainEventPublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class SupplyOrderRepositoryImpl implements SupplyOrderRepository {

    private final SupplyOrderPersistenceRepository supplyOrderPersistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    @Override
    public SupplyOrder save(SupplyOrder supplyOrder) {
        var entity = SupplyOrderPersistenceAssembler.toPersistenceFromDomain(supplyOrder);
        var savedOrder = SupplyOrderPersistenceAssembler.toDomainFromPersistence(
                supplyOrderPersistenceRepository.save(entity));
        savedOrder.registerCreatedEvent();
        domainEventPublisher.publishAndClearEvents(savedOrder);
        return savedOrder;
    }
}
