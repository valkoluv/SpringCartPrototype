package com.valkoluv.cartprototype.service;

import com.valkoluv.cartprototype.model.Cart;
import com.valkoluv.cartprototype.model.Product;
import com.valkoluv.cartprototype.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private ApplicationContext context;

    private ProductRepository productRepository;

    @Autowired
    public void setProductRepository(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Cart getNewCart() {
        return context.getBean(Cart.class);
    }

    @Override
    public void addProduct(Cart cart, Product product, Integer quantity) {
        cart.addProduct(product, quantity);
    }

    @Override
    public void addProduct(Cart cart, Long prodId, Integer quantity) {
        Product product = productRepository.findById(prodId);
        if (product != null) {
            cart.addProduct(product, quantity);
        } else {
            System.out.println("⚠️ Товар з ID " + prodId + " не знайдено.");
        }
    }

    @Override
    public void delProduct(Cart cart, Product product, Integer quantity) {
        cart.delProduct(product, quantity);
    }

    @Override
    public BigDecimal getSum(Cart cart) {
        return cart.getSum();
    }

    @Override
    public void printCart(Cart cart) {
        System.out.println("\n--- Вміст кошика ---");
        if (cart.getCartMap().isEmpty()) {
            System.out.println("Кошик порожній.");
            return;
        }

        cart.getCartMap().forEach((product, quantity) -> {
            System.out.printf("  %s x %d (%.2f грн) = %.2f грн%n",
                    product.getTitle(),
                    quantity,
                    product.getPrice(),
                    product.getPrice().multiply(new BigDecimal(quantity)));
        });
        System.out.printf("  Загальна сума: %.2f грн%n", getSum(cart));
        System.out.println("---------------------");
    }

    @Override
    public int getProductQuantity(Cart cart, Product product) {
        return cart.getCartMap().getOrDefault(product, 0);
    }

    @Override
    public int getProductQuantity(Cart cart, Long prodId) {
        Product product = productRepository.findById(prodId);
        return product != null ? getProductQuantity(cart, product) : 0;
    }
}