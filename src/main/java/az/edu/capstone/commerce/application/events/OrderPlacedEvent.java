package az.edu.capstone.commerce.application.events;

import az.edu.capstone.commerce.domain.model.Order;

import java.time.Instant;

public record OrderPlacedEvent(Order order, Instant occurredAt) implements DomainEvent {

    public static OrderPlacedEvent now(Order order) {
        return new OrderPlacedEvent(order, Instant.now());
    }
}
