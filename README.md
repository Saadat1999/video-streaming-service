# 🎬 StreamFlow

Scalable video streaming platform built with Spring Boot microservices, REST APIs, Eureka service registry, and API Gateway with load balancing.

---

## 🧱 Architecture

This project follows a microservices architecture where each service is independently deployable and communicates over REST.

---

## ⚙️ Tech Stack

| Layer              | Technology                        |
|--------------------|-----------------------------------|
| Framework          | Spring Boot                       |
| Service Discovery  | Netflix Eureka                    |
| API Gateway        | Spring Cloud Gateway              |
| Load Balancing     | Spring Cloud LoadBalancer         |
| Database           | H2 Database                       |
| Communication      | REST API                          |

---

## 🚀 Getting Started

### Prerequisites
- Java 21+
- Gradle

### Run the services

Start them in this order:

```bash
# 1. Eureka Server
cd service-registry
./gradlew bootRun

# 2. Video services
cd video-catalog
./gradlew bootRun

# 3. Video-stream services
cd streaming-service
./gradlew bootRun

# 4. API Gateway (last)
cd api-gateway
./gradlew bootRun
```

Once everything is up, the Eureka dashboard is available at:
```
http://localhost:8761
```

---

## 📡 API Endpoints

| Method | Endpoint              | Description          |
|--------|-----------------------|----------------------|
| GET    | `/video/{videoPath}`  | Stream a video file  |
| GET    | `/videos/video/all`   | List all videos      |

> All requests go through the API Gateway.

---

## 📂 Project Structure

```
├── service-registry/    # Eureka service registry
├── api-gateway/         # Gateway + load balancer
├── streaming-service/   # Video streaming logic
└── video-catalog/       # Video metadata & catalog
```

---

## 📌 Features

- ✅ Video streaming with HTTP Range request support
- ✅ Service discovery via Eureka
- ✅ Centralized routing through API Gateway
- ✅ Client-side load balancing
- ✅ Clean separation of concerns across services
