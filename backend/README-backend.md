# SIAM-CH Backend

Backend de SIAM-CH construido con **Spring Boot 3 + Java 17 + Maven**, organizado con arquitectura **Hexagonal/Clean**.

## Objetivo del backend

- Registrar estaciones de monitoreo.
- Ingerir lecturas de calidad hídrica.
- Detectar anomalías según estrategia.
- Generar alertas y gestionar su ciclo de vida (`NEW -> ACKED -> RESOLVED`).
- Exponer resumen operativo para dashboard.

---

## Arquitectura (hexagonal)

### `domain/`
Reglas puras del negocio, sin dependencia de Spring.
- Modelos: `Station`, `WaterReading`, `Alert`, `ThresholdProfile`.
- Reglas: transiciones de estado de alerta, modelos de detección.

### `application/`
Casos de uso y coordinación.
- Servicios de aplicación.
- `CommandBus` + handlers.
- `AlertEventPublisher` (observer).
- `WaterMonitoringFacade` (orquestación del flujo principal).

### `ports/`
Contratos de entrada/salida del núcleo.
- `ports/in`: casos de uso para controladores.
- `ports/out`: repositorios y proveedores externos requeridos por aplicación.

### `adapters/`
Implementaciones concretas conectadas al mundo externo.
- `inbound/web`: controllers y DTOs.
- `outbound/persistence`: adaptadores JPA.
- `outbound/notifier`: notificaciones fake/log para eventos.

### `infrastructure/`
Configuración técnica transversal.
- CORS.
- Registro de estrategias.
- Manejo global de errores.

---

## Patrones de diseño aplicados

### Comportamiento
- **Strategy**: `domain/patterns/strategy`.
- **Observer**: `application/patterns/behavioral/observer`.
- **Command**: `application/patterns/behavioral/command`.

### Creacionales
- **Builder**: `domain/patterns/creational/AlertBuilder`.
- **Factory Method**: `application/patterns/creational/StrategyFactory`, `adapters/outbound/notifier/factory/NotifierFactory`.

### Estructurales
- **Facade**: `application/patterns/structural/WaterMonitoringFacade`.
- **Adapter**: `adapters/inbound/web/adapter/GatewayReadingPayloadAdapter`.

---

## Flujo principal (ingesta)

1. `POST /api/readings` recibe payload validado.
2. Controller crea `IngestReadingCommand`.
3. `CommandBus` lo despacha a `IngestReadingCommandHandler`.
4. Handler delega a `WaterMonitoringFacade`.
5. Facade valida estación, guarda lectura y ejecuta estrategia.
6. Si hay anomalía, construye y guarda `Alert`.
7. Se publica `AlertCreatedEvent`.
8. Observers notifican por log/email fake/webhook fake.

---

## API REST

### Stations
- `POST /api/stations`
- `GET /api/stations`
- `GET /api/stations/{id}`
- `PUT /api/stations/{id}`
- `DELETE /api/stations/{id}`

### Readings
- `POST /api/readings`
- `POST /api/readings/gateway`
- `GET /api/readings?stationId=...&from=...&to=...`

### Alerts
- `GET /api/alerts?stationId=...`
- `PATCH /api/alerts/{id}/ack`
- `PATCH /api/alerts/{id}/resolve`

### Dashboard
- `GET /api/dashboard/summary`

---

## Validaciones y errores

- Validación de payload con Jakarta Validation en DTOs (`@NotNull`, `@NotBlank`).
- Errores centralizados con `ProblemDetail` en:
  - `infrastructure/error/ApiErrorHandler.java`

---

## Persistencia

- Runtime: PostgreSQL.
- Tests: H2 en memoria.
- Mapeo dominio/JPA vía mappers y adapters de persistencia.

---

## Tests

### Unitarios
- Estrategias de detección.
- Command handlers.
- Observer publisher.
- Adapter de payload gateway.

### Integración
- Flujo de endpoints principales con `SpringBootTest` y `MockMvc`.

Comandos:
```bash
mvn test
mvn spring-boot:run
```

---

## Estructura rápida de carpetas

```text
src/main/java/com/siamch
├── domain
├── application
├── ports
├── adapters
└── infrastructure
```
