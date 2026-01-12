# Demo: Spring Boot Fundamentals

## 🎯 Goal
Demonstrate how to create a basic Spring Boot application, use `application.properties`, and execute code at startup using `CommandLineRunner`.

## 🛠 Technologies
*   Spring Boot Starter
*   Java 17
*   Maven

## 🏃 It How to Run
```bash
mvn spring-boot:run
```

## 🔍 Code Explanation
*   `@SpringBootApplication`: A convenience annotation that adds all of the following:
    *   `@Configuration`: Tags the class as a source of bean definitions.
    *   `@EnableAutoConfiguration`: Tells Spring Boot to start adding beans based on classpath settings.
    *   `@ComponentScan`: Tells Spring to look for other components, configurations, and services in the `com/example` package.
*   `CommandLineRunner`: An interface used to run code after the application context is loaded.
*   `@Value("${app.name}")`: Injects the value from `application.properties`.

## ⚠️ Common Mistakes
*   Forgetting `@Component` on the runner class (Spring won't detect it).
*   Typing the property key wrong in `@Value`.
