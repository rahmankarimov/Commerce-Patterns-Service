package az.edu.capstone.commerce.infrastructure.fulfillment;

import az.edu.capstone.commerce.application.fulfillment.FulfillmentGateway;
import az.edu.capstone.commerce.domain.model.FulfillmentPlan;
import az.edu.capstone.commerce.domain.model.Order;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Component;

@Component
public class FulfillmentGatewayAdapter implements FulfillmentGateway {
    private final MockFulfillmentProvider provider;

    public FulfillmentGatewayAdapter(MockFulfillmentProvider provider) {
        this.provider = provider;
    }

    @Override
    @CircuitBreaker(name = "fulfillmentGateway", fallbackMethod = "fallbackSchedule")
    public FulfillmentPlan schedule(Order order) {
        int itemCount = order.items().stream().mapToInt(item -> item.quantity()).sum();
        ExternalShipmentRequest request = new ExternalShipmentRequest(
                order.id(),
                order.customerId(),
                itemCount,
                order.total().amount()
        );
        ExternalShipmentResponse response = provider.createShipment(request);
        return FulfillmentPlan.scheduled(response.trackingCode());
    }

    private FulfillmentPlan fallbackSchedule(Order order, Throwable cause) {
        return FulfillmentPlan.manualReview("Fulfillment circuit breaker fallback: " + cause.getMessage());
    }
}
