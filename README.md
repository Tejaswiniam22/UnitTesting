# EMS Spring Boot — Unit Testing Service & Controller Layers

This project is a minimal Spring Boot application that focuses on **unit testing** the **service** and **controller** layers. The repository/database layer is **mocked** in tests.

## What is included
- `Employee` entity
- `EmployeeRepository` (JPA interface — not tested)
- `EmployeeService` + `EmployeeServiceImpl`
- `EmployeeController` (REST endpoints)
- `EmployeeNotFoundException` and a simple global exception handler
- Unit tests:
  - Service tests using JUnit 5 + Mockito
  - Controller tests using MockMvc and @WebMvcTest with mocked service

## Prerequisites
- Java 17 (or later)
- Maven 3.6+
- (Optional) IDE: IntelliJ IDEA, VSCode, Eclipse

## How to run the tests (step-by-step)
1. Unzip the downloaded archive (if needed).
2. Open a terminal and `cd` into the project directory:
   ```bash
   cd ems-springboot-unittesting
   ```
3. Run tests with Maven:
   ```bash
   mvn test
   ```
   This runs the unit tests for both service and controller layers.

## How this was designed (approach)
1. The `EmployeeService` depends on `EmployeeRepository`. In service tests we mock `EmployeeRepository` using Mockito.
2. The `EmployeeController` depends on `EmployeeService`. In controller tests we use `@WebMvcTest` and `@MockBean` to mock the service and exercise only the controller layer via `MockMvc`.
3. A custom `EmployeeNotFoundException` is used to simulate "not found" cases and a `@ControllerAdvice` maps it to HTTP 404 for controller tests.

## Running the application (optional)
This project is configured as a normal Spring Boot app. To run:
```bash
mvn spring-boot:run
```
The running application will expose endpoints:
- `GET /employees/{id}`
- `GET /employees/department/{dept}`

Because the focus is unit tests, no data source is pre-populated.

---

If you want help running the tests, or converting the project to Gradle, or adding integration tests that use an in-memory DB, tell me and I'll update the project.
