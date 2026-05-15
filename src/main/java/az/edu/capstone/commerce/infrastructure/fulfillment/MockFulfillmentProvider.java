package az.edu.capstone.commerce.infrastructure.fulfillment;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.UUID;
import java.util.random.RandomGenerator;

@Component
public class MockFulfillmentProvider {
    private final double failureRate;
    private final RandomGenerator randomGenerator = RandomGenerator.getDefault();

    public MockFulfillmentProvider(@Value("${commerce.fulfillment.failure-rate:0.25}") double failureRate) {
        this.failureRate = failureRate;
    }

    public ExternalShipmentResponse createShipment(ExternalShipmentRequest request) {
        if (randomGenerator.nextDouble() < failureRate) {
            throw new IllegalStateException("Mock fulfillment provider is temporarily unavailable");
        }
        return new ExternalShipmentResponse("TRK-" + UUID.randomUUID(), "CREATED");
    }
}
