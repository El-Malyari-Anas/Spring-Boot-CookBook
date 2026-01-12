# 00 - Spring Boot Fundamentals

## 📌 Goal
Understand the core magic of Spring Boot: **Auto-configuration**, **Starters**, and **Properties**.

## 🧠 Concepts Covered
1.  **Starters**: How `spring-boot-starter-web` pulls in Tomcat, Jackson, and Spring MVC automatically.
2.  **Auto-configuration**: How Spring Boot configures beans based on the classpath.
3.  **Application Config**: Using `application.properties` (and `application.yml`) to control behavior.
4.  **CommandLineRunner**: How to run code at startup.

## 📂 Projects
*   `demo-fundamentals`: A simple console application that demonstrates dependency injection and property injection.

## 🚀 How to Run
1.  `cd demo-fundamentals`
2.  `mvn spring-boot:run`
3.  Observe the logs to see how properties are loaded and the runner executes.
