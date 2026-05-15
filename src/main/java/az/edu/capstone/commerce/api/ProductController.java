package az.edu.capstone.commerce.api;

import az.edu.capstone.commerce.api.dto.ProductResponse;
import az.edu.capstone.commerce.application.catalog.ProductCatalogService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductCatalogService productCatalogService;

    public ProductController(ProductCatalogService productCatalogService) {
        this.productCatalogService = productCatalogService;
    }

    @GetMapping
    public List<ProductResponse> list() {
        return productCatalogService.listProducts().stream()
                .map(ProductResponse::from)
                .toList();
    }

    @GetMapping("/{sku}")
    public ProductResponse get(@PathVariable String sku) {
        return ProductResponse.from(productCatalogService.getProduct(sku));
    }
}
