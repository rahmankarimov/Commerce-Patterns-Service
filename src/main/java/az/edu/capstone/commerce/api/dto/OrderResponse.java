package az.edu.capstone.commerce.api.dto;

import az.edu.capstone.commerce.domain.model.Order;
import az.edu.capstone.commerce.domain.model.OrderStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record OrderResponse(
        UUID id,
        String customerId,
        OrderStatus status,
        BigDecimal total,
        String currency,
        String paymentAuthorization,
        String fulfillmentTrackingId,
        boolean manualFulfillmentReview,
        List<OrderLineResponse> items,
        Instant createdAt
) {

    public static OrderResponse from(Order order) {
        return new OrderResponse(
                order.id(),
                order.customerId(),
                order.status(),
                order.total().amount(),
                order.total().currency().getCurrencyCode(),
                order.paymentReceipt().authorizationCode(),
                order.fulfillmentPlan().trackingId(),
                order.fulfillmentPlan().manualReviewRequired(),
                order.items().stream().map(OrderLineResponse::from).toList(),
                order.createdAt()
        );
    }
}
