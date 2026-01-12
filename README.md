# Spring Boot Cookbook 🍳

> **Hands-on recipes for mastering Spring Boot 3.x and Java 17+**

Welcome to the **Spring Boot Cookbook**! This is not just a repository; it's a curated collection of production-grade, runnable examples designed to take you from a Spring Boot beginner to a confident backend developer.

## 🎯 Goals
*   **Real Examples**: No "Hello World" fluff. Each recipe solves a specific, real-world problem.
*   **Isolated**: Each folder is a standalone project. You can run `demo-rest-api` without worrying about `demo-security`.
*   **Modern**: Built strictly for **Spring Boot 3.x** and **Java 17**.
*   **Best Practices**: Code is structured as it should be in a professional environment.

## 👥 Who is this for?
*   **Students**: Learn by doing.
*   **Interns/Juniors**: Understand *why* things work, not just *how*.
*   **Mid-level Devs**: Quick references for specific features (like Security, Testing, or Docker).

## 🛠 Prerequisites
Before you start cooking, ensure you have:
*   **Java 17** or newer installed. (`java -version`)
*   **Maven 3.8+** installed. (`mvn -version`)
*   **IDE**: IntelliJ IDEA (recommended), Eclipse, or VS Code.
*   **Docker**: (Optional, but recommended for Database and Deployment sections).

## 🚀 How to Run a Recipe
Every recipe is a standalone Maven project.
1.  Navigate to the recipe folder:
    ```bash
    cd 00-fundamentals/demo-fundamentals
    ```
2.  Run the application:
    ```bash
    mvn spring-boot:run
    ```
3.  Follow the recipe's `README.md` for specific testing steps.

## 📂 Repository Structure
The cookbook is organized by difficulty and topic:

| Folder | Topic | Description |
| :--- | :--- | :--- |
| `00-fundamentals` | **Fundamentals** | What is Spring Boot? Config, Starters. |
| `01-project-setup` | **Setup** | Structure, Maven, Multi-module (intro). |
| `02-core-concepts` | **Core** | IoC, DI, Beans, Lifecycle. |
| `03-rest-api` | **REST API** | Controllers, Validation, Exception Handling. |
| `04-database-jpa` | **Data** | JPA, Entities, Relationships, Transactions. |
| `05-security` | **Security** | JWT, Auth, Roles. |
| `06-testing` | **Testing** | JUnit 5, MockMvc, Testcontainers. |
| `07-advanced` | **Advanced** | Async, Caching, Scheduling. |
| `08-performance` | **Performance** | Monitoring, Actuator. |
| `09-deployment` | **Ops** | Docker, Docker Compose, CI/CD basics. |

## 📚 Learning Path
We recommend going in order from `00` to `09` if you are new. If you are experienced, jump into any folder that interests you!

## 🤝 Contributing
Found a bug? Want to add a recipe? Please read [CONTRIBUTING.md](CONTRIBUTING.md) first!

---
**Happy Coding!** ☕
