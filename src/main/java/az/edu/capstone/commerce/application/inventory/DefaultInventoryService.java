package az.edu.capstone.commerce.application.inventory;

import az.edu.capstone.commerce.application.catalog.ProductCacheProxy;
import az.edu.capstone.commerce.domain.model.Product;
import az.edu.capstone.commerce.domain.repository.ProductRepository;
import az.edu.capstone.commerce.shared.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DefaultInventoryService implements InventoryService {
    private final ProductRepository productRepository;
    private final ProductCacheProxy productCacheProxy;

    public DefaultInventoryService(ProductRepository productRepository, ProductCacheProxy productCacheProxy) {
        this.productRepository = productRepository;
        this.productCacheProxy = productCacheProxy;
    }

    @Override
    public synchronized List<Product> reserve(List<ReservationRequest> requests) {
        List<Product> reservedProducts = new ArrayList<>();
        for (ReservationRequest request : requests) {
            Product current = productRepository.findBySku(request.sku())
                    .orElseThrow(() -> new NotFoundException("Product not found: " + request.sku()));
            Product updated = current.reserve(request.quantity());
            productRepository.save(updated);
            productCacheProxy.evict(request.sku());
            reservedProducts.add(current);
        }
        return reservedProducts;
    }
}
