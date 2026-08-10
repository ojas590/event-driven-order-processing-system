# ⚡ Event-Driven Order Processing System

> A production-style backend system built with **Spring Boot, Apache Kafka, MySQL, JPA, REST APIs, Swagger/OpenAPI, and Docker** to demonstrate event-driven architecture and asynchronous order processing.

---

## 🚀 Overview

The **Event-Driven Order Processing System** is a backend application that manages customer orders using an **event-driven architecture**.

When an order is created, the system:

1. Validates the incoming request
2. Stores the order in MySQL
3. Publishes an `OrderCreated` event to Apache Kafka
4. Kafka consumers process the event asynchronously
5. Different services/components handle inventory, payment, and notification workflows
6. The order status is updated after successful processing

This project demonstrates how modern backend systems can use **Kafka-based asynchronous communication** instead of tightly coupling every operation inside a single request.

---

## 🏗️ Architecture

```text
                         ┌──────────────────────┐
                         │       Client         │
                         │ Swagger / REST API   │
                         └──────────┬───────────┘
                                    │
                                    │ HTTP
                                    ▼
                         ┌──────────────────────┐
                         │   Order Controller   │
                         └──────────┬───────────┘
                                    │
                                    ▼
                         ┌──────────────────────┐
                         │    Order Service     │
                         └──────────┬───────────┘
                                    │
                    ┌───────────────┴───────────────┐
                    │                               │
                    ▼                               ▼
          ┌──────────────────┐            ┌──────────────────┐
          │      MySQL       │            │   Kafka Producer │
          │   Order Storage  │            │                  │
          └──────────────────┘            └────────┬─────────┘
                                                   │
                                                   │ OrderCreated Event
                                                   ▼
                                      ┌────────────────────────┐
                                      │      Apache Kafka       │
                                      │     Event Streaming    │
                                      └───────────┬────────────┘
                                                  │
                         ┌────────────────────────┼────────────────────────┐
                         │                        │                        │
                         ▼                        ▼                        ▼
                ┌────────────────┐      ┌────────────────┐      ┌────────────────┐
                │    Payment     │      │   Inventory    │      │ Notification   │
                │    Consumer    │      │    Consumer    │      │    Consumer    │
                └────────────────┘      └────────────────┘      └────────────────┘
                         │                        │                        │
                         └────────────────────────┼────────────────────────┘
                                                  │
                                                  ▼
                                      ┌────────────────────────┐
                                      │     Order Status        │
                                      │  CREATED → COMPLETED   │
                                      └────────────────────────┘


✨ Key Features
✅ RESTful Order Management API
✅ Create, read, update and delete orders
✅ MySQL database persistence
✅ Spring Data JPA
✅ Apache Kafka event-driven communication
✅ Asynchronous order processing
✅ Payment event consumer
✅ Inventory event consumer
✅ Notification event consumer
✅ Custom exception handling
✅ Request validation
✅ Global validation error handling
✅ Swagger/OpenAPI documentation
✅ Spring Boot Actuator health monitoring
✅ Docker-based infrastructure
✅ Clean layered architecture
✅ Java 21
✅ Maven build system
🛠️ Tech Stack
Technology	Purpose
☕ Java 21	Programming language
🌱 Spring Boot	Backend framework
🌐 Spring Web	REST APIs
🗄️ Spring Data JPA	Database access
🐬 MySQL	Relational database
📨 Apache Kafka	Event streaming
📖 Swagger / OpenAPI	API documentation
❤️ Spring Boot Actuator	Application monitoring
🐳 Docker	Infrastructure/containerization
📦 Maven	Dependency management & build
🔐 Jakarta Validation	Request validation
🧰 Lombok	Boilerplate reduction
📁 Project Structure
order-processing-system/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── ojas/
│   │   │           └── orderprocessing/
│   │   │               │
│   │   │               ├── controller/
│   │   │               │   └── OrderController.java
│   │   │               │
│   │   │               ├── dto/
│   │   │               │   └── CreateOrderRequest.java
│   │   │               │
│   │   │               ├── exception/
│   │   │               │   ├── GlobalExceptionHandler.java
│   │   │               │   └── OrderNotFoundException.java
│   │   │               │
│   │   │               ├── kafka/
│   │   │               │   ├── KafkaConfig.java
│   │   │               │   ├── OrderCreatedEvent.java
│   │   │               │   ├── OrderEventProducer.java
│   │   │               │   ├── PaymentConsumer.java
│   │   │               │   ├── InventoryConsumer.java
│   │   │               │   └── NotificationConsumer.java
│   │   │               │
│   │   │               ├── model/
│   │   │               │   ├── Order.java
│   │   │               │   └── OrderStatus.java
│   │   │               │
│   │   │               ├── repository/
│   │   │               │   └── OrderRepository.java
│   │   │               │
│   │   │               ├── service/
│   │   │               │   └── OrderService.java
│   │   │               │
│   │   │               └── OrderProcessingSystemApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── docker-compose.yml
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
🔄 Order Processing Flow

The main workflow is:

Client
  │
  │ POST /api/orders
  ▼
OrderController
  │
  │ Validate request
  ▼
OrderService
  │
  ├──────────────► MySQL
  │                 Save Order
  │
  └──────────────► Kafka
                    Publish OrderCreated
                         │
                         ▼
                  Kafka Consumers
                    │     │     │
                    ▼     ▼     ▼
                 Payment Inventory Notification
                    │     │     │
                    └─────┼─────┘
                          ▼
                     Order Processing
                          │
                          ▼
                       COMPLETED
📡 REST API

Base URL:

http://localhost:8080
Create Order
POST /api/orders
Request
{
  "customerName": "Ojas",
  "productName": "Gaming Laptop",
  "quantity": 1,
  "totalAmount": 75000
}
Response
{
  "id": 1,
  "customerName": "Ojas",
  "productName": "Gaming Laptop",
  "quantity": 1,
  "totalAmount": 75000.00,
  "status": "CREATED",
  "createdAt": "2026-08-10T08:25:53"
}
Get All Orders
GET /api/orders

Example:

[
  {
    "id": 1,
    "customerName": "Ojas",
    "productName": "Gaming Laptop",
    "quantity": 1,
    "totalAmount": 75000.00,
    "status": "COMPLETED"
  }
]
Get Order by ID
GET /api/orders/{id}

Example:

GET /api/orders/1
Update Order Status
PUT /api/orders/{id}/status

Example:

PUT /api/orders/1/status?status=COMPLETED
Delete Order
DELETE /api/orders/{id}

Example:

DELETE /api/orders/2
🧪 Request Validation

The application validates incoming order requests using Jakarta Validation.

Example invalid request:

{
  "customerName": "",
  "productName": "",
  "quantity": 0,
  "totalAmount": -100
}

The API returns:

{
  "status": 400,
  "message": "Validation failed",
  "errors": {
    "customerName": "Customer name is required",
    "productName": "Product name is required",
    "quantity": "Quantity must be at least 1",
    "totalAmount": "Amount must be greater than 0"
  }
}

This prevents invalid data from entering the system.

⚠️ Exception Handling

The application includes centralized exception handling through:

GlobalExceptionHandler

For example, requesting a non-existing order:

GET /api/orders/999

returns:

404 NOT FOUND

instead of exposing an internal server error.

📨 Kafka Event Architecture

When an order is successfully created, the application publishes an:

OrderCreatedEvent

The event contains information such as:

Order ID
Customer Name
Product Name
Quantity
Total Amount

Kafka consumers can then independently process the event.

Consumers
OrderCreatedEvent
       │
       ├──► Payment Consumer
       │
       ├──► Inventory Consumer
       │
       └──► Notification Consumer

This approach makes the system more scalable and loosely coupled.

🗄️ Database

The project uses:

MySQL

with:

Spring Data JPA

Orders are persisted in the database with fields including:

id
customerName
productName
quantity
totalAmount
status
createdAt
📚 API Documentation

Swagger/OpenAPI documentation is available when the application is running.

Open:

http://localhost:8080/swagger-ui/index.html

Swagger provides an interactive interface for:

Creating orders
Retrieving orders
Updating order status
Deleting orders
Testing validation
Viewing API schemas
❤️ Health Monitoring

Spring Boot Actuator is enabled for application health monitoring.

Health endpoint:

http://localhost:8080/actuator/health

Example:

{
  "status": "UP"
}

The application also exposes:

liveness
readiness

health groups.

🐳 Running with Docker

The project includes:

docker-compose.yml

for infrastructure setup.

Make sure Docker Desktop is installed and running.

Then:

docker compose up -d

Check running containers:

docker ps

To stop the infrastructure:

docker compose down
▶️ Running the Application
1. Clone the repository
git clone https://github.com/YOUR_USERNAME/event-driven-order-processing-system.git
cd event-driven-order-processing-system
2. Start infrastructure
docker compose up -d
3. Start Spring Boot

Using Maven:

mvn spring-boot:run

or on Windows:

.\mvnw.cmd spring-boot:run
4. Open Swagger
http://localhost:8080/swagger-ui/index.html
5. Check application health
http://localhost:8080/actuator/health
🧪 Testing

The project has been manually tested using:

Swagger UI
PowerShell REST requests
REST API endpoints
Invalid request validation
404 order handling
Kafka-based order processing
Actuator health endpoint

Example:

Invoke-RestMethod `
    -Uri "http://localhost:8080/api/orders"

