# Spring Security 6 with JWT Role-Based Authorization

### Description

This project is a back-end implementation demonstrating role-based authorization using **Spring Boot**, **Spring Security 6**, and **JSON Web Tokens (JWT)**.

It provides a secure REST API where endpoints are protected based on user roles (e.g., `ROLE_USER`, `ROLE_ADMIN`). The application handles user registration, authentication (login), and token-based authorization for subsequent requests.

---

- **Secure Authentication:** User login with username and password.
- **JWT Generation:** Generates a signed JWT upon successful login.
- **Role-Based Authorization:** Secures API endpoints using roles (e.g., `ROLE_USER`, `ROLE_ADMIN`).
- **Token Validation:** A custom filter validates the JWT on every secured request.
- **User Registration:** An endpoint to create new users.
- **Centralized Exception Handling:** Handles security-related exceptions gracefully.
- **Centralized HTTP Response Handling:** Handles common HTTP response.

---

## Technologies Used

- **Java:** 21
- **Spring Boot:** 3.5.6
- **Spring Security:** 6.5.5
- **Database:** MySQL
- **JPA (Spring Data JPA):** For database interaction.
- **JWT Library:** jjwt (0.13.0)
- **Build Tool:** Gradle

---

## Getting Started

Follow these instructions to get a copy of the project up and running on your local machine for development and testing.

### Prerequisites

- Java JDK [e.g., 17 or newer]
- [Gradle](https://gradle.org/)
- [MySQL] running locally or on a server.
- A tool to make API requests, [Postman](https://www.postman.com/) or [cURL](https://curl.se/).
- Docker Desktop [Docker](https://docs.docker.com/desktop/).

### Installation

1.  **build and run the docker container for make mysql test db:**

```bash
docker-compose build && docker-compose up -d
```

2.  **Configure the mysql database initial table content:**

```bash
insert into spring_security_jwt_db.countries(id, country_iso, country_name, created_date, updated_date, deleted) values ("2292c629-766b-40ce-873a-760f932a578f", "CA", "Canada", "2025-10-26 00:49:05.545000", "2025-10-26 00:49:05.545000", 0);

insert into spring_security_jwt_db.currencies(id, currency_iso, currency_name, created_date, deleted, updated_date) values ("2292c629-766b-40ce-873a-760f932a578c", "CAD", "Canadian Dollar", "2025-10-26 00:49:05.545000", 0, "2025-10-26 00:49:05.545000");

insert into spring_security_jwt_db.user_roles(id, role, description, created_date, updated_date, deleted) values ("2292c629-766b-40ce-873a-760f932a578r", "ROLE_USER", "User Role", "2025-10-26 00:49:05.545000", "2025-10-26 00:49:05.545000", 0);
```

3. **Build and run the project**

## API Endpoints

Here are the main API endpoints provided by the application.

### Authentication

- **`POST /api/V1/auth/signin`**
  - **Description:** Signin a registered user.
  - **Body (raw JSON):**
    ```json
    {
      "status": 0,
      "message": "Successfully Authenticated.",
      "data": {
        "accessToken": "ACCESS_TOKEN",
        "expiresIn": "2025-10-28T04:34:56.000+00:00",
        "tokenType": "Bearer"
      },
      "path": "/api/V1/auth/signin",
      "timestamp": "2025-10-28T00:28:56.971998"
    }
    ```
  - **Response:** Successfully Authenticated.

* **`POST /api/V1/auth/signup`**
  - **Description:** Register a new user.
  - **Body (raw JSON):**
    ```json
    {
      "email": "test123@test.com",
      "password": "test123"
    }
    ```
  - **Success Response (200 OK):**
    ```json
    {
      "status": 0,
      "message": "User registered successfully.",
      "data": {
        "email": "test123@test.com",
        "role": [
          {
            "role": "ROLE_USER",
            "description": "User Role"
          }
        ],
        "created_date": "2025-10-28T05:13:41.274+00:00"
      },
      "path": "/api/V1/auth/signup",
      "timestamp": "2025-10-28T01:13:41.311656"
    }
    ```

### Test Endpoints (Protected)

To access these endpoints, you must include the JWT in the `Authorization` header.

**Header:** `Authorization: Bearer [your-jwt-token-here]`

### Common Error Response

We use a common error response to show the all errors.

```json
{
  "status": 400,
  "message": "User with the given email already exists.",
  "path": "/api/V1/auth/signup",
  "timestamp": "2025-10-28T01:14:23.083674"
}
```

## Security Configuration

This project uses the latest Spring Security 6+ configuration, which favors a component-based approach.

- **`SecurityConfiguration.java`:** This class defines the main `SecurityFilterChain` bean. It configures:
  - CORS and CSRF settings.
  - Stateless session management (`SessionCreationPolicy.STATELESS`).
  - Authorization rules (`requestMatchers`).
  - The custom `JwtTokenFilter` to be added before the standard `UsernamePasswordAuthenticationFilter`.
- **`JwtTokenFilter.java`:** Intercepts incoming requests, extracts the JWT from the `Authorization` header, validates it, and sets the `Authentication` in the `SecurityContextHolder`.
- **`JwtTokenApplicationService.java`:** A utility class for generating, validating, and parsing JWTs.
- **`UserAuthenticationService.java`:** Implements the `UserDetailsService` interface to load user-specific data from the database.
