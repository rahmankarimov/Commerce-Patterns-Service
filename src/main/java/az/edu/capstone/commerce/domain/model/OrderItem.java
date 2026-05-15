package az.edu.capstone.commerce.domain.model;

import java.util.Objects;

public record OrderItem(String sku, String name, int quantity, Money unitPrice, Money lineTotal) {

    public OrderItem {
        Objects.requireNonNull(sku, "sku is required");
        Objects.requireNonNull(name, "name is required");
        Objects.requireNonNull(unitPrice, "unitPrice is required");
        Objects.requireNonNull(lineTotal, "lineTotal is required");
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity must be positive");
        }
    }
}
