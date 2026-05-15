package az.edu.capstone.commerce.application.catalog;

import az.edu.capstone.commerce.domain.model.Product;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;

@Service
@Primary
public class ProductCacheProxy implements ProductCatalogService {
    private static final Logger log = LoggerFactory.getLogger(ProductCacheProxy.class);
    private static final String KEY_PREFIX = "commerce:product:";

    private final ProductCatalogService delegate;
    private final StringRedisTemplate redisTemplate;
    private final ObjectMapper objectMapper;
    private final Duration ttl;

    public ProductCacheProxy(
            @Qualifier("sourceProductCatalogService") ProductCatalogService delegate,
            StringRedisTemplate redisTemplate,
            ObjectMapper objectMapper,
            @Value("${commerce.cache.product-ttl:5m}") Duration ttl
    ) {
        this.delegate = delegate;
        this.redisTemplate = redisTemplate;
        this.objectMapper = objectMapper;
        this.ttl = ttl;
    }

    @Override
    public Product getProduct(String sku) {
        String key = KEY_PREFIX + sku;
        Product cached = readFromCache(key);
        if (cached != null) {
            return cached;
        }

        Product product = delegate.getProduct(sku);
        writeToCache(key, product);
        return product;
    }

    @Override
    public List<Product> listProducts() {
        return delegate.listProducts();
    }

    public void evict(String sku) {
        try {
            redisTemplate.delete(KEY_PREFIX + sku);
        } catch (RuntimeException ex) {
            log.debug("Product cache eviction skipped for {}", sku, ex);
        }
    }

    private Product readFromCache(String key) {
        try {
            String json = redisTemplate.opsForValue().get(key);
            return json == null ? null : objectMapper.readValue(json, Product.class);
        } catch (RuntimeException | JsonProcessingException ex) {
            log.debug("Product cache read skipped for {}", key, ex);
            return null;
        }
    }

    private void writeToCache(String key, Product product) {
        try {
            redisTemplate.opsForValue().set(key, objectMapper.writeValueAsString(product), ttl);
        } catch (RuntimeException | JsonProcessingException ex) {
            log.debug("Product cache write skipped for {}", key, ex);
        }
    }
}
