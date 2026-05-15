package az.edu.capstone.commerce.config;

import az.edu.capstone.commerce.domain.model.Money;
import az.edu.capstone.commerce.domain.model.Product;
import az.edu.capstone.commerce.domain.repository.ProductRepository;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SeedDataConfig {

    @Bean
    ApplicationRunner seedProducts(ProductRepository productRepository) {
        return args -> {
            productRepository.save(new Product("SKU-LAPTOP", "Developer Laptop", Money.azn("2499.00"), 12));
            productRepository.save(new Product("SKU-MOUSE", "Wireless Mouse", Money.azn("49.90"), 80));
            productRepository.save(new Product("SKU-CHAIR", "Ergonomic Chair", Money.azn("399.00"), 20));
            productRepository.save(new Product("SKU-DOCK", "USB-C Docking Station", Money.azn("229.00"), 35));
        };
    }
}
