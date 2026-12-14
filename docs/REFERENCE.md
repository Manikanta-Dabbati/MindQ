# MindQ — AI-Powered Learning Platform

> **Sync Your Mind with AI** — turn PDFs, DOCX files, and study notes into validated AI quizzes, track weak concepts, and export branded study sheets.

[![Java 21](https://img.shields.io/badge/Java-21-007396.svg?logo=openjdk&logoColor=white)](https://github.com/Manikanta-Dabbati/MindQ/blob/main/backend/pom.xml)
[![Spring Boot 4.1](https://img.shields.io/badge/Spring%20Boot-4.1-6DB33F.svg?logo=springboot&logoColor=white)](https://github.com/Manikanta-Dabbati/MindQ/blob/main/backend/pom.xml)
[![React 18](https://img.shields.io/badge/React-18%20%2B%20TypeScript-61DAFB.svg?logo=react&logoColor=black)](https://github.com/Manikanta-Dabbati/MindQ/blob/main/frontend/package.json)
[![MySQL 8](https://img.shields.io/badge/MySQL-8.0%20%2B%20Flyway-4479A1.svg?logo=mysql&logoColor=white)](https://github.com/Manikanta-Dabbati/MindQ/blob/main/backend/src/main/resources/db/migration)
[![Backend Tests](https://img.shields.io/badge/Backend%20Tests-16%20Java%20Classes-success.svg)](https://github.com/Manikanta-Dabbati/MindQ/blob/main/backend/src/test/java)
[![Frontend Tests](https://img.shields.io/badge/Vitest-10%20Passed-success.svg)](https://github.com/Manikanta-Dabbati/MindQ/blob/main/frontend/src)
[![CI](https://img.shields.io/badge/CI-GitHub%20Actions-2088FF.svg?logo=githubactions&logoColor=white)](https://github.com/Manikanta-Dabbati/MindQ/blob/main/.github/workflows/ci.yml)

MindQ turns study material into practice. Upload PDFs/DOCX or paste text into a Knowledge Vault, generate strictly validated multiple-choice quizzes with AI (Groq), take Practice, Timed, or Exam-style quizzes, review every answer with explanations, and track your progress with analytics.

## Demo

[Watch the PDF-to-quiz walkthrough](https://github.com/Manikanta-Dabbati/MindQ/blob/main/docs/demo/mindq-demo.mp4)

https://github.com/user-attachments/assets/1bff24f3-2e11-4ffc-9fa2-0365389ce7b0

1. Upload a study PDF to the Knowledge Vault.
2. Open the saved material in AI Studio and generate five practice questions.
3. Submit the quiz and review the score, correct answers, and explanations.
4. Reload Quiz History and reopen the saved attempt.

This walkthrough uses a sample Java Collections PDF and a local demo account. The React interface calls the Spring Boot API to process the PDF, generate questions with Groq, and score the submission. MySQL stores the attempt for later review.

## Feature Status

| Capability | Status | Notes |
|---|---|---|
| **Accounts & Security** | Implemented | Email OTP verification, password & OTP login, HS256 JWT + rotating refresh tokens with reuse detection, `tokenVersion` logout-all, account lockout, password reset, rate limiting |
| **Knowledge Vault** | Implemented | PDF/DOCX extraction (Apache PDFBox / POI), text paste, search, storage tracking (500 MB free quota) |
| **MCQ Generation (Groq)** | Implemented | 1–20 questions, Easy/Medium/Hard, selectable Groq models, strict JSON validation & retries, token/latency telemetry |
| **Quiz Engine & Retention** | Implemented | Practice / Timed / Exam modes, server-side scoring, answer review + explanations, attempt history, OpenPDF export, save-to-vault |
| **Insights & Admin** | Implemented | Accuracy, study streak, per-topic performance, 7-day activity, weak areas, global search, admin user/role management |
| **Payments & Platform** | Implemented | Razorpay Orders + HMAC-SHA256 webhook verification (disabled by default), Flyway V1–V9, Docker Compose + Nginx + MailDev, GitHub Actions CI |
| **Summarizer / Flashcards / Revision Notes** | Backend Only | Implemented in `AiToolController`/`AiToolService`; marked *"Coming Soon"* in `frontend/src/pages/AIStudio.tsx` |
| **Plan Entitlements & Reasoning Effort** | Planned / Partial | `EntitlementService` limits are not yet enforced (config prefix mismatch: `mindq.storage` vs `app.storage`); UI `reasoningEffort` selector is not yet accepted by `GenerateMcqRequest` |
| **Adaptive Quizzes, DOCX/JSON Export & Refunds** | Planned | Roadmap items |

## Architecture

MindQ is a **modular monolith** with a single Spring Boot API and a React SPA.

```mermaid
flowchart LR
    U["Desktop / Mobile Browser"] --> F["React 18 + TS SPA\n(Vite proxy / Nginx)"]
    F -->|"/api/v1/*"| B["Spring Boot 4.1 API\n(JWT, OTP, Rate Limit)"]
    B --> DB[("MySQL 8.0\nFlyway V1–V9")]
    B --> DOC["PDFBox / POI\n& OpenPDF"]
    B --> AI["Groq API\n(Pluggable AIProvider)"]
    B --> PAY["Razorpay Orders\n& Webhooks (Optional)"]
    B --> MAIL["SMTP / MailDev"]
```

| Layer | Stack |
|---|---|
| Backend | Java 21, Spring Boot **4.1**, Spring Security (JWT), Spring Data JPA, Flyway, MySQL 8, SpringDoc OpenAPI |
| AI | **Groq API** (OpenAI-compatible chat completions) behind a pluggable `AIProvider` abstraction — models: `openai/gpt-oss-20b` (default), `openai/gpt-oss-120b`, `qwen/qwen3.6-27b` |
| Payments | Razorpay (Orders API, Standard Checkout, signature-verified webhooks) |
| Frontend | React 18, TypeScript, Vite 6, Tailwind CSS 4, React Router 6, Axios, Lucide icons |
| Infra | Docker Compose (MySQL, backend, nginx frontend, MailDev) and GitHub Actions CI |

```
MindQ/
├── backend/          # Java 21 + Spring Boot 4.1 REST API
└── frontend/         # React + TypeScript + Vite + Tailwind CSS SPA
```

## Getting Started

### Prerequisites
- JDK 21 and Maven 3.9+
- Node.js 18+ and npm
- MySQL 8.x
- A Groq API key — https://console.groq.com/keys

### 1. Configure environment
```bash
cp .env.example .env
```
Set your database credentials, `JWT_SECRET` (at least 32 characters — the backend refuses to start with weak or default values), `GROQ_API_KEY`, and mail settings. See `.env.example` (root) and `backend/.env.example` (Razorpay) for the full list of supported variables.

### 2. Run the backend
```bash
cd backend
mvn spring-boot:run
```
- API at `http://localhost:8080` — health check: `http://localhost:8080/api/v1/health`
- Swagger UI (non-production profiles): `http://localhost:8080/swagger-ui.html`
- Flyway migrations run automatically on startup; plans and AI models are seeded automatically.

### 3. Run the frontend (Desktop + LAN)
```bash
cd frontend
npm install
# Desktop + phones/tablets on same Wi-Fi/Hotspot (vite.config.ts enables host: true):
npm run dev
```
App at `http://localhost:5173` (or `http://<your-PC-LAN-IP>:5173` on mobile) — proxies `/api` to `:8080`.

### Docker
```bash
docker compose up -d --build
```
- Frontend: `http://localhost:80` · API: `http://localhost:8080`
- MySQL is exposed on host port **3307** (container 3306)
- MailDev UI for local email testing: `http://localhost:1080`

### Authentication in development
- If `MAIL_USERNAME` is empty, OTPs are printed to the backend console; otherwise configure SMTP (`MAIL_*`) or use MailDev.
- Use the prod profile with verification enabled and development shortcuts disabled. Production startup rejects unsafe combinations. Keep development-only settings off any public host.

## Testing

```bash
cd backend  && mvn test        # 16 Java test classes (requires reachable MySQL)
cd frontend && npm test        # Vitest unit tests (10 passed)
cd frontend && npx playwright install && npm run test:e2e   # Playwright E2E (chromium)
```

## Documentation

Full product, architecture, API, database, security, AI, testing, and deployment docs live in [`docs/`](https://github.com/Manikanta-Dabbati/MindQ/blob/main/docs/):
- `01-product-definition.md` · `02-architecture.md` · `03-api.md` · `04-database.md` · `05-authentication-security.md` · `06-ai.md`
- `07-knowledge-vault.md` · `08-quiz.md` · `09-subscriptions-payments.md` · `10-frontend.md` · `11-testing.md` · `12-deployment.md`

## CI

GitHub Actions (`.github/workflows/ci.yml`) runs backend tests against a MySQL service, frontend unit tests and build, then builds both Docker images and verifies the full compose stack comes up healthy.

## AI Model Catalog

| Model | Role |
|---|---|
| `openai/gpt-oss-20b` | Default — fast everyday generation |
| `openai/gpt-oss-120b` | Deeper reasoning |
| `qwen/qwen3.6-27b` | Balanced |

Generation requests are validated strictly: exact question count, exactly four options, a single correct answer (`A`–`D`), an explanation, and a per-question difficulty — malformed responses are retried, then rejected.
