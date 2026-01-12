# Spring Boot Best Practices

## 1. Dependency Injection
*   **ALWAYS** use **Constructor Injection**.
*   **NEVER** use Field Injection (`@Autowired` on private fields).
*   **Why?** Constructor injection makes testing easier and ensures immutability.

## 2. Configuration
*   Use `application.yml` or `application.properties` for config.
*   Use Java configuration (`@Configuration`) instead of XML.

## 3. Exception Handling
*   Use `@RestControllerAdvice` for global error handling.
*   Return structured JSON errors, not HTML stack traces.

## 4. Security
*   Always use `BCrypt` for password hashing.
*   Keep `SECRET_KEY` out of the codebase (use Env Vars).
