# Jeevan-Rakshak — Java Full Stack

Smart public health and water monitoring platform for Nagpur, rebuilt as a **Java Spring Boot** backend with a **React (Vite)** frontend.

## Architecture

```
Jeevan-Rakshak-JavaFullStack/
├── backend/          # Spring Boot 3 + JPA + H2 + JWT
├── Dashboard/        # React 18 + Vite + MUI (frontend)
└── gisTracking-main/ # Legacy GIS map app (React + Leaflet, optional)
```

| Layer | Technology |
|-------|------------|
| Backend API | Spring Boot 3.2, Spring Security, JWT |
| Database | H2 (file-based, dev) |
| Frontend | React 18, Vite 7, Axios, Tailwind, MUI |
| Auth | JWT tokens (replaces Firebase Auth) |

## Quick start

### 1. Backend (port 8080)

```bash
cd backend
mvn spring-boot:run
```

API base: `http://localhost:8080/api`  
H2 console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:file:./data/jeevanrakshak`)

### 2. Frontend (port 5173)

```bash
cd Dashboard
npm install
npm run dev
```

Open `http://localhost:5173`. Vite proxies `/api` and `/uploads` to the backend.

### Demo accounts (seeded on first run)

| Role | Email | Password |
|------|-------|----------|
| Admin | admin@nagpur.gov.in | Admin@123 |
| ASHA Worker | asha@nagpur.gov.in | Asha@123 |
| Citizen | citizen@example.com | User@123 |

## API overview

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Sign up |
| POST | `/api/auth/login` | Sign in (returns JWT) |
| GET | `/api/auth/me` | Current user |
| GET/POST | `/api/complaints` | List / create complaints |
| PUT | `/api/complaints/{id}` | Admin update status |
| POST | `/api/complaints/upload` | Upload complaint image |
| GET/POST | `/api/health-reports` | Health reports |
| GET | `/api/dashboard/stats` | Dashboard KPIs |

Send JWT as: `Authorization: Bearer <token>`

## Environment variables (frontend)

Create `Dashboard/.env` if needed:

```env
VITE_API_URL=/api
VITE_API_ORIGIN=http://localhost:8080
REACT_APP_GEMINI_API_KEY=your_key   # optional, for AI complaint priority
```

## What changed from Firebase

- **Authentication** → Spring Security + JWT
- **Realtime Database** → REST API + H2 (JPA)
- **Storage** → Local file uploads under `backend/uploads/`

GIS tracking (`gisTracking-main`) still uses Firebase Firestore for map data; integrate later via GIS API endpoints if needed.

## Production notes

- Replace H2 with PostgreSQL/MySQL in `application.properties`
- Set a strong `app.jwt.secret`
- Configure `app.cors.allowed-origins` for your domain
- Build frontend: `cd Dashboard && npm run build`
- Serve static files from Spring Boot or a CDN
