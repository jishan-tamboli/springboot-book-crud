# Spring Boot Book CRUD API

This is a simple backend project where I built a Book Management REST API using Spring Boot and MySQL.

The goal of this project was to properly understand:

- How CRUD works in real backend
- How to use JPA and Hibernate
- How Optional works
- How to return proper HTTP status codes using ResponseEntity
- How to connect Spring Boot with MySQL
- How to structure Controller, Service and Repository layers

---

## Tech Used

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven

---

## Features Implemented

- Add a new book
- Get all books
- Get book by id
- Update book
- Delete book
- Unique ISBN constraint handling
- Proper 404 handling using Optional
- Correct HTTP responses (200, 201, 204, 404)

---

## API 

POST   /books/v1/add-Book  
GET    /books/v1  
GET    /books/v1/{id}  
PUT    /books/v1/{id}  
DELETE /books/v1/{id}

---

