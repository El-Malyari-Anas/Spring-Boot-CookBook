# 01 - Project Setup & Architecture

## 📌 Goal
Learn the industry-standard way to structure a Spring Boot application. No more putting everything in one file!

## 🧠 Concepts Covered
1.  **Package by Layer**: Dividing code into `controller`, `service`, `repository`, and `model` packages.
2.  **Maven Layout**: Understanding `src/main/java` vs `src/test/java`.
3.  **Naming Conventions**: Classes should explain what they do (`UserService`, `UserController`).

## 📂 Projects
*   `demo-project-setup`: A project demonstrating a clean, layered architecture.

## 🏗 Directory Structure
```text
com.example.projectsetup
├── controller   # Handles HTTP requests (API Layer)
├── service      # Business logic (Business Layer)
├── repository   # Database access (Data Layer)
├── model        # Data classes (DTOs, Entities)
└── ProjectSetupApplication.java # Entry point
```

## 🚀 How to Run
1.  `cd demo-project-setup`
2.  `mvn spring-boot:run`
3.  Access `http://localhost:8080/api/hello`
