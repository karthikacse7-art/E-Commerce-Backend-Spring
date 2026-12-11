# E-Commerce Backend – Spring Boot

A RESTful E-Commerce Backend application built using Java and Spring Boot. This project provides APIs to manage products with MySQL database integration.

## Project Overview

The E-Commerce Backend is designed to provide server-side functionality for an online shopping application. It allows users to create, view, search, update, and delete product information through REST APIs.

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
- Retrieve all products
- Search products by ID
- Update existing products
- Delete products
- Validate product information
- Store product data in MySQL
- RESTful API architecture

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

Create a database named `ecommerce` and configure the database credentials in:

`src/main/resources/application.properties`

Never commit real database passwords to GitHub.

## Run the Application

1. Clone the repository.
2. Open the project in your IDE or Codespaces.
3. Configure your MySQL database.
4. Run the following command:

```bash
./mvnw spring-boot:run
```

The application runs on:

`http://localhost:8080`

## API Testing

The REST APIs were tested using curl commands.

Example:

```bash
curl http://localhost:8080/api/products
```

## Project Status

Core product management APIs have been implemented and tested successfully.

## Author

Karthika S

Computer Science and Engineering Student
