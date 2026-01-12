# 04 - Database Access & JPA

## 📌 Goal
Learn how to interact with databases using **Spring Data JPA** and manage schema changes with **Flyway**.

## 🧠 Concepts Covered
1.  **Spring Data JPA**: Defines repositories as interfaces (`extends JpaRepository`) and generates queries automatically.
2.  **Entities**: Java classes mapped to database tables using `@Entity`.
3.  **Relationships**: `@OneToMany`, `@ManyToOne`.
4.  **Transactions**: Using `@Transactional` to ensure data integrity.
5.  **Migrations**: Using **Flyway** to version control database schema changes.

## 📂 Project
*   `demo-jpa`: A library management system (Authors and Books).
*   **Database**: Uses H2 (In-Memory) for simplicity, but can be switched to PostgreSQL/MySQL easily.

## 🚀 How to Run
1.  `mvn spring-boot:run`
2.  Console will show Flyway migrating the database.
3.  The application will verify data insertion.
