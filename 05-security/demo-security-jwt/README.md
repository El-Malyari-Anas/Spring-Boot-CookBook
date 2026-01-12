# Demo: Security & JWT

## 🎯 Goal
Implement a stateless authentication system.

## 🔍 Code Walkthrough
1.  **`config/SecurityConfig.java`**:
    *   `securityFilterChain`: Configures the HTTP security.
    *   `SessionCreationPolicy.STATELESS`: Tells Spring NOT to store sessions.
2.  **`config/JwtAuthenticationFilter.java`**:
    *   Intercepts every request.
    *   Checks for `Authorization: Bearer <token>`.
    *   If valid, sets the User in the `SecurityContext`.
3.  **`service/JwtService.java`**:
    *   Generates tokens using a secret key.
    *   Validates tokens.

## ⚠️ Common Mistakes
*   Hardcoding the `SECRET_KEY` in production. (Always use Env Variables).
*   Forgetting to whitelist the `/auth/login` endpoints (Infinite loop or 403).
*   Not adding the Filter before the standard UsernamePasswordAuthenticationFilter.
