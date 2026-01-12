# 03 - REST API

## 📌 Goal
Build a professional REST API that handles errors gracefully, validates input, and uses proper HTTP status codes.

## 🧠 Concepts Covered
1.  **@RestController**: The entry point for JSON APIs.
2.  **Request Handling**: `@GetMapping`, `@PostMapping`, `@RequestBody`, `@PathVariable`.
3.  **Validation**: Using `@Valid` and Bean Validation notations (`@NotBlank`, `@Min`).
4.  **Global Exception Handling**: Using `@RestControllerAdvice` to catch errors globally and return a standard JSON error response instead of a stack trace.

## 📂 Project
*   `demo-rest-api`: A Product Management API.

## 🚀 How to Run
1.  `mvn spring-boot:run`
2.  Test with Postman or Curl:
    *   **GET** `http://localhost:8080/api/products`
    *   **POST** `http://localhost:8080/api/products` (Try sending invalid data to see validation in action!)

## 🧪 Sample Request (POST)
```json
{
  "name": "Laptop",
  "price": 999.99
}
```
