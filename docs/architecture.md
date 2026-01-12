# Architecture Guidelines

## Layers
We follow the standard 3-layer architecture:
1.  **Web Layer (`controller`)**: Handles HTTP requests, validation, and serialization. **NO BUSINESS LOGIC HERE.**
2.  **Business Layer (`service`)**: Contains the core logic. Transaction boundaries start here (`@Transactional`).
3.  **Data Layer (`repository`)**: Interfaces with the database.

## DTOs (Data Transfer Objects)
*   **Entities** (`@Entity`) should NEVER be returned by the Controller.
*   Always map Entities to **DTOs** before returning response.
*   Use **Records** (Java 17 features) for immutable DTOs.
