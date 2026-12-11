# E-Commerce Backend – Spring Boot

A RESTful E-Commerce Backend application developed using Java and Spring Boot with MySQL database integration.

## Project Overview

This project provides backend services for an online shopping application. It allows users to manage product information through REST APIs.

## Technologies Used

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- MySQL 8
- Maven
- Hibernate
- Jakarta Validation
- Git and GitHub

## Features

- Add new products
- View all products
- Search products by ID
- Update product details
- Delete products
- Validate product information
- Store product data in MySQL
- Health check API

## Project Structure

```text
src/main/java/com/ecommerce/
├── controller/
│   ├── HealthController.java
│   └── ProductController.java
├── model/
│   └── Product.java
├── repository/
│   └── ProductRepository.java
└── service/
    └── ProductService.java
```

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/health | Check application status |
| POST | /api/products | Add a product |
| GET | /api/products | View all products |
| GET | /api/products/{id} | Get product by ID |
| PUT | /api/products/{id} | Update a product |
| DELETE | /api/products/{id} | Delete a product |

## Database Configuration

This project uses MySQL.

Create a database named `ecommerce` and configure credentials locally in `application.properties`.

Never commit real database passwords to GitHub.

## Run the Application

```bash
./mvnw spring-boot:run
```

Application URL: `http://localhost:8080`

## API Testing

The REST APIs were tested using curl commands.

Example:

```bash
curl http://localhost:8080/api/products
```

## Project Status

Product CRUD operations and the health check API have been implemented and tested successfully.

## Author

Karthika S

Computer Science and Engineering Student