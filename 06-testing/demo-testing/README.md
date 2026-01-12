# Demo: Testing

## 🎯 Goal
Show the difference between Unit Tests and Integration Tests.

## 🔍 Code Walkthrough
1.  **`service/CalculatorServiceTest.java`**:
    *   **Unit Test**: Plain Java test. No Spring Context. Fast!
2.  **`controller/CalculatorControllerTest.java`**:
    *   **Integration (Slice) Test**: Uses `@WebMvcTest`.
    *   Loads ONLY the web layer (Controllers).
    *   Mocks the Service layer using `@MockBean`.

## ⚠️ Common Mistakes
*   Using `@SpringBootTest` for everything (Too slow). Use `@WebMvcTest` or `@DataJpaTest` when possible.
*   Forgetting to mock dependencies in `@WebMvcTest`.
