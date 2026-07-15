# proiect-paw-4fun

PetitionVoice is an online petition platform. Users can browse, sign, and submit petitions; admins review and approve submissions. Backend built with Spring Boot, frontend with Angular.

ADD
https://docs.google.com/document/d/1oqX-564myO8RbP9N_p4xLue_TlaIuQNrDHEQfdl7S24/edit?tab=t.0

URD
https://docs.google.com/document/d/1nSyBBxslCfkEVs57xOA2V2He9HNPHhRPmplz66SaSLA/edit?tab=t.0

## Running the project

**Prerequisites:** Java 17+, Maven, Node.js, Docker.

### 1. Database


```sh
cd backend
docker compose up -d
```

Starts MySQL on `localhost:3307`

### 2. Configuration

Backend config is in `backend/src/main/resources/application.properties`.

```properties
spring.datasource.url=jdbc:mysql://localhost:3307/mydatabase
spring.datasource.username=myuser
spring.datasource.password=secret

security.jwt.secret-key=<your-secret-key>
security.jwt.expiration-time=3600000

spring.mail.username=<your-email>
spring.mail.password=<your-app-password>
```

### 3. Backend

```sh
cd backend
./mvnw spring-boot:run
```

The API starts on `http://localhost:8079`. Swagger available at `http://localhost:8079/docs`.

### 4. Frontend

```sh
cd frontend
npm install
ng serve
```

The Angular app starts on `http://localhost:4200` and talks to the backend API at `http://localhost:8079`.