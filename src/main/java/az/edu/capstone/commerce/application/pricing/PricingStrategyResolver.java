package az.edu.capstone.commerce.application.pricing;

import az.edu.capstone.commerce.domain.model.OrderChannel;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PricingStrategyResolver {
    private final List<PricingStrategy> strategies;

    public PricingStrategyResolver(List<PricingStrategy> strategies) {
        this.strategies = strategies;
    }

    public PricingStrategy resolve(OrderChannel channel) {
        return strategies.stream()
                .filter(strategy -> strategy.supports(channel))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unsupported order channel: " + channel));
    }
}
