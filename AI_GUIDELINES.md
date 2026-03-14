# AI Development Guidelines

This project is designed to be AI-Native. Follow these rules to ensure consistency and high-quality code generation.

## 1. Project Structure
- **Modular Monolith**: Use `com.example.<module>` for domain isolation.
- **Microservices**: Only split if high scalability or independent deployment is required.

## 2. Layering Convention (Strict)
1. **Controller**: Handles HTTP requests. MUST extend `BaseController`.
2. **Service**: Business logic. MUST extend `BaseService`.
3. **Manager**: Optional. Coordinates multiple services or external APIs.
4. **Mapper**: MyBatis-Plus interface. MUST extend `BaseMapper`.
5. **Entity**: Persistent data. MUST extend `BaseEntity`.

## 3. API & DTO Guidelines
- Use **Lombok** `@Data` and `@Builder` for all DTOs and Entities.
- All response objects MUST use `R<T>`.
- Use **MapStruct** for Entity <-> DTO conversion.
- All public endpoints MUST have `@Operation` annotations (Swagger/OpenAPI).

## 4. Error Handling
- Never throw raw `RuntimeException`.
- Use `BizException` for business errors and `SysException` for infrastructure failures.
- Error codes must be defined in `ResultCode`.

## 5. Persistence & Data Boundary
- Use **MyBatis-Plus** for CRUD, but **NEVER** expose `QueryWrapper` or `LambdaQuery` to the Controller.
- **DTO Isolation**: 
  - `Controller` handles `VO` (View Object) and `DTO` (Data Transfer Object).
  - `Service` handles the conversion between `Entity` and `DTO/VO`.
  - `Entity` MUST NOT be returned directly by the Controller.
- Use **MapStruct** for all conversions to keep Service logic clean.

## 6. Concurrency
- Use **Java 21 Virtual Threads**.
- Avoid complex `CompletableFuture` chains unless necessary.
- Enable virtual threads in `application.yml` via `spring.threads.virtual.enabled: true`.

## 7. Observability (Logging & Metrics)
- **TraceId**: All logs MUST include the MDC `%X{traceId}`. The `TraceIdFilter` automatically injects this for HTTP requests.
- **Logging**: Use `@Slf4j`. 
  - `log.info` for business milestones.
  - `log.error` MUST include the exception object (`log.error("Failed", e)`).
  - **NEVER** use `System.out.println` or `e.printStackTrace()`.
- **Metrics**: Use Micrometer `@Timed` or `MeterRegistry` for custom business metrics (e.g., order creation count). DO NOT build custom monitoring endpoints.

## 8. Quality & Security (CI/CD Guardrails)
- All generated code MUST pass `mvn checkstyle:check pmd:check`.
- **AI Constraints**:
  - Do not generate methods longer than 150 lines.
  - Do not use wildcard imports (`import java.util.*`).
  - Do not swallow exceptions (empty catch blocks).
  - Always preserve the stack trace when wrapping exceptions.

## 9. AI Context
When creating a new module:
1. Define the **Entity** extending `BaseEntity`.
2. Create the **Mapper** extending `BaseMapper`.
3. Create the **Service** interface and implementation extending `BaseService`.
4. Create the **Controller** extending `BaseController`.
5. AI should automatically infer standard CRUD based on the `BaseController` inheritance.
