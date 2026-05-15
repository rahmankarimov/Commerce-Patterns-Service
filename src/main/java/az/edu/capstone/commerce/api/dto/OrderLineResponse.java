package az.edu.capstone.commerce.api.dto;

import az.edu.capstone.commerce.domain.model.OrderItem;

import java.math.BigDecimal;

public record OrderLineResponse(String sku, String name, int quantity, BigDecimal unitPrice, BigDecimal lineTotal) {

    public static OrderLineResponse from(OrderItem item) {
        return new OrderLineResponse(
                item.sku(),
                item.name(),
                item.quantity(),
                item.unitPrice().amount(),
                item.lineTotal().amount()
        );
    }
}
