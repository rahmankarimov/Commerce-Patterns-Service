package az.edu.capstone.commerce.application.events;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DomainEventPublisher {
    private final List<DomainEventObserver<? extends DomainEvent>> observers;

    public DomainEventPublisher(List<DomainEventObserver<? extends DomainEvent>> observers) {
        this.observers = observers;
    }

    public void publish(DomainEvent event) {
        observers.stream()
                .filter(observer -> observer.supports(event))
                .forEach(observer -> dispatch(observer, event));
    }

    @SuppressWarnings("unchecked")
    private <T extends DomainEvent> void dispatch(DomainEventObserver<?> observer, DomainEvent event) {
        ((DomainEventObserver<T>) observer).onEvent((T) event);
    }
}
