# Patrones de Diseño en SIAM-CH (explicación simple)

Este documento explica, de forma directa, los 3 tipos de patrones (creacionales, estructurales y de comportamiento) y cómo se usan en el proyecto SIAM-CH.

## 1) Patrones creacionales

### Qué son
Son patrones que ayudan a **crear objetos de forma ordenada y mantenible**, evitando que la lógica de creación quede dispersa o repetida.

### Por qué sirven
- Evitan `new` en muchos lugares sin control.
- Centralizan reglas de construcción.
- Hacen más fácil cambiar la forma de crear objetos en el futuro.

### Aplicación en SIAM-CH

#### a) `AlertBuilder` (Builder)
- Archivo: `backend/src/main/java/com/siamch/domain/patterns/creational/AlertBuilder.java`
- Uso: construir una alerta válida y consistente (con estación, severidad, tipo y lectura causante).
- Impacto: garantiza que toda alerta tenga estructura coherente y evita duplicación de armado de mensajes.

#### b) `StrategyFactory` y `NotifierFactory` (Factory Method)
- Archivos:
  - `backend/src/main/java/com/siamch/application/patterns/creational/StrategyFactory.java`
  - `backend/src/main/java/com/siamch/adapters/outbound/notifier/factory/NotifierFactory.java`
- Uso: elegir estrategia de detección y notificador por canal.
- Impacto: agregar nuevas estrategias o canales sin tocar controladores ni lógica principal.

---

## 2) Patrones estructurales

### Qué son
Son patrones que ayudan a **organizar la relación entre clases/componentes** para que el sistema quede desacoplado y fácil de extender.

### Por qué sirven
- Reducen acoplamiento entre módulos.
- Permiten integrar sistemas externos sin romper el dominio.
- Definen puntos claros de orquestación.

### Aplicación en SIAM-CH

#### a) `WaterMonitoringFacade` (Facade)
- Archivo: `backend/src/main/java/com/siamch/application/patterns/structural/WaterMonitoringFacade.java`
- Uso: concentrar pipeline de ingesta (`validar -> persistir -> detectar -> generar alerta -> publicar evento`).
- Impacto: el flujo crítico del negocio está en un solo punto y no disperso en controllers/services.

#### b) `GatewayReadingPayloadAdapter` (Adapter)
- Archivo: `backend/src/main/java/com/siamch/adapters/inbound/web/adapter/GatewayReadingPayloadAdapter.java`
- Uso: convertir un payload alternativo (gateway/MQTT-like) al comando interno de ingesta.
- Impacto: permite soportar formatos externos sin cambiar casos de uso ni entidades de dominio.

---

## 3) Patrones de comportamiento

### Qué son
Son patrones que describen **cómo colaboran los objetos durante la ejecución**, especialmente para decisiones, eventos y acciones.

### Por qué sirven
- Separan responsabilidades de ejecución.
- Evitan lógica rígida y condicionales gigantes.
- Mejoran testabilidad del flujo de negocio.

### Aplicación en SIAM-CH

#### a) Strategy
- Carpeta: `backend/src/main/java/com/siamch/domain/patterns/strategy`
- Clases clave: `ThresholdStrategy`, `ZScoreStrategy`, `MockPredictionStrategy`.
- Uso: seleccionar algoritmo de detección por estación/configuración.
- Impacto funcional: una estación puede detectar por umbral, otra por variación estadística, otra por predicción mock sin reescribir el sistema.

#### b) Observer
- Carpeta: `backend/src/main/java/com/siamch/application/patterns/behavioral/observer`
- Clases clave: `AlertEventPublisher`, `AlertObserver`, `LogNotifier`, `EmailNotifierFake`, `WebhookNotifierFake`.
- Uso: al crear una alerta se publica `AlertCreatedEvent` y múltiples observers reaccionan.
- Impacto funcional: notificar por varios canales en desacoplo total (sin `if/else` por canal en el core).

#### c) Command
- Carpeta: `backend/src/main/java/com/siamch/application/patterns/behavioral/command`
- Clases clave: `CommandBus`, `SimpleCommandBus`, `IngestReadingCommand`, `AcknowledgeAlertCommand`, `ResolveAlertCommand`.
- Uso: controllers crean comandos y los handlers ejecutan la lógica.
- Impacto funcional: controladores limpios, reglas de negocio concentradas en handlers, y acciones del sistema claramente trazables.

---

## Resumen rápido para exponer

- **Creacional**: controla cómo se crean objetos críticos (alertas, estrategias, notificaciones).
- **Estructural**: organiza módulos para integrar y orquestar sin acoplar.
- **Comportamiento**: define cómo fluye la lógica de negocio en tiempo de ejecución.

En SIAM-CH esto se traduce en una app que puede crecer (nuevos sensores/canales/algoritmos) sin romper lo ya construido.
