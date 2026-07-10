
Action: file_editor create /app/memory/PRD.md --file-text "# CodeArena — LeetCode Clone (PRD)

## Original problem statement
> 🥉 3. Online Coding (LeetCode Clone)
> Features: Online IDE, Multi-language Execution, Test Cases, Contest, Leaderboard, Code Submission, AI Code Review
> Tech: React, Spring Boot, Docker, Judge0, PostgreSQL
> Make this app completely, easily runnable in VS Code, give complete code in single folder or zip.

## Delivery
- Complete downloadable project at `/app/leetcode-clone/`
- Zip: `/app/leetcode-clone.zip` (238 KB, no node_modules / build artifacts)
- One-command startup: `docker-compose up --build`

## Architecture
- **Backend**: Spring Boot 3.2, Java 17, Spring Security + JWT, Spring Data JPA
- **Database**: PostgreSQL 16 (app data) + PostgreSQL 13 (Judge0 metadata) + Redis (Judge0 queue)
- **Sandbox**: Judge0 1.13.1 (self-hosted, no external key)
- **Frontend**: React 18, react-router, Monaco Editor, react-markdown, axios
- **Deploy**: Multi-stage Dockerfiles for backend & frontend, orchestrated by docker-compose

## Features implemented (Jan 2026)
1. **Online IDE** — Monaco editor with Python / Java / C++ / JavaScript, per-language starter code
2. **Multi-language execution** — Judge0 sandbox with language ID mapping (10 languages supported)
3. **Test cases** — Sample + hidden tests, output diff, verdict computation (AC/WA/TLE/RE/CE)
4. **Contest** — Contest entity, contest problem set, join via `?contest=<id>` URL parameter
5. **Leaderboard** — Global (by rating) + per-contest (by problems solved)
6. **Code submission** — Full history per user, verdict + runtime + memory + output
7. **AI Code Review** — OpenAI GPT-4o-mini integration (optional, controlled by `OPENAI_API_KEY`)
8. **Auth** — JWT register/login, BCrypt password hashing
9. **Seed data** — 5 problems (Two Sum, Reverse String, Fibonacci, Palindrome Check, FizzBuzz) + 1 live contest + admin/demo users

## Endpoints
- Auth: `POST /api/auth/register`, `POST /api/auth/login`
- Problems: `GET /api/problems`, `GET /api/problems/{id}`
- Run/Submit: `POST /api/run`, `POST /api/submissions`, `GET /api/submissions/me`
- Contests: `GET /api/contests`, `GET /api/contests/{id}`, `GET /api/contests/{id}/leaderboard`
- Leaderboard: `GET /api/leaderboard`
- AI: `POST /api/ai/review`
- Health: `GET /api/health`

## Test credentials (seeded)
| Role  | Email                  | Password  |
|-------|------------------------|-----------|
| Admin | admin@leetclone.dev    | admin123  |
| User  | demo@leetclone.dev     | demo123   |

## Build validation
- Frontend production build: PASS (yarn build → build/ folder generated cleanly, no ESLint errors)
- Backend: Standard Spring Boot 3 patterns, will compile via `mvn package` in Docker multi-stage build
- Not tested in preview (requires Docker + Java + Judge0 which cannot run inside preview container)

## Backlog / P1
- Problem admin UI (currently seeded only, no CRUD UI)
- Password reset flow
- User profile page with solve heatmap
- Problem tag filtering multi-select
- Code diff view between submissions

## P2 / future
- WebSocket real-time contest updates
- Discussion threads per problem
- Editorial / solution reveal after AC
- Rating decay + Elo-style contest rating
- Docker image publishing to Docker Hub
"
Observation: Create successful: /app/memory/PRD.md