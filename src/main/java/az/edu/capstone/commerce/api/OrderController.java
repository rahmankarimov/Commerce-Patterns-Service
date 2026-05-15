package az.edu.capstone.commerce.api;

import az.edu.capstone.commerce.api.dto.CreateOrderRequest;
import az.edu.capstone.commerce.api.dto.OrderResponse;
import az.edu.capstone.commerce.application.inventory.ReservationRequest;
import az.edu.capstone.commerce.application.order.PlaceOrderCommand;
import az.edu.capstone.commerce.application.order.PlaceOrderCommandHandler;
import az.edu.capstone.commerce.domain.repository.OrderRepository;
import az.edu.capstone.commerce.shared.NotFoundException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final PlaceOrderCommandHandler commandHandler;
    private final OrderRepository orderRepository;

    public OrderController(PlaceOrderCommandHandler commandHandler, OrderRepository orderRepository) {
        this.commandHandler = commandHandler;
        this.orderRepository = orderRepository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse create(@Valid @RequestBody CreateOrderRequest request) {
        PlaceOrderCommand command = new PlaceOrderCommand(
                request.customerId(),
                request.channel(),
                request.paymentMethod(),
                request.items().stream()
                        .map(item -> new ReservationRequest(item.sku(), item.quantity()))
                        .toList()
        );
        return OrderResponse.from(commandHandler.handle(command));
    }

    @GetMapping("/{id}")
    public OrderResponse get(@PathVariable UUID id) {
        return orderRepository.findById(id)
                .map(OrderResponse::from)
                .orElseThrow(() -> new NotFoundException("Order not found: " + id));
    }
}
