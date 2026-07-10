Now the comprehensive README:
Action: file_editor create /app/leetcode-clone/README.md --file-text "# CodeArena — LeetCode Clone

A full-stack **online coding judge** built with **React + Spring Boot 3 + PostgreSQL + Judge0**, orchestrated with **Docker Compose**.  
Everything runs from a single folder — clone it, open in VS Code, run one command.

![tech](https://img.shields.io/badge/Spring_Boot-3.2-6DB33F?logo=spring)
![tech](https://img.shields.io/badge/React-18-61DAFB?logo=react)
![tech](https://img.shields.io/badge/PostgreSQL-16-4169E1?logo=postgresql)
![tech](https://img.shields.io/badge/Judge0-Sandbox-black)
![tech](https://img.shields.io/badge/Docker-compose-2496ED?logo=docker)

---

## ✨ Features

| Feature              | Description                                                                              |
|----------------------|------------------------------------------------------------------------------------------|
| **Online IDE**       | Monaco Editor (same engine as VS Code) with Python / Java / C++ / JavaScript             |
| **Multi-language exec** | Sandboxed execution via Judge0                                                       |
| **Test cases**       | Hidden + sample tests, wrong-answer diff, TLE / RE / CE detection                        |
| **Contests**         | Timed contests with a curated set of problems                                            |
| **Leaderboard**      | Global rating leaderboard + per-contest ranking                                          |
| **Code submission**  | Every submission recorded with runtime, memory, verdict                                  |
| **AI Code Review**   | Optional OpenAI-powered review (complexity, edge cases, style)                           |
| **JWT auth**         | Register / login with email + password                                                   |

---

## 📁 Project structure

```
leetcode-clone/
├── backend/                # Spring Boot 3 API
│   ├── src/main/java/com/leetclone/
│   │   ├── config/         # Security + data seeder
│   │   ├── controller/     # REST endpoints
│   │   ├── dto/            # Request / response models
│   │   ├── entity/         # JPA entities
│   │   ├── repository/     # Spring Data repos
│   │   ├── security/       # JWT filter & util
│   │   ├── service/        # Judge0, AI, Auth, Submissions
│   │   └── util/           # Language ID map
│   ├── src/main/resources/application.yml
│   ├── pom.xml
│   └── Dockerfile
├── frontend/               # React 18 SPA
│   ├── src/
│   │   ├── pages/          # Home, Problems, ProblemView, Contests, ...
│   │   ├── components/
│   │   ├── context/AuthContext.js
│   │   ├── services/api.js
│   │   └── styles/index.css
│   ├── package.json
│   ├── nginx.conf
│   └── Dockerfile
├── judge0-config/judge0.conf
├── docker-compose.yml
├── .env.example
└── README.md
```

---

## 🚀 Quick start (one command)

### Prerequisites
- **Docker Desktop** (with Docker Compose v2) — [install](https://www.docker.com/products/docker-desktop/)
- 4 GB free RAM
- Ports **3000**, **8080**, **2358**, **5432** available

### Steps
```bash
# 1. Clone / open the project in VS Code
cd leetcode-clone

# 2. (Optional) enable AI review
cp .env.example .env
# then edit .env and set OPENAI_API_KEY=sk-...

# 3. Start everything
docker-compose up --build
```

Wait ~2–3 min for the first build (Judge0 pulls a large image).

Then open:
- **Frontend** → http://localhost:3000
- **Backend API** → http://localhost:8080/api/health
- **Judge0** → http://localhost:2358

### Default accounts (seeded)
| Role  | Email                  | Password  |
|-------|------------------------|-----------|
| Admin | admin@leetclone.dev    | admin123  |
| User  | demo@leetclone.dev     | demo123   |

Or click **Create account** in the top-right to make your own.

---

## 🧑‍💻 Running from VS Code (dev mode, no Docker)

Great for hacking on the code with hot reload.

### 1. Start supporting services
```bash
# Judge0 + PostgreSQL only (kept in docker)
docker-compose up app-db judge0-db judge0-redis judge0-server judge0-workers
```

### 2. Backend (Spring Boot)
Install **Java 17+** and **Maven 3.9+**, then in a new terminal:
```bash
cd backend
mvn spring-boot:run
```
Backend runs at http://localhost:8080

Recommended VS Code extensions:
- `Extension Pack for Java` (Microsoft)
- `Spring Boot Extension Pack` (VMware)

### 3. Frontend (React)
Install **Node 18+** and **Yarn**, then:
```bash
cd frontend
yarn install
yarn start
```
Opens http://localhost:3000 with hot reload.

---

## 🔌 API reference

Base URL: `http://localhost:8080`

| Method | Endpoint                              | Auth | Description                                    |
|--------|---------------------------------------|------|------------------------------------------------|
| GET    | `/api/health`                         | -    | Health check                                   |
| POST   | `/api/auth/register`                  | -    | Register `{ username, email, password }`       |
| POST   | `/api/auth/login`                     | -    | Login `{ email, password }` → JWT              |
| GET    | `/api/problems`                       | -    | List problems                                  |
| GET    | `/api/problems/{id}`                  | -    | Problem details + sample tests + starter code  |
| POST   | `/api/run`                            | -    | Ad-hoc run `{ language, code, stdin }`         |
| POST   | `/api/submissions`                    | ✅   | Submit `{ problemId, language, code, contestId? }` |
| GET    | `/api/submissions/me`                 | ✅   | My last 50 submissions                         |
| GET    | `/api/submissions/problem/{id}`       | -    | Recent submissions for a problem               |
| GET    | `/api/contests`                       | -    | Contest list                                   |
| GET    | `/api/contests/{id}`                  | -    | Contest detail                                 |
| GET    | `/api/contests/{id}/leaderboard`      | -    | Per-contest leaderboard                        |
| GET    | `/api/leaderboard`                    | -    | Global top 50                                  |
| POST   | `/api/ai/review`                      | -    | AI code review (requires `OPENAI_API_KEY`)     |

Auth header: `Authorization: Bearer <jwt>`

---

## 🧪 Adding your own problems

Currently seeded via `backend/src/main/java/com/leetclone/config/DataSeeder.java`.  
It runs only on an empty database — clear the `problems` table (or drop `app-db` volume) to re-seed:
```bash
docker-compose down -v      # nukes volumes
docker-compose up --build
```

For each problem you provide:
- **Description** (Markdown supported)
- **Input format** (stdin the user's code will read)
- **Expected stdout**
- **Starter code** per language

---

## 🐳 Docker services

| Service          | Image                     | Port | Purpose                        |
|------------------|---------------------------|------|--------------------------------|
| `frontend`       | react + nginx (custom)    | 3000 | UI                             |
| `backend`        | eclipse-temurin (custom)  | 8080 | Spring Boot REST API           |
| `app-db`         | postgres:16-alpine        | 5432 | Application data               |
| `judge0-server`  | judge0/judge0:1.13.1      | 2358 | Judge0 API                     |
| `judge0-workers` | judge0/judge0:1.13.1      | -    | Judge0 background executor     |
| `judge0-db`      | postgres:13               | -    | Judge0 metadata                |
| `judge0-redis`   | redis:7-alpine            | -    | Judge0 queue                   |

> **Note**: Judge0 containers run **privileged** because they use isolate for sandboxing.  
> On some Linux hosts you may need `sudo sysctl -w kernel.unprivileged_userns_clone=1`.  
> On macOS/Windows Docker Desktop this is not required.

---

## 🛑 Stopping

```bash
docker-compose down          # stop containers
docker-compose down -v       # stop + remove volumes (fresh DB next run)
```

---

## 🛠 Troubleshooting

- **Judge0 not ready**: it takes 30-60s after startup. Try again in a minute.
- **Port already in use**: change the left side of `\"3000:80\"` etc. in `docker-compose.yml`.
- **AI review says \"disabled\"**: set `OPENAI_API_KEY` in `.env` and restart.
- **Build fails on Apple Silicon**: Judge0 images are amd64; add `platform: linux/amd64` under each judge0 service, or enable Rosetta in Docker Desktop.
- **Frontend can't reach backend**: make sure `REACT_APP_API_URL` (build arg) matches how you access the frontend.

---

## 📜 License

MIT — do whatever you want. Not affiliated with LeetCode.

Built with ♥ for people who like solving problems in the terminal.
"
Observation: Create successful: /app/leetcode-clone/README.md