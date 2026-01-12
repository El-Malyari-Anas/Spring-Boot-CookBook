# Demo: Core Concepts

## 🎯 Goal
Understand Dependency Injection (DI), `@Primary` vs `@Qualifier`, and Bean Lifecycle.

## 🔍 Code Walkthrough
1.  **`PaymentService`**: An interface.
2.  **`PayPalPaymentService`**: Annotated with `@Primary`. If you ask for a `PaymentService`, you get this one.
3.  **`CreditCardPaymentService`**: Another implementation.
4.  **`OrderService`**:
    *   Injects `PaymentService` (gets PayPal because of `@Primary`).
    *   Injects `@Qualifier("creditCardPaymentService")` to specifically get the other one.
5.  **`BeanLifecycleDemo`**: Shows logs during startup (`@PostConstruct`) and shutdown (`@PreDestroy`).

## ⚠️ Common Mistakes
*   Using `@Autowired` everywhere (Field injection). Stick to Constructor Injection!
*   Forgetting `@Service` or `@Component` so the bean isn't found.
*   Circular Dependencies (A needs B, B needs A).
