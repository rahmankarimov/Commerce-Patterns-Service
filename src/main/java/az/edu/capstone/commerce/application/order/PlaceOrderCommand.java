package az.edu.capstone.commerce.application.order;

import az.edu.capstone.commerce.application.inventory.ReservationRequest;
import az.edu.capstone.commerce.domain.model.OrderChannel;
import az.edu.capstone.commerce.domain.model.PaymentMethod;

import java.util.List;

public record PlaceOrderCommand(
        String customerId,
        OrderChannel channel,
        PaymentMethod paymentMethod,
        List<ReservationRequest> items
) {
    public PlaceOrderCommand {
        items = List.copyOf(items);
    }
}
