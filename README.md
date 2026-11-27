# E-Commerce Demo Project

A personal full-stack project exploring modern web application architecture, REST API development, database integration, authentication, and Docker-based deployment.

[![Java](https://img.shields.io/badge/Java-21-orange)](https://www.oracle.com/java/) [![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.1.x-green)](https://spring.io/projects/spring-boot) [![React](https://img.shields.io/badge/React-19-blue)](https://react.dev/) [![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-336791)](https://www.postgresql.org/) [![Docker](https://img.shields.io/badge/Docker-Containerized-2496ED)](https://www.docker.com/)

## Overview

This project demonstrates how multiple components of an e-commerce application can work together:

- A React frontend for presenting product information
- A Spring Boot product service for catalog operations
- A separate Spring Boot authentication service
- PostgreSQL for persistent storage
- Docker and Maven for building and running the backend services

It is a personal learning project designed to demonstrate practical skills in full-stack development and service-oriented application design.

## Project Status

The repository is under active development. The product service contains a working REST API and frontend integration, while authentication and broader e-commerce functionality are planned or in progress.

## Key Features

- Product CRUD REST endpoints
- Pagination and partial product updates
- Request and response DTOs
- Bean validation
- Centralized exception handling
- Spring Data JPA persistence
- PostgreSQL database integration
- OAuth2 resource-server and Spring Security dependencies
- React components for product retrieval and display
- Docker support for the product service
- Maven Wrapper and JUnit-based testing support
- Spring Actuator monitoring support
- Jenkins pipeline configuration

## Technology Stack

| Area | Technologies |
|---|---|
| Backend | Java 21, Spring Boot, Spring Web MVC |
| Persistence | Spring Data JPA, PostgreSQL |
| Security | Spring Security, OAuth2 resource server |
| Frontend | React 19, JavaScript, CSS, Vite |
| API Documentation | SpringDoc OpenAPI |
| Testing | JUnit 5, Spring Boot test starters |
| Build Tools | Maven, npm |
| DevOps | Docker, Jenkins |

## Architecture

```text
React Frontend
      |
      | HTTP / REST
      v
Product Service (Spring Boot)
      |
      | JPA
      v
PostgreSQL Database

Authentication Service (Spring Boot)
      |
      | Spring Security / OAuth2
      v
Protected Application Resources
```

The application is organized into separate frontend and backend modules:

```text
e-commerce-demo-project/
├── frontend/                 # React and Vite user interface
│   └── src/
│       ├── api/              # API request utilities
│       ├── components/       # Product UI components
│       ├── App.jsx           # Main application component
│       └── main.jsx          # React entry point
│
├── product-service/
│   └── shopping-app/         # Spring Boot product REST API
│       └── src/
│           ├── main/         # Controllers, DTOs, services, repositories
│           └── test/         # Application tests
│
└── auth-service/
    └── auth_service/         # Spring Boot authentication service
        └── src/              # Security and application source code
```

## Product API

Base URL:

```text
http://localhost:8081
```

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/products/getAllProducts?page=0&size=10` | Retrieves paginated products |
| `GET` | `/api/products/getProductById/{id}` | Retrieves a product by ID |
| `POST` | `/api/products/addProduct` | Adds a product |
| `PUT` | `/api/products/updateProduct/{id}` | Replaces product data |
| `PATCH` | `/api/products/updateProduct/{id}` | Partially updates product data |
| `DELETE` | `/api/products/deleteProduct/{id}` | Deletes a product |

Example request:

```http
POST /api/products/addProduct
Content-Type: application/json
```

```json
{
  "name": "Laptop",
  "description": "Gaming laptop",
  "price": 1200.50,
  "stock": 10
}
```

## Getting Started

### Prerequisites

- Java 21
- Maven or Maven Wrapper
- PostgreSQL
- Node.js and npm
- Docker, if using the containerized backend

### 1. Clone the Repository

```bash
git clone https://github.com/thedevcodes1/e-commerce-demo-project.git
cd e-commerce-demo-project
```

### 2. Configure PostgreSQL

Create a PostgreSQL database:

```sql
CREATE DATABASE myapp_db;
```

Configure the required environment variables:

```dotenv
DB_URL=jdbc:postgresql://localhost:5432/myapp_db
DB_USERNAME=your_username
DB_PASSWORD=your_password
JWT_SECRET=your-secret-key
```

### 3. Start the Product Service

```bash
cd product-service/shopping-app
./mvnw spring-boot:run
```

On Windows:

```bash
cd product-service\shopping-app
mvnw.cmd spring-boot:run
```

The service runs at:

```text
http://localhost:8081
```

### 4. Start the Frontend

In a separate terminal:

```bash
cd frontend
npm install
npm run dev
```

The frontend runs at:

```text
http://localhost:5173
```

Configure the frontend API URL in `frontend/.env.development`:

```dotenv
VITE_PRODUCT_API_URL=http://localhost:8081
```

## Running with Docker

Build and run the product service container:

```bash
cd product-service/shopping-app
docker build -t shopping-app .
docker run -p 8081:8081 \
  -e DB_URL='jdbc:postgresql://host.docker.internal:5432/myapp_db' \
  -e DB_USERNAME='your_username' \
  -e DB_PASSWORD='your_password' \
  -e JWT_SECRET='your-secret-key' \
  shopping-app
```

## Testing

Run the product-service tests:

```bash
cd product-service/shopping-app
./mvnw test
```

Run the frontend linter:

```bash
cd frontend
npm run lint
```

Create a frontend production build:

```bash
cd frontend
npm run build
```

## Skills Demonstrated

- Building REST APIs with Spring Boot
- Designing layered backend applications
- Implementing JPA repositories and database entities
- Creating paginated endpoints and partial updates
- Using DTOs to separate API and persistence models
- Adding global exception handling and validation
- Building React components and managing application state
- Connecting frontend applications to backend APIs
- Working with PostgreSQL and environment-based configuration
- Using Maven, Docker, npm, and Jenkins
- Organizing a multi-module full-stack project

## Personal Development Goals

This project is used to continue developing skills in:

- Authentication and authorization
- Full frontend and backend integration
- Automated test coverage
- API security
- Deployment and CI/CD
- Microservice communication
- Production-ready configuration and error handling
- Container orchestration

## Future Enhancements

- Complete authentication flows
- Add user accounts and roles
- Add shopping cart and checkout functionality
- Add order management
- Expand unit and integration test coverage
- Improve frontend state management and UI
- Add API integration tests
- Add Docker Compose for the complete stack
- Add deployment documentation

## License

No license has been selected for this personal project.
