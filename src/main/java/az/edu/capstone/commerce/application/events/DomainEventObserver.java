package az.edu.capstone.commerce.application.events;

public interface DomainEventObserver<T extends DomainEvent> {
    boolean supports(DomainEvent event);

    void onEvent(T event);
}
