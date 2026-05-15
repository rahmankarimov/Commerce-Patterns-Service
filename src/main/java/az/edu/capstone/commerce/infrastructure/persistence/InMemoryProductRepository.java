package az.edu.capstone.commerce.infrastructure.persistence;

import az.edu.capstone.commerce.domain.model.Product;
import az.edu.capstone.commerce.domain.repository.ProductRepository;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Repository
public class InMemoryProductRepository implements ProductRepository {
    private final ConcurrentMap<String, Product> products = new ConcurrentHashMap<>();

    @Override
    public Optional<Product> findBySku(String sku) {
        return Optional.ofNullable(products.get(sku));
    }

    @Override
    public List<Product> findAll() {
        return products.values().stream()
                .sorted(Comparator.comparing(Product::sku))
                .toList();
    }

    @Override
    public Product save(Product product) {
        products.put(product.sku(), product);
        return product;
    }
}
