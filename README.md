# Blog Management REST API

## Project Description
A Spring Boot REST API for managing blog posts, categories, and comments.

## Features
- CRUD operations for Posts
- Category management
- Comment management
- Validation
- Global exception handling
- DTO architecture
- Pagination support
- Swagger documentation
- Logging with SLF4J
- H2 Database

## Technologies Used
- Java 17
- Spring Boot 3
- Spring Data JPA
- Hibernate
- H2 Database
- Swagger / OpenAPI
- Maven

## API Endpoints

### Posts
GET /api/posts

POST /api/posts

PUT /api/posts/{id}

DELETE /api/posts/{id}

GET /api/posts?page=0&size=5

### Categories
GET /api/categories

POST /api/categories

### Comments
GET /api/comments/post/{postId}

POST /api/comments

## Run Project

mvn spring-boot:run

Swagger:

http://localhost:8081/swagger-ui.html