package az.edu.capstone.commerce.application.pricing;

import az.edu.capstone.commerce.domain.model.Money;
import az.edu.capstone.commerce.domain.model.OrderChannel;
import az.edu.capstone.commerce.domain.model.Product;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class WholesalePricingStrategy implements PricingStrategy {
    private static final BigDecimal DISCOUNT = new BigDecimal("0.12");

    @Override
    public boolean supports(OrderChannel channel) {
        return channel == OrderChannel.WHOLESALE;
    }

    @Override
    public Money price(Product product, int quantity) {
        return product.price().multiply(quantity).applyDiscount(DISCOUNT);
    }
}
