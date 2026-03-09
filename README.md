# Secure Multi-Tenant Ecommerce Backend

This project is a Spring Boot backend implementing secure authentication and multi-tenant architecture.

## Features

- Spring Boot REST API
- JWT Authentication
- Role-based Security
- Multi-Tenant Architecture
- Separate Databases per Tenant
- Tenant-based Product Management

## Technologies Used

- Java
- Spring Boot
- Spring Security
- JWT
- Spring Data JPA
- PostgreSQL
- Maven

## Multi-Tenant Architecture

Each tenant uses a separate database.

Example:

Tenant1 → tenant1 database  
Tenant2 → tenant2 database

Tenant switching is done using request header:

X-Tenant-ID


Example:


X-Tenant-ID: tenant1


## APIs

### Login

POST /api/auth/login

### Get Current Tenant

GET /api/tenants/current

### Create Product

POST /api/products

### Get Products

GET /api/products

## Example Request

Create Product:


POST /api/products
Header:
X-Tenant-ID: tenant1


Body:


{
"name": "Laptop",
"price": 50000,
"quantity": 10
}


## Database Setup

Create databases:


tenant1
tenant2


Tables:


users
roles
tenants
products


## Author

Selva Kumar