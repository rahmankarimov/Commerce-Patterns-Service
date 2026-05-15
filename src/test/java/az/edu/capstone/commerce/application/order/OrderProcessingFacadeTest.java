package az.edu.capstone.commerce.application.order;

import az.edu.capstone.commerce.application.inventory.ReservationRequest;
import az.edu.capstone.commerce.domain.model.Order;
import az.edu.capstone.commerce.domain.model.OrderChannel;
import az.edu.capstone.commerce.domain.model.PaymentMethod;
import az.edu.capstone.commerce.domain.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = {
        "commerce.fulfillment.failure-rate=0",
        "spring.data.redis.port=6399"
})
class OrderProcessingFacadeTest {

    @Autowired
    private PlaceOrderCommandHandler handler;

    @Autowired
    private ProductRepository productRepository;

    @Test
    void placesOrderAndReservesInventory() {
        Order order = handler.handle(new PlaceOrderCommand(
                "customer-test",
                OrderChannel.RETAIL,
                PaymentMethod.CARD,
                List.of(new ReservationRequest("SKU-MOUSE", 2))
        ));

        assertThat(order.id()).isNotNull();
        assertThat(order.total().amount()).isEqualByComparingTo(new BigDecimal("99.80"));
        assertThat(order.fulfillmentPlan().manualReviewRequired()).isFalse();
        assertThat(productRepository.findBySku("SKU-MOUSE")).get()
                .extracting(product -> product.availableQuantity())
                .isEqualTo(78);
    }
}
