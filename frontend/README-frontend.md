# SIAM-CH Frontend

Frontend de SIAM-CH construido con **React + Vite + TypeScript + TailwindCSS**, enfocado en monitoreo visual, operación de alertas y gestión de estaciones.

## Objetivo del frontend

- Mostrar estado global de calidad hídrica.
- Permitir crear/editar estaciones.
- Visualizar lecturas por estación.
- Operar alertas (`ack`/`resolve`) con filtros.
- Consumir API real del backend (sin datos hardcodeados de negocio).

---

## Stack principal

- React 18
- Vite
- TypeScript
- TailwindCSS
- React Router
- TanStack React Query
- Recharts
- Zod + React Hook Form
- Lucide React
- Sonner (toasts)

---

## Arquitectura frontend

### `src/app`
Infraestructura de la app:
- Router principal.
- Providers globales (`QueryClientProvider`, toasts).
- Layout base con sidebar y tema.

### `src/features`
Módulos por funcionalidad:
- `dashboard`: KPIs + tendencia + alertas recientes.
- `stations`: lista, creación y edición.
- `readings`: consulta de lecturas por estación.
- `alerts`: tabla con filtros y acciones.

### `src/shared`
Elementos reutilizables:
- UI base (`Card`, `Button`, `Input`, `Select`, etc.).
- API client.
- utilidades (`cn`, setup test).
- hooks transversales (`useTheme`).

---

## Pantallas

### 1) Dashboard (`/`)
- KPIs: estaciones, alertas, lecturas 24h, críticas.
- Gráfica de pH reciente (`recharts`).
- Lista de alertas recientes.

Archivo: `src/features/dashboard/pages/DashboardPage.tsx`

### 2) Stations (`/stations`)
- Lista de estaciones registradas.
- Formulario validado con zod para crear estación.

Archivos:
- `src/features/stations/pages/StationsPage.tsx`
- `src/features/stations/components/station-form.tsx`

### 3) Station Detail (`/stations/:id`)
- Datos de estación.
- Gráfica multivariable (temperatura, pH, turbidez).
- Tabla de lecturas históricas.
- Formulario de edición.

Archivo: `src/features/stations/pages/StationDetailPage.tsx`

### 4) Alerts (`/alerts`)
- Tabla de alertas.
- Filtro por severidad y estado.
- Acciones `Ack` y `Resolve`.

Archivo: `src/features/alerts/pages/AlertsPage.tsx`

---

## Integración con backend

Todas las llamadas pasan por:
- `src/shared/api/client.ts`

Manejo de estado y cache:
- hooks con `react-query` por módulo (`useStations`, `useReadings`, `useAlerts`, `useDashboard`).

Después de mutaciones (`create`, `ack`, `resolve`), se invalidan queries para refresco automático de la UI.

---

## Validación y UX

- Formularios validados con `zod` + `react-hook-form`.
- Estados de carga (`Loading`) y estado vacío (`EmptyState`).
- Toasts para feedback de éxito/error.
- Soporte dark/light mode con `useTheme`.
- Diseño responsive con sidebar y cards.

---

## Testing

- Vitest + Testing Library.
- Cobertura base:
  - Render de pantalla (`DashboardPage.test.tsx`).
  - API client con éxito/error (`client.test.ts`).

Comandos:
```bash
npm i
npm run dev
npm run build
npm test
```

---

## Variables de entorno

- `VITE_API_URL` (opcional)
  - Default: `http://localhost:8080`

Ejemplo:
```bash
VITE_API_URL=http://localhost:8080 npm run dev
```
