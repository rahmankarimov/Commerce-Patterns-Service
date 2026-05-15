package az.edu.capstone.commerce.application.events;

import java.time.Instant;

public interface DomainEvent {
    Instant occurredAt();
}
