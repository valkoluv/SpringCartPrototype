# Spring Cart Prototype

This project is a simple demonstration of core **Spring Framework** concepts, including **Bean Scopes** (`Singleton` and `Prototype`), **Dependency Injection** (`@Autowired`), and the **Bean Lifecycle** (`@PostConstruct`), implemented through a basic Product Repository and a Shopping Cart system.

## Key Features

  * **Product Management:** A repository that holds a fixed list of products.
  * **Shopping Cart:** A service that allows adding and removing products by ID, and calculating the total sum.
  * **Bean Scopes Demonstration:**
      * `ProductRepository` is configured as a **Singleton**.
      * `Cart` is configured as a **Prototype**, ensuring a new cart instance is created for every request.
  * **Dependency Injection:** Uses both constructor/field injection and setter method injection (`@Autowired` on `setProductRepository`).
  * **Initialization:** Products are loaded into the repository using the `@PostConstruct` lifecycle hook.

-----

## Technology Stack

  * **Java 17+**
  * **Spring Framework** (Core, Context)

-----

## Project Structure

The project follows a standard layered structure:

```
├── src/main/java/com/valkoluv/cartprototype/
│   ├── AppConfig.java          # Spring Configuration Class (@ComponentScan)
│   ├── model/
│   │   ├── Product.java            # Product Entity (with equals/hashCode based on ID)
│   │   └── Cart.java 
│   ├── repository/
│   │   └── ProductRepository.java  # Singleton Bean, loads data via @PostConstruct
│   ├── service/
│   │   ├── CartService.java        # Cart Service Interface
│   │   ├── CartServiceImpl.java    # Implementation (handles prototype Cart creation)
│   │   ├── ProductService.java     # Product Service Interface
│   │   └── ProductServiceImpl.java # Implementation
│   └── CartTest.java               # Main test class demonstrating usage
├── src/main/resources/
└── pom.xml                         # Maven build file (assuming Maven)
```

-----

## Core Component Details

### 1\. `ProductRepository` (Singleton)

  * **Scope:** `@Component` (Singleton by default).
  * **Lifecycle:** The `init()` method, annotated with `@PostConstruct`, ensures the initial 5 products are loaded into the internal `Map` immediately after the bean is constructed.
  * **Functionality:** Provides methods to find all products, or retrieve a single product by its ID.

### 2\. `Cart` (Prototype)

  * **Scope:** `@Component` and **`@Scope("prototype")`**. This is crucial, as it forces Spring to return a brand new instance of `Cart` every time it is requested from the context (e.g., via `CartService.getNewCart()`).
  * **Internal Storage:** Uses a `Map<Product, Integer>` where `Product` is the key (requiring correct `equals` and `hashCode` based on `id`) and `Integer` is the quantity.

### 3\. `CartService`

  * **Responsibility:** Manages the cart operations.
  * **Dependency Injection:** Uses an **`@Autowired` setter method** (`setProductRepository`) as required by the task.
  * **Prototype Creation:** Uses the injected `ApplicationContext` to explicitly call `context.getBean(Cart.class)` in the `getNewCart()` method, guaranteeing a new `prototype` cart is returned.

-----

## How to Run the Demonstration

The main logic for testing the scopes and functionality resides in the `CartTest.java` file.

1.  **Clone the repository.** (If applicable)
2.  **Ensure you have an IDE (like IntelliJ or Eclipse) configured with Spring/Maven support.**
3.  **Run the `CartTest.main(String[] args)` method.**

The console output will clearly show:

1.  That the two requested `ProductRepository` instances are the **same object** (`repo1 == repo2: true`).
2.  That the two requested `Cart` instances are **different objects** (`cart1 == cart2: false`).
3.  The correct calculation of the total sum after adding and removing items.
