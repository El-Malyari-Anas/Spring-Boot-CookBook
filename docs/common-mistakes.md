# Common Spring Boot Mistakes

## 1. The Fat Controller
**Mistake**: Putting business logic (calculations, complex checks) inside the `@RestController`.
**Fix**: Move it to a `@Service` class.

## 2. N+1 Query Problem
**Mistake**: Fetching a list of entities that have relationships, causing 1 query for the list + N queries for each item.
**Fix**: Use `JOIN FETCH` in JPQL or EntityGraphs.

## 3. Checked Exceptions everywhere
**Mistake**: Throwing `Exception` or Checked Exceptions from Services.
**Fix**: Use RuntimeExceptions (e.g., `UserNotFoundException extends RuntimeException`). Spring Transactions only rollback on RuntimeExceptions by default!
