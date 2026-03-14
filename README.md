# Enterprise Java Infrastructure Project

## 1. Project Overview
This project is an enterprise-grade Java infrastructure based on Spring Boot 3.3.x and Spring Cloud 2023.x. It features microservices for authentication, file management, and a unified gateway.

## 2. Core Modules
- `common`: Common utilities, constants, and unified response objects (`R<T>`).
- `infrastructure`: Core infrastructure components including Redis, Redisson, MyBatis-Plus, and Sentinel.
- `api`: External Feign clients and DTOs.
- `service`:
  - `auth-service`: RBAC-based authentication and authorization using Spring Security and JWT.
  - `file-service`: File upload system with pre-signed URL and callback mechanism (supporting MinIO/OSS).
- `gateway`: Unified entry point with dynamic routing and Sentinel integration.
- `admin`: Management service.

## 3. Key Features
- **Security**: JWT-based auth with access/refresh token mechanism.
- **File Upload**: Path and IP separation, pre-signed URL upload flow, MD5 deduplication.
- **Data Permission**: Custom MyBatis-Plus interceptor for automated SQL filtering.
- **Observability**: TraceId injection via MDC, Micrometer integration.
- **Reliability**: Sentinel rate limiting and circuit breaking.

## 4. Quick Start
### Prerequisites
- Java 17+
- Maven 3.8+
- Docker & Docker Compose
- Make (optional)

### One-Click Startup
```bash
# Start infrastructure components and build project
make up

# Build project only
make build

# Run tests
make test

# Stop and clean up
make clean
```

### Access Points
- **Gateway**: `http://localhost:8080`
- **Nacos Console**: `http://localhost:8848/nacos`
- **MinIO Console**: `http://localhost:9001`

## 5. Implementation Status
- [x] Project Skeleton (Maven Multi-module)
- [x] Common Module (Unified Exception, R<T>)
- [x] Infrastructure Module (Redis, MyBatis-Plus, Redisson)
- [x] Auth-Service (RBAC, JWT, Spring Security)
- [x] File-Service (MinIO Template, Pre-signed URL)
- [x] Gateway (Dynamic Routing, Auth Filter)
- [x] Data Permission Interceptor
- [x] Docker Compose & SQL Scripts
