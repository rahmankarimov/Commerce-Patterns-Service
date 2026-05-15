package az.edu.capstone.commerce.application.events;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class CustomerNotificationObserver implements DomainEventObserver<OrderPlacedEvent> {
    private static final Logger log = LoggerFactory.getLogger(CustomerNotificationObserver.class);

    @Override
    public boolean supports(DomainEvent event) {
        return event instanceof OrderPlacedEvent;
    }

    @Override
    public void onEvent(OrderPlacedEvent event) {
        log.info("Customer {} notified for order {}", event.order().customerId(), event.order().id());
    }
}
