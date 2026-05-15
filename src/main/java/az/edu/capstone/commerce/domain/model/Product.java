package az.edu.capstone.commerce.domain.model;

import java.util.Objects;

public record Product(String sku, String name, Money price, int availableQuantity) {

    public Product {
        Objects.requireNonNull(sku, "sku is required");
        Objects.requireNonNull(name, "name is required");
        Objects.requireNonNull(price, "price is required");
        if (availableQuantity < 0) {
            throw new IllegalArgumentException("availableQuantity cannot be negative");
        }
    }

    public Product reserve(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity must be positive");
        }
        if (availableQuantity < quantity) {
            throw new IllegalStateException("Not enough stock for " + sku);
        }
        return new Product(sku, name, price, availableQuantity - quantity);
    }
}
