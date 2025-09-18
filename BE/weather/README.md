# 🌤️ Weather Forecast API

A Spring Boot application that retrieves the **current weather** and a **7-day forecast** for a given zipcode.  

## ✨ Features

- Get **current temperature, daily max/min, and extended forecast** by zipcode.
- **15-minute caching** per zipcode to reduce external API usage.  
- Returns an **`X-Cache: HIT/MISS`** header to indicate whether data came from cache.  
- **Custom exceptions** and structured error responses for better client experience.
- Integrated **Swagger UI** for interactive API documentation.

---

## ⚙️ Tech Stack

- **Java 17**  
- **Spring Boot 3**  
- **Caffeine Cache** (in-memory TTL cache)
- **Springdoc OpenAPI (Swagger UI)**

---

## 📦 Setup

### Prerequisites
- Java 17+  
- Maven or Gradle  
- Internet connection (calls external APIs)  

### Run Locally

Inside project folder run:

```bash
./mvnw spring-boot:run
```

## 📘 Swagger UI

Swagger UI is available at:

```bash
http://localhost:8080/swagger-ui.html
```

---

## 🔗 API Endpoints

### Get weather by zipcode
```
GET /api/weather/{zipcode}
```

#### Example
```
GET /api/weather/60653
```

#### Response (200 OK)
```json
{
  "currentTemp": 24.1,
  "todayMax": 27.5,
  "todayMin": 18.3,
  "forecast": [
    { "date": "2025-09-18", "maxTemp": 27.5, "minTemp": 18.3 },
    { "date": "2025-09-19", "maxTemp": 26.1, "minTemp": 17.8 }
  ]
}
```

#### Headers
```
X-Cache: HIT   # served from cache
X-Cache: MISS  # fresh call to external APIs
```
---

## 🚀 Future Improvements

- Add **Redis cache** for distributed deployments.  
- **rate limiter** could be applied to further limit outgoing requests (e.g., max 5 requests/sec).  
- Add **unit tests/integration tests**

