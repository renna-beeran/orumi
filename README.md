# Orumi

**Grow as individuals. Thrive together.**

A shared planning and scoring app for couples: plan as a team, track your progress and review it together. The name comes from the Malayalam *orumichu*, "together".

> Status: in development. Project setup is done; features are being added one session at a time.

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

        MYSQL_DATABASE=orumi
        MYSQL_USER=orumi
        MYSQL_PASSWORD=your_password
        MYSQL_ROOT_PASSWORD=your_root_password

2. Start MySQL: `docker compose up -d`
3. Start the backend:

        cd backend
        set -a; source ../.env; set +a
        ./mvnw spring-boot:run

   Health check: `curl localhost:8080/actuator/health`
4. Start the frontend: `cd frontend && npm run dev`, then open http://localhost:5173
