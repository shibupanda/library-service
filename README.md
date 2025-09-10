# Library Service

A simple RESTful Library API built with 
**Spring Boot**, **Java 17**, **Maven**, and **H2 in-memory database**.  
This API allows you to **list all books**, perform **CRUD operations**, 
and supports **pagination**, **validation**, and proper **exception handling**.

---

## Tech Stack

- Java 17
- Spring Boot 3.5.5
- Spring Data JPA
- H2 Database
- Maven
- Jakarta Validation

---

## Running the Project

1. Clone the repository:
    ```bash
    git clone
    cd library-service
    ```
2. Build and run using Maven:
    ```bash
    mvn spring-boot:run
    ```
3. The application will start on port 8080.
4. H2 console is available at: http://localhost:8080/h2-console
    * JDBC URL: jdbc:h2:mem:library
    * Username: sa
    * password: <empty>.

## API Endpoints

1. List all books (pagination)
    ```arduino
    GET /api/v1/books?page=0&size=10
    ```
2. Get a book by ID
    ```arduino
    GET /api/v1/books/{id}
    ```
3. Create a new book
    ```arduino
    POST /api/v1/books
    Content-Type: application/json
    
    {
      "title": "Effective Java",
      "author": “Shibu Prasad Panda“,
      "isbn": "9780134685991",
      "publishedYear": 2023
    }
    ```
4. Update an existing book
    ```arduino
    PUT /api/v1/books/{id}
    Content-Type: application/json
    
    {
      "title": "Effective Java - 3rd Edition",
      "author": “Shibu Panda“,
      "isbn": "9780134685991",
      "publishedYear": 2024
    }
    ```
5. Delete a book
    ```arduino
    DELETE /api/v1/books/{id}
    ```

## TODO

- [ ] Add search by author/title endpoints
- [ ] Implement sorting and filtering
- [ ] Add security (JWT/OAuth)
- [ ] Integrate with PostgresSQL/MySQL for persistent storage
- [ ] Add unit and integration tests
- [ ] Enhance the response format
- [ ] Implement logger

## Author

Shibu Prasad Panda

Date: 2025-09-10