Example order creation:

$body = @{
    customerName = "Ojas"
    productName = "Wireless Mouse"
    quantity = 1
    totalAmount = 1500
} | ConvertTo-Json

Invoke-RestMethod `
    -Uri "http://localhost:8080/api/orders" `
    -Method Post `
    -ContentType "application/json" `
    -Body $body
🎯 Learning Objectives

This project was built to understand and demonstrate:

REST API development
Spring Boot application architecture
Dependency Injection
Spring Data JPA
MySQL database integration
Kafka producers and consumers
Event-driven architecture
Asynchronous processing
DTOs
Request validation
Global exception handling
API documentation
Application monitoring
Docker-based infrastructure
Maven project management
🧠 Architecture Principles

The project follows several backend development principles:

Separation of Concerns

Different responsibilities are separated into:

Controller
    ↓
Service
    ↓
Repository
    ↓
Database

Kafka communication is handled independently through producers and consumers.

Loose Coupling

Kafka allows different processing components to react to events without tightly coupling them to the order creation request.

Centralized Error Handling

Application exceptions and validation errors are handled through a centralized exception handler.

🔮 Future Improvements

Possible future enhancements include:

🔐 JWT authentication and authorization
👤 User management
🛒 Product/catalog service
💳 Real payment gateway integration
📦 Dedicated inventory microservice
🔔 Email/SMS notification service
🔁 Kafka retry and dead-letter topics
📊 Monitoring dashboard
🧪 Automated unit and integration tests
☁️ Cloud deployment
🔄 CI/CD pipeline
🐳 Full containerized deployment
📈 Distributed tracing
👨‍💻 Author

Ojas Hiwarkar

Information Technology Engineering Student

Interested in:

Software Development
Backend Development
Java
Spring Boot
Distributed Systems
Event-Driven Architecture
Generative AI
⭐ Why This Project?

This project was created to gain practical experience with modern backend engineering concepts, particularly how real-world applications can use REST APIs, databases, Kafka, asynchronous processing, validation, monitoring, and containerized infrastructure together.

If you found this project useful, consider giving it a ⭐ on GitHub!

📄 License

This project is intended for educational and portfolio purposes.


### One important thing before you paste it

I intentionally left this:

```text
YOUR_USERNAME