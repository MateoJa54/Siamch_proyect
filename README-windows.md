# SIAM-CH en Windows (guía rápida)

Guía simple para compilar y ejecutar SIAM-CH en otra PC con Windows.

## 1) Requisitos
Instala estas herramientas:
- **Git for Windows**
- **Java 17 (JDK)**
- **Maven 3.9+**
- **Node.js 20+ (incluye npm)**
- **Docker Desktop** (con WSL2 habilitado)

Verifica en PowerShell:
```powershell
java -version
mvn -version
node -v
npm -v
docker --version
docker compose version
```

## 2) Clonar proyecto
```powershell
git clone <URL_DEL_REPO>
cd siamch
```

## 3) Levantar base de datos (PostgreSQL)
```powershell
docker compose up -d
```

## 4) Ejecutar backend (Spring Boot)
Abre una terminal en `siamch/backend`:
```powershell
cd backend
mvn spring-boot:run
```
Backend disponible en: `http://localhost:8080`

## 5) Ejecutar frontend (React + Vite)
Abre otra terminal en `siamch/frontend`:
```powershell
cd frontend
npm install
npm run dev
```
Frontend disponible en: `http://localhost:5173`

## 6) Compilar ambos proyectos

### Backend
```powershell
cd backend
mvn clean package
```
El `.jar` queda en `backend/target/`.

### Frontend
```powershell
cd frontend
npm run build
```
El build queda en `frontend/dist/`.

## 7) Ejecutar tests

### Backend
```powershell
cd backend
mvn test
```

### Frontend
```powershell
cd frontend
npm test
```

## 8) Carga de datos de ejemplo (opcional)
Desde la raíz (`siamch`):
```powershell
bash ./scripts/seed-data.sh
```

Si no tienes `bash` en Windows, puedes usar:
- **Git Bash**, o
- Terminal WSL.

## 9) Problemas comunes

### Puerto ocupado
- Backend usa `8080`, frontend `5173`, postgres `5432`.
- Cierra procesos previos o cambia puertos.

### Docker no inicia
- Verifica que Docker Desktop esté abierto.
- Revisa que WSL2 esté habilitado.

### `mvn` o `java` no reconocido
- Reinstala JDK/Maven y verifica variables de entorno (`PATH`, `JAVA_HOME`).

## 10) Comandos rápidos (resumen)
Desde raíz:
```powershell
docker compose up -d
cd backend; mvn spring-boot:run
cd ../frontend; npm install; npm run dev
```
