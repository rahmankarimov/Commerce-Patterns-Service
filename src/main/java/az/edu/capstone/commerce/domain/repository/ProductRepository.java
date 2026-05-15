package az.edu.capstone.commerce.domain.repository;

import az.edu.capstone.commerce.domain.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    Optional<Product> findBySku(String sku);

    List<Product> findAll();

    Product save(Product product);
}
