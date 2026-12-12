package com.agroflow.irrigation.platform.u202415551.shared.infrastructure.events;

import com.agroflow.irrigation.platform.u202415551.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DomainEventPublisher {

    private final ApplicationEventPublisher applicationEventPublisher;

    public <T extends AbstractDomainAggregateRoot<T>> void publishAndClearEvents(T aggregate) {
        if (aggregate == null) {
            return;
        }
        aggregate.domainEvents().forEach(applicationEventPublisher::publishEvent);
        aggregate.clearDomainEvents();
    }
}
