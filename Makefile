.PHONY: help db-up db-down backend frontend dev test-backend test-frontend build-frontend seed

help:
	@echo "Targets disponibles:"
	@echo "  make db-up           # Levantar PostgreSQL"
	@echo "  make db-down         # Detener PostgreSQL"
	@echo "  make backend         # Ejecutar backend Spring Boot"
	@echo "  make frontend        # Ejecutar frontend Vite"
	@echo "  make dev             # Levantar DB + backend + frontend"
	@echo "  make test-backend    # Ejecutar tests backend"
	@echo "  make test-frontend   # Ejecutar tests frontend"
	@echo "  make build-frontend  # Build de frontend"
	@echo "  make seed            # Poblar estaciones/lecturas/alertas de ejemplo"

db-up:
	docker compose up -d

db-down:
	docker compose down

backend:
	cd backend && mvn spring-boot:run

frontend:
	cd frontend && npm run dev

dev: db-up
	@echo "Iniciando backend y frontend en segundo plano (logs en /tmp)..."
	cd backend && nohup mvn spring-boot:run >/tmp/siamch-backend.log 2>&1 &
	cd frontend && nohup npm run dev >/tmp/siamch-frontend.log 2>&1 &
	@echo "Backend: http://localhost:8080 | Frontend: http://localhost:5173"

test-backend:
	cd backend && mvn test

test-frontend:
	cd frontend && npm test

build-frontend:
	cd frontend && npm run build

seed:
	./scripts/seed-data.sh
