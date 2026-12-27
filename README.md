

This project was built by following the tutorial by **Yeshendra Dhaker**, Senior Lead Java Developer at IBM.

- 📺 Video: [Video Title](https://youtu.be/Cdx4DF9N8d8)
- 🎥 YouTube Channel: [@yeshendradhaker](https://www.youtube.com/@yeshendradhaker)

I have added my own changes and improvements on top of the original tutorial.
<div align="center">

# 🚖 Uber App

### A real-time ride-hailing backend built with Spring Boot microservices

*Request a ride, find the nearest driver in milliseconds, and track the trip from pickup to drop.*

<br>

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.x-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Kafka](https://img.shields.io/badge/Apache_Kafka-Event_Driven-231F20?style=for-the-badge&logo=apachekafka&logoColor=white)
![Redis](https://img.shields.io/badge/Redis-Geo_Search-DC382D?style=for-the-badge&logo=redis&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-Database-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Containers-2496ED?style=for-the-badge&logo=docker&logoColor=white)

</div>

---

## ✨ Highlights

- 📍 **Live driver tracking:** driver phones push their location every 3 seconds, stored in Redis using `GEOADD`
- ⚡ **Nearest-driver search:** Redis Geo queries return drivers within a radius in milliseconds
- 📨 **Event-driven matching:** services talk through Kafka topics, so they stay loosely coupled
- 🔗 **Service-to-service calls:** OpenFeign makes HTTP calls between services as simple as a method call
- 🔄 **Full ride lifecycle:** `REQUESTED → ACCEPTED → RIDE_STARTED → COMPLETED` (or `CANCELLED`)
- 💰 **Fare estimation:** base fare plus per-km rate, distance calculated with the Haversine formula

---

## 🏗️ Architecture

```mermaid
flowchart LR
    R([📱 Rider App]) -->|POST /rides| RS[🚗 Ride Service]
    D([📱 Driver App]) -->|location every 3s| LS[📍 Location Service]

    RS -->|ride.requested| K{{Kafka}}
    K -->|consume| MS[🎯 Matching Service]
    MS -->|Feign HTTP| LS
    LS -->|GEOSEARCH| RD[(Redis)]
    MS -->|ride.matched| K
    K -->|consume| RS

    RS --> DB[(MySQL)]
```

### How a ride gets matched

1. Rider requests a ride, and **Ride Service** saves it in MySQL with status `REQUESTED`
2. Ride Service publishes a `RideRequestedEvent` to the `ride.requested` topic
3. **Matching Service** consumes the event and asks **Location Service** for nearby drivers
4. Location Service runs a Redis Geo search and returns the closest drivers
5. Matching Service picks a driver and publishes the result to `ride.matched`
6. Ride Service consumes it, assigns the driver, and moves the ride to `ACCEPTED`

---

## 🧩 Services

| Service | Responsibility | Tech |
|---|---|---|
| 🚗 **ride-service** | Create, start, complete and cancel rides. Ride history | Spring Web, JPA, MySQL, Kafka producer/consumer |
| 📍 **location-service** | Store driver locations and find nearby drivers | Spring Web, Redis (Geo) |
| 🎯 **matching-service** | Match a ride request with the best nearby driver | Kafka, OpenFeign |

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot, Spring Data JPA, Spring Validation |
| Messaging | Apache Kafka |
| Cache / Geo | Redis (`GEOADD`, `GEOSEARCH`) |
| Database | MySQL |
| Inter-service calls | Spring Cloud OpenFeign |
| Boilerplate | Lombok |
| Containers | Docker |
| Build | Maven |

---

## 📡 Kafka Topics

| Topic | Producer | Consumer | Purpose |
|---|---|---|---|
| `ride.requested` | Ride Service | Matching Service | A rider asked for a ride |
| `ride.matched` | Matching Service | Ride Service | A driver was found for the ride |

---

## 🚦 Ride Lifecycle

```mermaid
stateDiagram-v2
    [*] --> REQUESTED
    REQUESTED --> ACCEPTED: driver matched
    ACCEPTED --> RIDE_STARTED: driver starts trip
    RIDE_STARTED --> COMPLETED: trip ends
    REQUESTED --> CANCELLED
    ACCEPTED --> CANCELLED
    COMPLETED --> [*]
    CANCELLED --> [*]
```

---

## 🔌 API Overview

> Adjust paths if yours differ.

### Ride Service

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/v1/rides` | Request a new ride |
| `GET` | `/api/v1/rides/{rideId}` | Get ride details |
| `GET` | `/api/v1/rides/rider/{riderId}` | Ride history (latest first) |
| `PUT` | `/api/v1/rides/{rideId}/start` | Start the ride |
| `PUT` | `/api/v1/rides/{rideId}/complete` | Complete the ride |
| `PUT` | `/api/v1/rides/{rideId}/cancel` | Cancel the ride |

### Location Service

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/v1/locations/drivers/{driverId}` | Update driver location |
| `GET` | `/api/v1/locations/drivers/nearby?latitude=&longitude=&radius=` | Find nearby drivers |

### Example request

```http
POST /api/v1/rides
Content-Type: application/json

{
  "riderId": "rider-101",
  "pickupLatitude": 12.9716,
  "pickupLongitude": 77.5946,
  "pickupAddress": "MG Road, Bengaluru",
  "dropLatitude": 12.9352,
  "dropLongitude": 77.6245,
  "dropAddress": "Koramangala, Bengaluru"
}
```

---

## 🚀 Getting Started

### Prerequisites

- ☕ JDK 21
- 🐳 Docker Desktop
- 📦 Maven (or use the included `mvnw`)
- 🗄️ MySQL

### 1. Clone the repo

```bash
git clone https://github.com/Pranjal9182/Uber_App.git
cd Uber_App
```

### 2. Start Redis and Kafka with Docker

```bash
docker run -d --name redis --restart unless-stopped -p 6379:6379 redis

docker run -d --name kafka --restart unless-stopped -p 9092:9092 apache/kafka:latest
```

Verify both are running:

```bash
docker ps
```

### 3. Create the database

```sql
CREATE DATABASE ride_db;
```

### 4. Configure each service

Set these in each service's `src/main/resources/application.properties`. Give every service a **different port**.

```properties
# ride-service
server.port=8081
spring.datasource.url=jdbc:mysql://localhost:3306/ride_db
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
spring.kafka.bootstrap-servers=localhost:9092
```

```properties
# location-service
server.port=8082
spring.data.redis.host=localhost
spring.data.redis.port=6379
```

```properties
# matching-service
server.port=8083
spring.kafka.bootstrap-servers=localhost:9092
location.service.url=http://localhost:8082
```

> 🔐 Never commit passwords or secrets. Use environment variables.

### 5. Run the services

Open three terminals, one per service:

```bash
cd location-service && ./mvnw spring-boot:run
cd matching-service && ./mvnw spring-boot:run
cd ride-service     && ./mvnw spring-boot:run
```

On Windows PowerShell use `.\mvnw.cmd spring-boot:run`.

---

## 🧪 Quick Redis Geo check

```bash
docker exec -it redis redis-cli
```

```text
GEOADD drivers:locations 77.5946 12.9760 "driver:1"
GEOPOS drivers:locations "driver:1"
GEOSEARCH drivers:locations FROMLONLAT 77.5946 12.9760 BYRADIUS 5 km ASC
```

---

## 📁 Project Structure

```text
Uber_App/
├── location-service/    # Driver locations (Redis Geo)
├── matching-service/    # Ride ↔ driver matching (Kafka + Feign)
├── ride-service/        # Ride lifecycle (MySQL + Kafka)
└── README.md
```

---

## 🗺️ Roadmap

- [ ] API Gateway and service discovery
- [ ] Outbox pattern for reliable DB + Kafka writes
- [ ] Custom exceptions with proper 404 / 409 responses
- [ ] Surge pricing and real road distance
- [ ] JWT authentication for riders and drivers
- [ ] Docker Compose to start everything with one command
- [ ] Unit and integration tests

---

## 🤝 Contributing

Pull requests are welcome. For major changes, open an issue first to discuss what you would like to change.

---

<div align="center">

### 👨‍💻 Author

**Pranjal**

[![GitHub](https://img.shields.io/badge/GitHub-Pranjal9182-181717?style=for-the-badge&logo=github)](https://github.com/Pranjal9182)

⭐ If you found this project useful, give it a star!

</div>
