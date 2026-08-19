# ⚡ Event-Driven Order Processing System

> A production-style backend application built with **Java 21, Spring Boot, Apache Kafka, MySQL, Spring Data JPA, REST APIs, Swagger/OpenAPI, Docker, Aiven, and Render** to demonstrate event-driven architecture and asynchronous order processing.

---

## 🚀 Live Project

### 🌐 Live Application

https://event-driven-order-processing-system-0aqo.onrender.com

### 📖 Live Swagger UI

https://event-driven-order-processing-system-0aqo.onrender.com/swagger-ui/index.html

### 💚 Health Check

https://event-driven-order-processing-system-0aqo.onrender.com/actuator/health

### 💻 GitHub Repository

https://github.com/ojas590/event-driven-order-processing-system

### ☁️ Deployment

The application is deployed on **Render**.

### 📨 Kafka Infrastructure

Apache Kafka is hosted using **Aiven** for the production deployment.

---

# 📌 Overview

The **Event-Driven Order Processing System** is a backend application that manages customer orders using an **event-driven architecture**.

When an order is created, the system:

1. Validates the incoming request.
2. Stores the order in MySQL.
3. Publishes an `OrderCreated` event to Apache Kafka.
4. Kafka consumers process the event asynchronously.
5. Inventory processing is performed.
6. Payment processing is performed.
7. Notification processing is triggered.
8. The order is marked as successfully completed.

This project demonstrates how backend systems can use **asynchronous event-driven communication** to separate different processing responsibilities.

---

# 🏗️ Architecture

