#!/usr/bin/env bash
set -e

# Run from repository root
cd "$(dirname "$0")/.."

# Build all modules
echo "Building all modules..."
mvn -pl . -am clean package -DskipTests

# Start DB and cache (Postgres + Redis) with docker compose
echo "Starting postgres+redis..."
docker compose up -d postgres redis

sleep 5

# Launch each service in background with nohup (or use tmux/screen)
SERVICES=(auth-service profile-service jd-service match-service generate-service api-gateway)
for svc in "${SERVICES[@]}"; do
  echo "Starting $svc..."
  nohup mvn -pl "$svc" -am spring-boot:run > "logs/$svc.log" 2>&1 &
  sleep 2
done

# Angular: if already set up in web-frontend/resume-tailoring-ui
if [ -d web-frontend/resume-tailoring-ui ]; then
  echo "Starting Angular frontend..."
  (cd web-frontend/resume-tailoring-ui && nohup npm run start -- --host 0.0.0.0 --port 4200 > "../../logs/angular.log" 2>&1 &)  
fi

echo "All services started."
echo "Open http://localhost:4200 (or your frontend URL)."
