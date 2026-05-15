package az.edu.capstone.commerce.api.dto;

import az.edu.capstone.commerce.domain.model.OrderChannel;
import az.edu.capstone.commerce.domain.model.PaymentMethod;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record CreateOrderRequest(
        @NotBlank String customerId,
        @NotNull OrderChannel channel,
        @NotNull PaymentMethod paymentMethod,
        @NotEmpty List<@Valid OrderItemRequest> items
) {
}
