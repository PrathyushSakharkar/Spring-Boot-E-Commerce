# E-Commerce REST API

A production-style RESTful backend for an e-commerce platform built 
with Spring Boot, featuring a clean 5-layer architecture and 
multi-database integration.

## Features
- 20+ REST API endpoints across 5 modules
- User registration and management
- Customer profile management
- Product catalog with CRUD operations
- Cart management
- Order processing
- Multi-database integration (MySQL + Oracle + MongoDB)
- API documentation with Swagger UI
- Containerized with Docker

## Tech Stack
- **Backend:** Java, Spring Boot
- **Databases:** MySQL, Oracle, MongoDB
- **ORM:** Hibernate, JPA
- **API Docs:** Swagger UI
- **Testing:** Postman
- **Build Tool:** Maven
- **Containerization:** Docker

## Architecture
```
5-Layer Architecture
├── Controller Layer     # REST API endpoints
├── Service Layer        # Business logic
├── ServiceImpl Layer    # Service implementations  
├── Repository Layer     # Database operations
└── Entity Layer         # Data models
```

## Modules
| Module | Endpoints | Database |
|--------|-----------|----------|
| Users | Register, Login, Update, Delete | MySQL |
| Customers | Profile CRUD | MySQL |
| Products | Add, Update, Delete, Get All | Oracle |
| Cart | Add to cart, Remove, View | MongoDB |
| Orders | Place, View, Cancel | MySQL |

## How to Run

### Prerequisites
- Java 17+
- Maven
- MySQL
- MongoDB
- Docker (optional)

### Steps
```bash
# Clone the repository
git clone https://github.com/PrathyushSakharkar/Spring-Boot-E-Commerce.git

# Navigate to project
cd Spring-Boot-E-Commerce

# Configure databases in application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce
spring.data.mongodb.uri=mongodb://localhost:27017/ecommerce

# Run the application
mvn spring-boot:run
```

## API Documentation
Once the app is running, access Swagger UI at:
```
http://localhost:8080/swagger-ui.html
```

## Project Structure
```
src/
├── main/
│   ├── java/
│   │   └── com/ecommerce/
│   │       ├── controller/      # REST controllers
│   │       ├── service/         # Service interfaces
│   │       ├── serviceImpl/     # Service implementations
│   │       ├── repository/      # JPA repositories
│   │       └── entity/          # JPA entities
│   └── resources/
│       └── application.properties
```

## Author
Prathyush Sakharkar  
[GitHub](https://github.com/PrathyushSakharkar) | 
[LinkedIn](https://linkedin.com/in/prathyush-sakharkar-dev)
```

---

Now for the **Chat App GitHub description** (short one-liner for the repo):
```
Real-time group chat application built with Spring Boot, 
WebSocket, STOMP protocol and Thymeleaf. Multiple users 
can chat simultaneously via a shared browser link.
