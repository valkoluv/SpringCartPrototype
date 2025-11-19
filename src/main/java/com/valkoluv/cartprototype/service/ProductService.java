package com.valkoluv.cartprototype.service;

import com.valkoluv.cartprototype.model.Product;
import java.util.List;

public interface ProductService {
    List<Product> getProductList();

    void saveOrUpdate(Product product);

    Product getProductById(Long id);

    void deleteById(Long id);
}
