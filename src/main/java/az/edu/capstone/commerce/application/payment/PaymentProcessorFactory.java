package az.edu.capstone.commerce.application.payment;

import az.edu.capstone.commerce.domain.model.PaymentMethod;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PaymentProcessorFactory {
    private final List<PaymentProcessor> processors;

    public PaymentProcessorFactory(List<PaymentProcessor> processors) {
        this.processors = processors;
    }

    public PaymentProcessor processorFor(PaymentMethod method) {
        return processors.stream()
                .filter(processor -> processor.supports(method))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unsupported payment method: " + method));
    }
}
