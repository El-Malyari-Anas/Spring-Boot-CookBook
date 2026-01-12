# Demo: Project Setup & Architecture

## 🎯 Goal
This project demonstrates a clean "Package by Layer" architecture. Notice how the logic is separated.

## 🔍 Code Walkthrough
1.  **`controller/HelloController.java`**:
    *   Annotated with `@RestController`.
    *   Handles the HTTP Request.
    *   DEPENDS on `HelloService`. It does NOT contain business logic.
2.  **`service/HelloService.java`**:
    *   Annotated with `@Service`.
    *   Contains the business logic (in this case, just returning a string).
    *   Does NOT know about HTTP web stuff.

## ⚠️ Common Mistakes
*   Writing all logic in the Controller (Fat Controller).
*   Calling the Repository directly from the Controller (Skipping Service layer).
*   Using `@Autowired` on fields instead of Constructor Injection.
