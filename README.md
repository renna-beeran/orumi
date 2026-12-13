# FinTrack

AI-powered personal finance tracker — imports bank statements, auto-categorises spending, tracks budgets, and flags money leaks like forgotten subscriptions and duplicate charges.

> Status: in development

## Tech stack
- **Backend:** Java 21, Spring Boot 4, Spring Data JPA, MySQL 8.4
- **Frontend:** React + TypeScript (Vite)
- **Infrastructure:** Docker Compose

## Project structure
- `backend/` — Spring Boot REST API
- `frontend/` — React + TypeScript app
- `docker-compose.yml` — local MySQL

## Run locally
1. Create a `.env` file in the project root with:

        MYSQL_DATABASE=fintrack
        MYSQL_USER=fintrack
        MYSQL_PASSWORD=your_password
        MYSQL_ROOT_PASSWORD=your_root_password

2. Start MySQL: `docker compose up -d`
3. Start the backend:

        cd backend
        set -a; source ../.env; set +a
        ./mvnw spring-boot:run

   Health check: `curl localhost:8080/actuator/health`
4. Start the frontend: `cd frontend && npm run dev`, then open http://localhost:5173
