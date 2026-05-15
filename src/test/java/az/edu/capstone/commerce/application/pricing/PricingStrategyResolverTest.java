package az.edu.capstone.commerce.application.pricing;

import az.edu.capstone.commerce.domain.model.Money;
import az.edu.capstone.commerce.domain.model.OrderChannel;
import az.edu.capstone.commerce.domain.model.Product;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class PricingStrategyResolverTest {

    @Test
    void resolvesWholesalePricingStrategy() {
        PricingStrategyResolver resolver = new PricingStrategyResolver(List.of(
                new RetailPricingStrategy(),
                new WholesalePricingStrategy()
        ));

        PricingStrategy strategy = resolver.resolve(OrderChannel.WHOLESALE);
        Money price = strategy.price(new Product("SKU", "Product", Money.azn("100.00"), 10), 2);

        assertThat(price.amount()).isEqualByComparingTo(new BigDecimal("176.00"));
    }
}
