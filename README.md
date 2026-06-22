Auth API & Data API - Microservices Project
## Запуск
Для запуску потрібно встановити Docker https://www.docker.com/get-started/

### 1. Клонуйте проєкт

git clone https://github.com/TarasAroma/microservice.git
cd microservice

Створіть .env файл в microservice 

## Відредагуйте .env зі своїми значеннями:

POSTGRES_URL=DB_URL (Example: jdbc:postgresql://postgres:5432/postgres)<br>
POSTGRES_USER=YOUR_DB<br>
POSTGRES_PASSWORD=DB_PASSWORD<br>
JWT_SECRET=YOURGENTOKEN<br>
INTERNAL_TOKEN=SECRET_TOKEN<br>

в CMD в папці microservice впишіть <br>
docker-compose up -d

Тестування за допогою Postman 
