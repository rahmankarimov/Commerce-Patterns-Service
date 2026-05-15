package az.edu.capstone.commerce.application.order;

import az.edu.capstone.commerce.domain.model.Order;
import org.springframework.stereotype.Component;

@Component
public class PlaceOrderCommandHandler {
    private final OrderProcessingFacade orderProcessingFacade;

    public PlaceOrderCommandHandler(OrderProcessingFacade orderProcessingFacade) {
        this.orderProcessingFacade = orderProcessingFacade;
    }

    public Order handle(PlaceOrderCommand command) {
        return orderProcessingFacade.placeOrder(command);
    }
}