```text
                         ┌─────────────────────────┐
                         │         Client          │
                         │   Swagger / REST API    │
                         └────────────┬────────────┘
                                      │
                                      │ HTTP
                                      ▼
                         ┌─────────────────────────┐
                         │    Order Controller     │
                         └────────────┬────────────┘
                                      │
                                      ▼
                         ┌─────────────────────────┐
                         │      Order Service      │
                         └────────────┬────────────┘
                                      │
                       ┌──────────────┴──────────────┐
                       │                             │
                       ▼                             ▼
              ┌────────────────┐          ┌──────────────────┐
              │      MySQL     │          │  Kafka Producer  │
              │ Order Storage  │          │                  │
              └────────────────┘          └────────┬─────────┘
                                                    │
                                                    │ OrderCreated
                                                    ▼
                                      ┌─────────────────────────┐
                                      │      Apache Kafka        │
                                      │   Event Streaming Layer  │
                                      └────────────┬────────────┘
                                                   │
                          ┌────────────────────────┼────────────────────────┐
                          │                        │                        │
                          ▼                        ▼                        ▼
                 ┌────────────────┐      ┌────────────────┐      ┌──────────────────┐
                 │    Inventory   │      │    Payment     │      │   Notification   │
                 │    Consumer    │      │    Consumer    │      │    Consumer      │
                 └────────────────┘      └────────────────┘      └──────────────────┘
                          │                        │                        │
                          └────────────────────────┼────────────────────────┘
                                                   │
                                                   ▼
                                      ┌─────────────────────────┐
                                      │     Order Completed      │
                                      └─────────────────────────┘

🔄 Event-Driven Order Flow
Client
  │
  │ POST /api/orders
  ▼
Order Controller
  │
  │ Validate Request
  ▼
Order Service
  │
  ├──────────────► MySQL
  │                 Save Order
  │
  └──────────────► Kafka
                    Publish OrderCreated
                         │
                         ▼
                  Apache Kafka
                         │
             ┌───────────┼───────────┐
             ▼           ▼           ▼
        Inventory     Payment    Notification
          Service      Service      Service
             │           │           │
             └───────────┼───────────┘
                         ▼
                 Order Completed
✨ Key Features
✅ RESTful Order Management API
✅ Create orders
✅ Retrieve all orders
✅ Retrieve an order by ID
✅ Delete orders
✅ MySQL database persistence
✅ Spring Data JPA
✅ Apache Kafka event-driven communication
✅ Asynchronous order processing
✅ Inventory event consumer
✅ Payment event consumer
✅ Notification event consumer
✅ Request validation
✅ Global exception handling
✅ HTTP 400 validation responses
✅ HTTP 404 handling for missing orders
✅ Swagger/OpenAPI documentation
✅ Spring Boot Actuator health monitoring
✅ Docker support
✅ Aiven Kafka infrastructure
✅ Render cloud deployment
✅ Production environment configuration
✅ Environment-variable based credentials
✅ Clean layered backend architecture
✅ Java 21
✅ Maven build system
🛠️ Technology Stack
Technology	Purpose
☕ Java 21	Programming language
🌱 Spring Boot	Backend framework
🌐 Spring Web	REST API development
🗄️ Spring Data JPA	Database access
🐬 MySQL	Relational database
📨 Apache Kafka	Event streaming and asynchronous communication
☁️ Aiven	Managed Kafka infrastructure
📖 Swagger / OpenAPI	Interactive API documentation
❤️ Spring Boot Actuator	Health monitoring
🐳 Docker	Containerization
☁️ Render	Cloud deployment
📦 Maven	Build and dependency management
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
│   │       ├── application.properties
│   │       └── application-docker.properties
│   │
│   └── test/
│
├── Dockerfile
├── docker-compose.yml
├── pom.xml
├── mvnw
├── mvnw.cmd
├── .gitignore
└── README.md

📡 REST API
🌐 Production Base URL
https://event-driven-order-processing-system-0aqo.onrender.com

1️⃣ Create Order
POST
/api/orders
Full Production URL
https://event-driven-order-processing-system-0aqo.onrender.com/api/orders
Example Request
{
  "customerName": "Test User",
  "productName": "Keyboard",
  "quantity": 1,
  "totalAmount": 2500
}
Example Response
{
  "id": 5,
  "customerName": "Test User",
  "productName": "Keyboard",
  "quantity": 1,
  "totalAmount": 2500,
  "status": "COMPLETED",
  "createdAt": "2026-08-19T10:27:29.070481342"
}

2️⃣ Get All Orders
GET
/api/orders
Full Production URL
https://event-driven-order-processing-system-0aqo.onrender.com/api/orders

Returns the orders stored by the application.

3️⃣ Get Order by ID
GET
/api/orders/{id}
Example
/api/orders/5
Full Production URL
https://event-driven-order-processing-system-0aqo.onrender.com/api/orders/5

4️⃣ Delete Order
DELETE
/api/orders/{id}
Example
/api/orders/5
Full Production URL
https://event-driven-order-processing-system-0aqo.onrender.com/api/orders/5

📖 Swagger / OpenAPI

The project provides interactive API documentation through Swagger UI.

Live Swagger

https://event-driven-order-processing-system-0aqo.onrender.com/swagger-ui/index.html

Swagger can be used to:

Create orders
Retrieve orders
Retrieve orders by ID
Delete orders
Test request validation
View request/response schemas
Test the deployed REST API

📨 Kafka Event Architecture

When an order is created, the application publishes an:

OrderCreatedEvent

The event contains information such as:

Order ID
Customer Name
Product Name
Quantity
Total Amount

The event is published to Apache Kafka.

Kafka consumers independently process the event:

                    OrderCreatedEvent
                           │
             ┌─────────────┼─────────────┐
             ▼             ▼             ▼
        Inventory       Payment      Notification
         Consumer       Consumer        Consumer
             │             │             │
             └─────────────┼─────────────┘
                           ▼
                    Order Completed

☁️ Production Deployment

The application is deployed publicly using Render.

Render

Render provides the cloud hosting environment where the Spring Boot application is running.

Live application:

https://event-driven-order-processing-system-0aqo.onrender.com

📨 Aiven Kafka

The production deployment uses Aiven to provide managed Apache Kafka infrastructure.

Kafka is responsible for asynchronous event communication between the processing components.

Spring Boot Application
          │
          │ SASL/SSL
          ▼
     Aiven Kafka
          │
    ┌─────┼─────┐
    ▼     ▼     ▼
Inventory Payment Notification

Aiven credentials and connection information are stored securely using environment variables and are not committed to the repository.

🗄️ Database

The application uses:

MySQL

with:

Spring Data JPA

Orders contain fields such as:

id
customerName
productName
quantity
totalAmount
status
createdAt

🧪 Request Validation

The application validates incoming order requests using Jakarta Validation.

Example Invalid Request
{
  "customerName": "",
  "productName": "",
  "quantity": 0,
  "totalAmount": -100
}

The API returns:

HTTP 400 BAD REQUEST

with validation information such as:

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

This prevents invalid order data from entering the system.

⚠️ Exception Handling

The application uses centralized exception handling through:

GlobalExceptionHandler

For example:

GET /api/orders/99999

returns:

HTTP 404 NOT FOUND

instead of exposing an internal server error.

Example response:

{
  "error": "Order not found with id: 99999"
}

❤️ Health Monitoring

Spring Boot Actuator is enabled for application monitoring.

Live Health Endpoint

https://event-driven-order-processing-system-0aqo.onrender.com/actuator/health

Example:

{
  "status": "UP"
}

The health endpoint helps verify that the deployed application is running correctly.

🐳 Docker

The project includes Docker support for containerized deployment.

Build the application
docker build -t event-driven-order-processing-system .
Run using Docker Compose
docker compose up -d
Check containers
docker ps
Stop containers
docker compose down

Docker is also used as part of the Render deployment configuration.

▶️ Run Locally
1. Clone the repository
git clone https://github.com/ojas590/event-driven-order-processing-system.git
cd event-driven-order-processing-system
2. Start infrastructure
docker compose up -d
3. Start Spring Boot

Using Maven:

mvn spring-boot:run

Or on Windows:

.\mvnw.cmd spring-boot:run
4. Open Swagger
http://localhost:8080/swagger-ui/index.html
5. Check application health
http://localhost:8080/actuator/health

🧪 Testing

The deployed application was manually tested using Swagger UI and REST API requests.

Tested functionality
✅ Create order
✅ Retrieve order
✅ Retrieve non-existent order
✅ Delete order
✅ Request validation
✅ HTTP 400 validation response
✅ HTTP 404 not-found response
✅ Kafka event publishing
✅ Inventory processing
✅ Payment processing
✅ Notification processing
✅ Successful end-to-end order completion
✅ Production deployment on Render
✅ Production Kafka communication through Aiven
✅ Application health endpoint
📊 Example End-to-End Processing

A successful order follows this sequence:

1. Order Created
       ↓
2. OrderCreated Event Published
       ↓
3. Inventory Service Processes Order
       ↓
4. Inventory Reserved
       ↓
5. Payment Service Processes Payment
       ↓
6. Payment Completed
       ↓
7. Notification Service Processes Event
       ↓
8. Order Completed Successfully

The processing can be observed in the application's Render logs.

Example:

Inventory Service: Processing order
Inventory reserved for order
Payment Service: Processing payment
Payment completed for order
Notification Service: Order payment completed
Order completed successfully

🧠 Architecture Principles
Separation of Concerns

The application separates responsibilities into different layers:

Controller
    ↓
Service
    ↓
Repository
    ↓
Database

Kafka communication is handled through dedicated producers and consumers.

Loose Coupling

Kafka allows processing components to react to events asynchronously instead of placing every operation directly inside the original HTTP request.

Asynchronous Processing

Order processing continues through Kafka consumers after the initial order request.

This allows inventory, payment, and notification processing to operate independently.

Centralized Error Handling

Validation errors and application exceptions are handled through a centralized exception-handling mechanism.

🎯 Learning Objectives

This project was built to gain practical experience with:

REST API development
Spring Boot architecture
Dependency Injection
Spring Data JPA
MySQL integration
Kafka producers and consumers
Event-driven architecture
Asynchronous processing
DTOs
Request validation
Global exception handling
Swagger/OpenAPI
Application monitoring
Docker
Cloud deployment
Managed Kafka infrastructure
Production configuration


🔮 Future Improvements

Possible future enhancements include:

🔐 JWT authentication and authorization
👤 User management
🛒 Product/catalog service
💳 Real payment gateway integration
📦 Dedicated inventory service
🔔 Email/SMS notification integration
🔁 Kafka retry and dead-letter topics
📊 Monitoring dashboard
🧪 Automated unit and integration testing
🔄 CI/CD pipeline
📈 Distributed tracing
☸️ Kubernetes deployment
👨‍💻 Author
Ojas Hiwarkar

Information Technology Engineering Student

Interests
Software Development
Backend Development
Java
Spring Boot
Distributed Systems
Event-Driven Architecture
Generative AI
GitHub

https://github.com/ojas590

⭐ Why This Project?

This project was created to demonstrate practical backend engineering skills by combining:

REST APIs
   +
Spring Boot
   +
MySQL
   +
Apache Kafka
   +
Asynchronous Processing
   +
Validation
   +
Exception Handling
   +
Docker
   +
Aiven
   +
Render

into a single deployable event-driven backend system.

The project demonstrates how an order can move through multiple asynchronous processing stages while maintaining a clean separation between responsibilities.


📄 License

This project is intended for educational, learning, and portfolio purposes.



### One correction I deliberately made


I **removed the old `PUT /api/orders/{id}/status` section** from the final README because your current Swagger testing screenshots show the deployed API with **POST, GET, GET-by-ID, and DELETE**, and I don't want your README advertising an endpoint you haven't verified in the deployed version.


Also, I used your **actual GitHub and Render URLs**, not placeholders.


The README now presents the project as what it actually is **today**: a Spring Boot backend deployed on Render, using Aiven-hosted Kafka, MySQL, REST APIs, Swagger, Docker, and asynchronous inventory/payment/notification processing.
