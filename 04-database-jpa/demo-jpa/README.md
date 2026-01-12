# Demo: JPA & Flyway

## 🎯 Goal
Manage relational data and version control schema changes.

## 🔍 Code Walkthrough
1.  **`db/migration/V1__init.sql`**: The SQL script that creates tables. Flyway runs this on startup.
2.  **`model/Author.java` & `Book.java`**: Bi-directional `@OneToMany` relationship.
3.  **`JpaApplication.java`**: Uses `CommandLineRunner` to save an Author and their Books.

## ⚠️ Common Mistakes
*   Using `spring.jpa.hibernate.ddl-auto=update` in production (Dangerous!). Use Flyway or Liquibase.
*   N + 1 query problem (Fetching a list of books loops queries 1 by 1).
*   Forgetting `@JoinColumn` on the `@ManyToOne` side.
