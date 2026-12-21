# Clinic Management System

**Spring Boot REST API with JWT authentication, role-based access control and AWS S3 file storage, plus a minimal React client.**
Portfolio project.

---

## Project overview

...

---

## Tech stack

**Backend** (`backend/`)
* **Java 21**, **Spring Boot 3.5**
* **Spring Security** + **JWT**
* **Spring Data JPA / Hibernate** with **PostgreSQL 18**
* **AWS SDK v2 (S3)**
* **JUnit 5, Mockito, MockMvc, H2**

**Frontend** (`client/`)
* **React** + **Vite**

**Infrastructure**
* **Docker / Docker Compose**
* **Maven**

---

## Key features

...

---

## Running locally

### Prerequisites

```bash
git clone git@github.com:maksluczak/clinic-management.git
cd clinic-management
```

### Option A: with Docker

```bash
cp .env.example .env
docker compose up -d --build
```

| Service | URL                                                                  |
|---|----------------------------------------------------------------------|
| Frontend | http://localhost:5173                                                |
| Backend API | http://localhost:8080/api/v1                                         |
| PostgreSQL | `localhost:5332`, database `clinic_db`, user `maksluczak` / `S3cret` |

Sign in as ADMIN_USERNAME with the ADMIN_PASSWORD you set in .env.

```bash
docker compose ps
docker compose down
docker compose down -v
```

```bash
# 1. database
docker compose up -d db

# 2. backend
cd backend
./mvnw spring-boot:run

# 3. frontend
cd client
npm install
npm run dev
```

### Profile images (AWS S3)

Everything except image upload/download works without AWS. Without credentials, uploading an image returns
`502 File storage is unavailable`.

To enable images:
1. Create an S3 bucket and an IAM user with `s3:PutObject`, `s3:GetObject` and `s3:DeleteObject` on it.
2. Configure credentials in `~/.aws/credentials`. Docker Compose mounts this folder into the backend container as read-only.
3. Set your bucket name and region.

---

## Configuration

| Variable | Default                                       | Purpose |
|---|-----------------------------------------------|---|
| `DB_URL` | `jdbc:postgresql://localhost:5332/company_db` | JDBC URL (`db:5432` inside Docker Compose) |
| `DB_USERNAME` / `DB_PASSWORD` | `maksluczak` / `S3cret`                       | Database credentials |
| `JWT_SECRET` | development key                               | Base64-encoded key for signing tokens |
| `ADMIN_USERNAME` / `ADMIN_PASSWORD` | `admin` / required                            | First administrator, created only if no admin exists |
| `AWS_REGION` | `eu-north-1`                                  | S3 region |
| `AWS_S3_BUCKET` | `fs-maksluczak-client-test`                   | Bucket for profile images |

The database schema is managed by Hibernate (`ddl-auto=update`). Tables are created and updated on startup,
and data is kept between restarts.

---

## API

Base URL: `http://localhost:8080/api/v1`. All endpoints except `/auth/**` require the header
`Authorization: Bearer <token>`.

...

---

## Tests

```bash
cd clinic-management-system
./mvnw test
```

24 tests use an in-memory **H2** database. S3 is mocked.

...

---

## Project structure

```
clinic-management/
├── docker-compose.yml
├── backend/
│   ├── Dockerfile
│   └── src/main/java/io/github/maksluczak/ems/
│       ├── auth/
│       ├── config/
│       ├── employee/
│       ├── exception/
│       ├── s3/
│       └── user/
└── client/
    ├── Dockerfile
    └── src/
        ├── api.js
        ├── App.jsx
        └── pages/
```
