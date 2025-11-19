package com.valkoluv.cartprototype;

import com.valkoluv.cartprototype.model.Cart;
import com.valkoluv.cartprototype.model.Product;
import com.valkoluv.cartprototype.repository.ProductRepository;
import com.valkoluv.cartprototype.service.CartService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import java.math.BigDecimal;

public class CartTest {

    public static void main(String[] args) {
        System.out.println("--- Запуск Spring Application Context ---");
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        System.out.println("--- Контекст ініціалізовано ---\n");


        ProductRepository repo1 = context.getBean(ProductRepository.class);
        ProductRepository repo2 = context.getBean(ProductRepository.class);
        System.out.println("1. ProductRepository (Singleton) демонстрація:");
        System.out.println("   repo1 == repo2: " + (repo1 == repo2)); // має бути true
        System.out.println("   Список товарів:");
        repo1.findAll().forEach(p -> System.out.println("     " + p));
        System.out.println("------------------------------------------");

        CartService cartService = context.getBean(CartService.class);

        Cart cart1 = cartService.getNewCart();
        Cart cart2 = cartService.getNewCart();

        System.out.println("2. Cart (Prototype) демонстрація:");
        System.out.println("   cart1 == cart2: " + (cart1 == cart2)); // має бути false
        System.out.println("------------------------------------------");

        System.out.println("3. Тестування Cart #1 (Оформлення замовлення)");

        cartService.addProduct(cart1, 1L, 1);
        cartService.addProduct(cart1, 2L, 3);
        cartService.addProduct(cart1, 3L, 1);

        cartService.printCart(cart1);

        Product mouse = repo1.findById(2L);
        cartService.delProduct(cart1, mouse, 1);

        System.out.println("   Після видалення 1 шт. Mouse:");
        cartService.printCart(cart1);

        System.out.println("4. Перевірка Cart #2:");
        cartService.printCart(cart2); // Має бути порожній

        cartService.addProduct(cart2, 4L, 2); // 2 шт Monitor
        System.out.println("   Додаємо 2 шт Monitor у Cart #2:");
        cartService.printCart(cart2);

        BigDecimal sum1 = cartService.getSum(cart1);
        BigDecimal sum2 = cartService.getSum(cart2);

        System.out.printf("\n✔️ Сума Cart #1: %.2f (Очікувано: 1325.00)%n", sum1);
        System.out.printf("✔️ Сума Cart #2: %.2f (Очікувано: 700.00)%n", sum2);
    }
}