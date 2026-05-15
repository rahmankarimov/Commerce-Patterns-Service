package az.edu.capstone.commerce.application.pricing;

import az.edu.capstone.commerce.domain.model.Money;
import az.edu.capstone.commerce.domain.model.OrderChannel;
import az.edu.capstone.commerce.domain.model.Product;
import org.springframework.stereotype.Component;

@Component
public class RetailPricingStrategy implements PricingStrategy {

    @Override
    public boolean supports(OrderChannel channel) {
        return channel == OrderChannel.RETAIL;
    }

    @Override
    public Money price(Product product, int quantity) {
        return product.price().multiply(quantity);
    }
}
