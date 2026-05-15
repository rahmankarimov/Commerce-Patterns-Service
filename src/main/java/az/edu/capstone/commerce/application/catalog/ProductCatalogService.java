package az.edu.capstone.commerce.application.catalog;

import az.edu.capstone.commerce.domain.model.Product;

import java.util.List;

public interface ProductCatalogService {
    Product getProduct(String sku);

    List<Product> listProducts();
}
