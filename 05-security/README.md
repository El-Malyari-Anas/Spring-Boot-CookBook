# 05 - Spring Security & JWT

## 📌 Goal
Secure APIs using **Spring Security 6** and **JSON Web Tokens (JWT)**.

## 🧠 Concepts Covered
1.  **SecurityFilterChain**: The modern way to configure security (no more `WebSecurityConfigurerAdapter`).
2.  **AuthenticationManager**: Handles login logic.
3.  **JWT Filter**: A custom filter that intercepts requests, checks the header, and validates the token.
4.  **Stateless Session**: We tell Spring Security NOT to store sessions, because JWTs are self-contained.

## 📂 Project
*   `demo-security-jwt`: A complete Auth system with Login, Registration, and Protected Endpoints.

## 🚀 How to Run
1.  `mvn spring-boot:run`
2.  **Register** a user: `POST /api/auth/register`
3.  **Login** to get a Token: `POST /api/auth/login`
4.  **Access Protected Route**: `GET /api/demo` with Header `Authorization: Bearer <your-token>`
