# Microservices Architecture - SE4010 Lab

A complete microservices system built with Spring Boot and Docker. This project demonstrates how to build independent services that communicate through an API Gateway.

## 🏗️ System Architecture

```
Client (Postman / Browser)
         ↓ HTTP Requests
    ┌────────────────┐
    │  API Gateway   │ Port 8080
    │  /items        │
    │  /orders       │
    │  /payments     │
    └────┬────┬──────┘
         ↓    ↓    ↓
    ┌─────┐ ┌─────┐ ┌──────────┐
    │Item │ │Order│ │ Payment  │
    │:8081│ │:8082│ │  :8083   │
    └─────┘ └─────┘ └──────────┘
```

## 📦 Services

### 1. Item Service (Port 8081)

- **Purpose**: Manage items/products
- **Endpoints**:
  - `GET /items` - Get all items
  - `POST /items` - Create a new item
  - `GET /items/{id}` - Get item by ID

### 2. Order Service (Port 8082)

- **Purpose**: Manage orders
- **Endpoints**:
  - `GET /orders` - Get all orders
  - `POST /orders` - Place a new order
  - `GET /orders/{id}` - Get order by ID

### 3. Payment Service (Port 8083)

- **Purpose**: Process payments
- **Endpoints**:
  - `GET /payments` - Get all payments
  - `POST /payments/process` - Process a payment
  - `GET /payments/{id}` - Get payment status

### 4. API Gateway (Port 8080)

- **Purpose**: Single entry point for all requests
- **Technology**: Spring Cloud Gateway
- **Routes**:
  - `/items/**` → Item Service (8081)
  - `/orders/**` → Order Service (8082)
  - `/payments/**` → Payment Service (8083)

## 🚀 Running the System

### Prerequisites

- Docker & Docker Compose
- Java 21 (for local development)
- Maven

### Option 1: Docker Compose (Recommended)

```bash
# Build all services and run with Docker Compose
docker-compose build
docker-compose up

# Or run in detached mode
docker-compose up -d

# View logs
docker-compose logs -f

# Stop all services
docker-compose down
```

### Option 2: Local Development

Terminal 1 - Item Service:

```bash
cd item-service
mvn spring-boot:run  # Runs on port 8081
```

Terminal 2 - Order Service:

```bash
cd order-service
mvn spring-boot:run  # Runs on port 8082
```

Terminal 3 - Payment Service:

```bash
cd payment-service
mvn spring-boot:run  # Runs on port 8083
```

Terminal 4 - API Gateway:

```bash
cd api-gateway
mvn spring-boot:run  # Runs on port 8080
```

## 📝 API Testing Examples

### Test through API Gateway (Recommended)

**Get all items:**

```bash
curl http://localhost:8080/items
```

**Create a new item:**

```bash
curl -X POST http://localhost:8080/items \
  -H "Content-Type: application/json" \
  -d '{"name":"Headphones"}'
```

**Get item by ID:**

```bash
curl http://localhost:8080/items/1
```

**Place an order:**

```bash
curl -X POST http://localhost:8080/orders \
  -H "Content-Type: application/json" \
  -d '{"item":"Laptop","quantity":2,"customerId":"C001"}'
```

**Process a payment:**

```bash
curl -X POST http://localhost:8080/payments/process \
  -H "Content-Type: application/json" \
  -d '{"orderId":1,"amount":1299.99,"method":"CARD"}'
```

### Test individual services (for debugging)

Item Service: `http://localhost:8081/items`
Order Service: `http://localhost:8082/orders`
Payment Service: `http://localhost:8083/payments`

## 🔧 Technical Stack

| Component     | Technology           | Version  |
| ------------- | -------------------- | -------- |
| Runtime       | Java                 | 21       |
| Framework     | Spring Boot          | 4.0.3    |
| API Gateway   | Spring Cloud Gateway | 2023.0.0 |
| Container     | Docker               | Latest   |
| Orchestration | Docker Compose       | 3.8      |
| Build Tool    | Maven                | 3.9+     |

## 📁 Project Structure

```
Springboot-Microservices/
├── api-gateway/
│   ├── src/main/
│   ├── pom.xml
│   └── Dockerfile
├── item-service/
│   ├── src/main/
│   │   ├── java/com/example/itemservice/
│   │   │   ├── ItemServiceApplication.java
│   │   │   ├── Item.java (Model)
│   │   │   └── ItemController.java (REST)
│   │   └── resources/application.properties
│   ├── pom.xml
│   └── Dockerfile
├── order-service/
│   ├── src/main/
│   │   ├── java/com/example/orderservice/
│   │   │   ├── OrderServiceApplication.java
│   │   │   ├── Order.java (Model)
│   │   │   └── OrderController.java (REST)
│   │   └── resources/application.properties
│   ├── pom.xml
│   └── Dockerfile
├── payment-service/
│   ├── src/main/
│   │   ├── java/com/example/paymentservice/
│   │   │   ├── PaymentServiceApplication.java
│   │   │   ├── Payment.java (Model)
│   │   │   └── PaymentController.java (REST)
│   │   └── resources/application.properties
│   ├── pom.xml
│   └── Dockerfile
├── docker-compose.yml
└── README.md
```

## ✨ Key Features

✅ **Microservices Architecture** - Independent, loosely coupled services
✅ **API Gateway Pattern** - Single entry point for all requests
✅ **Spring Cloud Gateway** - Professional-grade request routing
✅ **Docker & Docker Compose** - Containerization and orchestration
✅ **REST APIs** - Standard HTTP endpoints
✅ **In-Memory Data Storage** - Simple, persistent for demo purposes
✅ **Clean Code** - Minimal, focused implementation
✅ **Proper SE Principles** - Single Responsibility, DRY, KISS

## 🔍 Service Communication

Services **do NOT** call each other directly. All communication flows through the **API Gateway**:

```
Service A → API Gateway → Service B
```

This ensures:

- Loose coupling
- Centralized routing and monitoring
- Easy service discovery
- Single point of configuration

## 🐳 Docker Commands

```bash
# View running containers
docker ps

# View logs for a specific service
docker-compose logs item-service
docker-compose logs api-gateway

# Rebuild a specific service
docker-compose build item-service

# Remove all containers and images
docker-compose down -v
```

## 📊 Testing with Postman

1. Create a new Collection: "Microservices Lab"
2. Add requests for each endpoint listed in the API Examples section
3. Use `http://localhost:8080` as the base URL (API Gateway)
4. Test each endpoint through the gateway

## 🎯 Minimum Requirements Met

✅ All 4 services running on specified ports (8080-8083)
✅ API Gateway routing to all microservices
✅ All required REST endpoints implemented
✅ Dockerized applications ready for deployment
✅ docker-compose.yml for easy orchestration
✅ In-memory data storage for items, orders, and payments
✅ Proper error handling (404 for not found)
✅ Clean, minimal code without over-engineering

## 📚 Learning Outcomes

This project demonstrates:

- Microservices architecture and design patterns
- Spring Boot application development
- Spring Cloud Gateway for API routing
- Docker containerization
- Docker Compose orchestration
- RESTful API design
- Cross-service communication patterns
- Containerized application deployment

## 🔗 References

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Cloud Gateway](https://spring.io/projects/spring-cloud-gateway)
- [Docker Documentation](https://docs.docker.com/)
- [SE4010 Lab Requirements](./Microservices_Lab_2026.pdf)

---

**Built for**: SE4010 - Current Trends in Software Engineering | SLIIT 2026
