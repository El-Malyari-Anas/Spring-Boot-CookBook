# Contributing to Spring Boot Cookbook

First off, thank you for considering contributing! It's people like you that make the open-source community such an amazing place to learn, inspire, and create.

## How to Contribute

1.  **Fork the repository**.
2.  **Create a branch** for your feature or fix (`git checkout -b feature/amazing-recipe`).
3.  **Commit your changes** (`git commit -m 'Add some amazing recipe'`).
4.  **Push to the branch** (`git push origin feature/amazing-recipe`).
5.  **Open a Pull Request**.

## Recipe Guidelines

If you are adding a new recipe, please adhere to the following rules to maintain consistency:

### 1. Structure
*   Each recipe must be in its own folder (e.g., `demo-flyway-migration`).
*   It must be a standalone Maven project.
*   It must have its own `README.md`.

### 2. Code Quality
*   **Java 17+** and **Spring Boot 3.x** only.
*   **Constructor Injection** is mandatory. No `@Autowired` on fields.
*   Keep classes focused and small.
*   Use meaningful variable and method names.

### 3. Documentation
*   Explain the *why*, not just the *how*.
*   Mention commonly made mistakes related to the topic.
*   Include steps to run and verify the code.

## Reporting Bugs

If you find a bug, please create an issue describing:
*   What happened.
*   What you expected to happen.
*   Steps to reproduce.

Thanks for helping us make this cookbook better! 🚀
