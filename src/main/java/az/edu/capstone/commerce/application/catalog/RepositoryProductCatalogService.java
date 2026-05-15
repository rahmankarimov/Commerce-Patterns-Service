package az.edu.capstone.commerce.application.catalog;

import az.edu.capstone.commerce.domain.model.Product;
import az.edu.capstone.commerce.domain.repository.ProductRepository;
import az.edu.capstone.commerce.shared.NotFoundException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Qualifier("sourceProductCatalogService")
public class RepositoryProductCatalogService implements ProductCatalogService {
    private final ProductRepository productRepository;

    public RepositoryProductCatalogService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Product getProduct(String sku) {
        return productRepository.findBySku(sku)
                .orElseThrow(() -> new NotFoundException("Product not found: " + sku));
    }

    @Override
    public List<Product> listProducts() {
        return productRepository.findAll();
    }
}
