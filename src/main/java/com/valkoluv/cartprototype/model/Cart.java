package com.valkoluv.cartprototype.model;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Component
@Scope("prototype")
public class Cart {
    private Map<Product, Integer> cartMap = new HashMap<>();

    public Map<Product, Integer> getCartMap() {
        return Collections.unmodifiableMap(cartMap);
    }

    public void addProduct(Product product, Integer quantity) {
        if (product == null || quantity == null || quantity <= 0) return;

        cartMap.merge(product, quantity, Integer::sum);
    }

    public void delProduct(Product product, Integer quantity) {
        if (product == null || quantity == null || quantity <= 0) return;

        Integer currentQuantity = cartMap.get(product);
        if (currentQuantity != null) {
            if (currentQuantity <= quantity) {
                cartMap.remove(product);
                cartMap.put(product, currentQuantity - quantity);
            }
        }
    }

    public BigDecimal getSum() {
        return cartMap.entrySet().stream()
                .map(entry -> {
                    Product product = entry.getKey();
                    Integer quantity = entry.getValue();
                    // Ціна * Кількість
                    return product.getPrice().multiply(new BigDecimal(quantity));
                })
                .reduce(BigDecimal.ZERO, BigDecimal::add); // Сума всіх позицій
    }
}