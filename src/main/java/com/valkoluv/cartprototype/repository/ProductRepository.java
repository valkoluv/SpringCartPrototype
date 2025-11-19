package com.valkoluv.cartprototype.repository;

import com.valkoluv.cartprototype.model.Product;
import org.springframework.stereotype.Component;
import javax.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class ProductRepository {
    private Map<Long, Product> productMap = new ConcurrentHashMap<>();

    @PostConstruct
    public void init() {
        productMap.put(1L, new Product(1L, "Laptop", new BigDecimal("1200.00")));
        productMap.put(2L, new Product(2L, "Mouse", new BigDecimal("25.00")));
        productMap.put(3L, new Product(3L, "Keyboard", new BigDecimal("75.00")));
        productMap.put(4L, new Product(4L, "Monitor", new BigDecimal("350.00")));
        productMap.put(5L, new Product(5L, "Webcam", new BigDecimal("50.00")));
        System.out.println("ProductRepository ініціалізовано 5-ма товарами.");
    }

    public List<Product> findAll() {
        return new ArrayList<>(productMap.values());
    }

    public void saveOrUpdate(Product product) {
        if (product.getId() == null) {
            long newId = productMap.keySet().stream().max(Long::compareTo).orElse(0L) + 1;
            product.setId(newId);
        }
        productMap.put(product.getId(), product);
    }

    public Product findById(Long id) {
        return productMap.get(id);
    }

    public void deleteById(Long id) {
        productMap.remove(id);
    }
}