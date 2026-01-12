# 06 - Testing

## 📌 Goal
Write confidence-boosting tests using **JUnit 5**, **Mockito**, and **MockMvc**.

## 🧠 Concepts Covered
1.  **Unit Tests**: Testing a single class in isolation (using Mockito to mock dependencies).
2.  **Integration Tests**: Testing the whole Spring Context (`@SpringBootTest`).
3.  **Slice Tests**: Testing only the Web Layer (`@WebMvcTest`).
4.  **MockMvc**: Simulating HTTP requests to your controllers.

## 📂 Project
*   `demo-testing`: A calculator and a simple User API with full test coverage.

## 🚀 How to Run Tests
1.  `cd demo-testing`
2.  `mvn test`
3.  Check the "Surefire Report" in `target/surefire-reports` or just read the console.
