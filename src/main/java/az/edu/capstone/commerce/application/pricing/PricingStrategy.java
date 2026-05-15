package az.edu.capstone.commerce.application.pricing;

import az.edu.capstone.commerce.domain.model.Money;
import az.edu.capstone.commerce.domain.model.OrderChannel;
import az.edu.capstone.commerce.domain.model.Product;

public interface PricingStrategy {
    boolean supports(OrderChannel channel);

    Money price(Product product, int quantity);
}
