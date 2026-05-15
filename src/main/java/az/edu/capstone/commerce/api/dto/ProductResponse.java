package az.edu.capstone.commerce.api.dto;

import az.edu.capstone.commerce.domain.model.Product;

import java.math.BigDecimal;

public record ProductResponse(String sku, String name, BigDecimal price, String currency, int availableQuantity) {

    public static ProductResponse from(Product product) {
        return new ProductResponse(
                product.sku(),
                product.name(),
                product.price().amount(),
                product.price().currency().getCurrencyCode(),
                product.availableQuantity()
        );
    }
}
