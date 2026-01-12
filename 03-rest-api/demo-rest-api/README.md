# Demo: REST API

## 🎯 Goal
Demonstrate how to build RESTful services with Validation and Global Exception Handling.

## 🔍 Code Walkthrough
1.  **`model/Product.java`**: Checks:
    *   `@NotBlank` -> Name cannot be null or empty.
    *   `@Positive` -> Price must be > 0.
2.  **`controller/ProductController.java`**:
    *   Uses `@Valid` in `createProduct` to trigger validation.
    *   Throws `RuntimeException` if ID not found (just for demo purposes).
3.  **`exception/GlobalExceptionHandler.java`**:
    *   `@RestControllerAdvice` makes it apply to all controllers.
    *   Captures `MethodArgumentNotValidException` to return a nice JSON map of field errors instead of a messy 400 error page.

## ⚠️ Common Mistakes
*   Forgetting `@Valid` in the controller method arguments.
*   Forgetting the `spring-boot-starter-validation` dependency (it's separate now!).
*   Catching generic `Exception` everywhere instead of specific exceptions.
