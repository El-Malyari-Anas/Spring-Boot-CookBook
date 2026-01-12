# 02 - Core Concepts

## 📌 Goal
Master the Inversion of Control (IoC) container and Dependency Injection (DI).

## 🧠 Concepts Covered
1.  **Dependency Injection**: How Spring provides objects (Beans) to your classes.
2.  **Beans**: What are they? (Singletons by default).
3.  **Components**: Decorators like `@Component`, `@Service`, `@Repository`.
4.  **Qualifiers**: How to choose between multiple implementations of the same interface.
5.  **Lifecycle**: What happens when a bean is created (`@PostConstruct`) and destroyed (`@PreDestroy`).

## 📂 Project
*   `demo-core-concepts`: Demonstrates an Interface-based design with multiple implementations and lifecycle hooks.

## 🚀 How to Run
1.  `mvn spring-boot:run`
2.  Check the logs to see the "Lifecycle" messages and which payment service is selected.
