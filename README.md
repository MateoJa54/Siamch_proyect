# SIAM-CH (Sistema Inteligente de Alerta y Monitoreo de Calidad Hídrica)

Monorepo con:
- `backend/`: Spring Boot 3, Java 17, Maven, arquitectura hexagonal.
- `frontend/`: React + Vite + TypeScript + Tailwind + react-query + recharts + zod.

## 1) Requisitos Ubuntu
```bash
sudo apt update
sudo apt install -y openjdk-17-jdk maven nodejs npm docker.io docker-compose-plugin make
sudo usermod -aG docker $USER
# cierra sesión y vuelve a entrar para usar docker sin sudo
```

Guía para Windows:
- `README-windows.md`

## 2) Levantar entorno completo (copy/paste)
```bash
cd siamch
make db-up
cd backend && mvn spring-boot:run
# en otra terminal
cd siamch/frontend && npm i && npm run dev
```

Atajos:
```bash
cd siamch
make dev
```

## 3) Endpoints
### Stations
```bash
curl -X POST http://localhost:8080/api/stations \
  -H "Content-Type: application/json" \
  -d '{"name":"Estacion Central","location":"Rio Mapocho","strategyKey":"THRESHOLD"}'

curl http://localhost:8080/api/stations
```

### Readings
```bash
curl -X POST http://localhost:8080/api/readings \
  -H "Content-Type: application/json" \
  -d '{
    "stationId":"<UUID_STATION>",
    "timestamp":"2026-02-12T12:00:00Z",
    "ph":9.1,
    "temperature":24.0,
    "turbidity":1.1,
    "dissolvedOxygen":6.0,
    "conductivity":210,
    "tds":170,
    "freeChlorine":0.4
  }'

curl "http://localhost:8080/api/readings?stationId=<UUID_STATION>&from=2026-02-11T00:00:00Z&to=2026-02-13T00:00:00Z"
```

### Alerts y Dashboard
```bash
curl "http://localhost:8080/api/alerts?stationId=<UUID_STATION>"
curl -X PATCH http://localhost:8080/api/alerts/<UUID_ALERT>/ack
curl -X PATCH http://localhost:8080/api/alerts/<UUID_ALERT>/resolve
curl http://localhost:8080/api/dashboard/summary
```

## 4) Tests
```bash
cd backend && mvn test
cd ../frontend && npm test
```

## 5) Arquitectura
### Backend (Hexagonal/Clean)
- `domain`: entidades (Station, WaterReading, Alert, ThresholdProfile) y reglas puras.
- `application`: servicios de casos de uso, command handlers, observer publisher y facade.
- `ports`: interfaces de entrada/salida.
- `adapters`: controllers web, persistencia JPA, notifiers fake.
- `infrastructure`: configuración de strategies, CORS, manejo de errores con Problem Details.

### Frontend (modular)
- `src/app`: providers, layout, routing.
- `src/features`: dashboard, stations, station detail, alerts.
- `src/shared`: API client, UI base, hooks, utilidades.

## 6) Patrones
| Patrón | Tipo | Paquete | Caso de uso | Clases clave |
|---|---|---|---|---|
| Strategy | Comportamiento | `backend/src/main/java/com/siamch/domain/patterns/strategy` | Detectar anomalías según algoritmo configurable por estación/config | `AnomalyDetectionStrategy`, `ThresholdStrategy`, `ZScoreStrategy`, `MockPredictionStrategy`, `StrategyFactory` |
| Observer | Comportamiento | `backend/src/main/java/com/siamch/application/patterns/behavioral/observer` | Publicar `AlertCreatedEvent` y notificar por múltiples canales desacoplados | `AlertEventPublisher`, `AlertObserver`, `LogNotifier`, `EmailNotifierFake`, `WebhookNotifierFake` |
| Command | Comportamiento | `backend/src/main/java/com/siamch/application/patterns/behavioral/command` | Controllers envían comandos, handlers ejecutan acciones de ingesta y transición de alertas | `CommandBus`, `SimpleCommandBus`, `IngestReadingCommand`, `AcknowledgeAlertCommand`, `ResolveAlertCommand` |
| Builder | Creacional | `backend/src/main/java/com/siamch/domain/patterns/creational` | Construcción consistente de Alert con severidad/mensaje/tipo | `AlertBuilder` |
| Factory Method | Creacional | `backend/src/main/java/com/siamch/application/patterns/creational` y `adapters/outbound/notifier/factory` | Selección/creación de estrategia y notificador según canal | `StrategyFactory`, `NotifierFactory` |
| Facade | Estructural | `backend/src/main/java/com/siamch/application/patterns/structural` | Orquestar pipeline validar->persistir->detectar->alertar | `WaterMonitoringFacade` |
| Adapter | Estructural | `backend/src/main/java/com/siamch/adapters/inbound/web/adapter` | Adaptar payload gateway/MQTT-like al comando de ingesta | `GatewayReadingPayloadAdapter` |

Diagramas PlantUML en `docs/`:
- `docs/strategy.puml`
- `docs/observer.puml`
- `docs/command.puml`
- `docs/creational.puml`
- `docs/facade_adapter.puml`

Explicación simple de tipos de patrones (creacional, estructural, comportamiento):
- `docs/README-patrones.md`

## 7) UI entregada
- Modo claro/oscuro.
- Sidebar responsiva, cards KPI, gráficas `recharts`, filtros y toasts.
- Formularios con validación `zod`.
- Consumo real de API (sin hardcode de datos funcionales).
