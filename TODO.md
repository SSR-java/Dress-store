# Dress Store Backend — Production & AI Roadmap

> **Goal:** Evolve the Dress Store Backend (Spring Boot, Spring Security, JPA, Oracle DB) from a local REST API into a manually deployed, live-monitored, CI/CD-automated, AI-powered production service.

---

## Roadmap Overview

| Phase | Milestone | Status | Public Proof in Repo |
| :--- | :--- | :--- | :--- |
| **Phase 1** | Manual Linux Deployment & Cloud DB | `[ ] Not Started` | Live API URL, `systemd` & Nginx config notes |
| **Phase 2** | Live Monitoring & Baseline Load Testing | `[ ] Not Started` | Grafana JVM/HTTP screenshots + Postman baseline metrics |
| **Phase 3** | Full CI/CD Pipeline & Automated Gates | `[ ] Not Started` | `.github/workflows/` + passing build & latency gate logs |
| **Phase 4** | LLM Integration & AI Data Extraction | `[ ] Not Started` | `POST /api/admin/products/extract` + sample I/O & tests |
| **Phase 5** | Portfolio Documentation & Benchmarks | `[ ] Not Started` | Updated `README.md` with architecture & benchmark table |

---

## Phase 1: Pre-Deployment Prep & Manual Linux Deployment

*Objective: Deploy the application manually on a Linux server to master OS-level hosting, database connectivity, process management, and networking before automating.*

### 1.1 Application & Database Readiness
- [ ] Externalize all secrets and configs (`DB_URL`, `DB_USER`, `DB_PASS`, `JWT_SECRET`) using environment variables (remove hardcoded credentials from `application.properties` / `application.yml`).
- [ ] Provision a managed cloud database (e.g., **Oracle Cloud Always Free Autonomous Database**) and configure wallet/JDBC connection properties.
- [ ] Verify clean production build locally (`mvn clean package` or `./gradlew bootJar`) and confirm the `.jar` starts cleanly with production env vars.
- [ ] Ensure `.gitignore` excludes local IDE files, `.env` files, database wallets, and build artifacts.

### 1.2 Linux Server Setup & Manual Deployment
- [ ] Provision a Linux VM (e.g., Oracle Cloud Compute / AWS EC2 — Ubuntu LTS) and harden SSH key-based login.
- [ ] Install Java runtime (matching project JDK version) and transfer the packaged `.jar` via `scp`/`rsync`.
- [ ] Create a `systemd` service file (`/etc/systemd/system/dress-store.service`) so the backend runs in the background, loads env variables safely, and auto-restarts on crash or reboot.
- [ ] Configure **Nginx** as a reverse proxy forwarding port `80`/`443` to the Spring Boot port (e.g., `8080`).
- [ ] Set up firewall rules (`ufw` / cloud security lists) to allow only SSH (`22`), HTTP (`80`), and HTTPS (`443`)—keep the raw app port private.
- [ ] Enable HTTPS with Let's Encrypt (`certbot`) if using a custom domain.
- [ ] Verify live endpoints (`register`, `login`, `products`, `cart`) and inspect live logs with `journalctl -u dress-store -f`.

---

## Phase 2: Observability & Baseline Load Testing

*Objective: Add real application monitoring and establish baseline performance metrics under load.*

### 2.1 Live Monitoring Stack (Actuator + Prometheus + Grafana)
- [ ] Add `spring-boot-starter-actuator` and `micrometer-registry-prometheus` dependencies to the project.
- [ ] Enable `/actuator/health` and `/actuator/prometheus` endpoints.
- [ ] Secure `/actuator/prometheus` via Spring Security or internal network/firewall rules so metrics are not exposed publicly.
- [ ] Deploy **Prometheus** and **Grafana** (via Docker Compose on the server or monitoring host) and configure Prometheus to scrape the Spring Boot app.
- [ ] Import a standard Spring Boot / JVM dashboard in Grafana tracking:
  - [ ] JVM Heap & GC pauses
  - [ ] CPU & system load
  - [ ] HTTP request rate, p95/p99 latency, and `4xx`/`5xx` error rates
  - [ ] HikariCP database connection pool usage

### 2.2 Baseline Load Testing (Postman)
- [ ] Build a Postman Collection covering realistic user flows (Auth -> Browse Dresses -> Filter -> Add to Cart).
- [ ] Run a **Postman Performance Test** against the manually deployed server (e.g., fixed virtual users over 2–5 minutes).
- [ ] Capture screenshots of:
  - [ ] Postman Performance summary (Virtual Users, Duration, Avg/p95 Latency, Throughput RPS, Error %).
  - [ ] Grafana dashboard showing JVM memory, CPU, and DB pool behavior *during* the test.
- [ ] Save test results and note any bottlenecks discovered (slow queries, missing DB indexes, connection pool saturation) in the Benchmark Log below.

---

## Phase 3: Complete CI/CD Pipeline (GitHub Actions)

*Objective: Replace manual deployments with an automated build, test, deploy, and performance-gated workflow.*

### 3.1 Automated Build & Test
- [ ] Write/verify JUnit & Mockito tests for core business logic (auth, product queries, cart updates).
- [ ] Create `.github/workflows/ci-cd.yml` triggered on pushes/PRs to main branch.
- [ ] Add build & test job (checkout, setup JDK, cache dependencies, run unit/integration tests).
- [ ] Store deployment secrets (`SSH_KEY`, `SERVER_HOST`, `SERVER_USER`, DB/API secrets) securely in **GitHub Actions Secrets**.

### 3.2 Automated Deployment & Postman Performance Gate
- [ ] (Optional/Recommended) Write a multi-stage `Dockerfile` and publish images to GitHub Container Registry (GHCR), or deploy the verified `.jar` cleanly via SSH + `systemd` restart.
- [ ] Add a post-deployment health check step verifying `/actuator/health` returns `UP`.
- [ ] Export your Postman collection & environment to the repo (scrubbed of secrets) and run **Postman CLI** (`postman performance run`) inside GitHub Actions.
- [ ] Configure a `--pass-if` performance gate (e.g., fail the pipeline if p95 latency exceeds 500 ms or error rate exceeds 1%).
- [ ] Re-run a full load test after CI/CD deployment and record post-automation metrics in the Benchmark Log below.

---

## Phase 4: LLM Integration & AI Structured Data Extraction

*Objective: Build a real, production-oriented e-commerce AI feature using Spring AI rather than a generic chatbot.*

### 4.1 Spring AI Setup
- [ ] Add **Spring AI** starter dependency matching your Spring Boot version (Spring AI `1.x` for Spring Boot 3; Spring AI `2.x` for Spring Boot 4) and configure the LLM provider API key via environment variables.
- [ ] Design a strongly typed Java record/DTO for structured extraction:
  - `DressProductExtractionDto` (`name`, `category`, `fabric`, `color`, `availableSizes`, `price`, `description`).

### 4.2 AI Product Catalog Extractor Endpoint
- [ ] Implement `POST /api/admin/products/extract` (protected by `ADMIN` role in Spring Security).
- [ ] Accept messy/unstructured supplier text (e.g., WhatsApp catalog messages, raw invoice lines, or unstructured descriptions).
- [ ] Use Spring AI `ChatClient` with structured output mapping (`.entity(DressProductExtractionDto.class)`) to extract clean JSON automatically.
- [ ] Add a preview-or-save workflow (option to validate and persist the extracted dress directly into Oracle DB).

### 4.3 AI Production Guardrails & Observability
- [ ] Enforce Bean Validation on extracted output (positive price, non-blank name, valid size enums) before saving to DB.
- [ ] Configure request timeouts, retry handling for transient API errors, and clean fallback error responses (`503 Service Unavailable` / `422 Unprocessable Entity`).
- [ ] Log LLM call latency and token usage, and track endpoint metrics in Grafana.
- [ ] Add automated unit/mock tests for valid extraction, malformed LLM output, and validation failures.

---

## Phase 5: Public Portfolio Polish & Documentation

*Objective: Make the repository immediately scannable for technical recruiters and hiring managers.*

- [ ] Add an **Architecture Diagram** to `README.md` showing Client -> Nginx -> Spring Boot (Spring Security + Spring AI) -> Oracle DB + Prometheus/Grafana + GitHub Actions.
- [ ] Add Swagger / OpenAPI (`springdoc-openapi`) documentation for all REST and AI endpoints.
- [ ] Populate the **Performance & Monitoring Results** section in `README.md` with Postman screenshots, Grafana graphs, and honest notes on test setup (local runner vs. server limits).
- [ ] Document **Key Engineering Challenges & Fixes** (e.g., Oracle wallet setup on Linux, `systemd` crash recovery, securing Actuator, handling structured LLM output edge cases).
- [ ] Publish a concise technical write-up summarizing the full journey (Manual Linux -> Monitoring -> CI/CD -> Spring AI) with repository link.

---

## Performance & Monitoring Benchmark Log

*Update this table after Phase 2 and Phase 3 runs so visitors can track real measured improvements.*

| Test Run | Deployment Method | Virtual Users | Duration | Avg Latency | p95 Latency | Throughput (RPS) | Error Rate | Notes / Changes Made |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| **Baseline (Run 1)** | Manual Linux (`systemd` + Nginx) | `TBD` | `TBD` | `TBD` | `TBD` | `TBD` | `TBD` | Initial baseline before tuning |
| **Post-CI/CD (Run 2)** | GitHub Actions Automated Deploy | `TBD` | `TBD` | `TBD` | `TBD` | `TBD` | `TBD` | Added CI/CD + Postman CLI gate |
| **Post-AI (Run 3)** | CI/CD + Spring AI Endpoint | `TBD` | `TBD` | `TBD` | `TBD` | `TBD` | `TBD` | Verified core routes unaffected by AI module |

---

## Engineering Learnings & Decisions Log

*Keep short 1–2 line notes here as you hit and solve real issues—great both for public visibility and interview prep.*

- **Linux & Deployment:** *(Example: Resolved Oracle wallet path permissions for `systemd` non-root user.)*
- **Monitoring & Performance:** *(Example: Identified slow product filter query via Grafana + added composite DB index.)*
- **CI/CD:** *(Example: Added post-deploy `/actuator/health` check before running Postman CLI performance gate.)*
- **Applied AI:** *(Example: Enforced strict Bean Validation on Spring AI structured output to catch missing sizes/negative prices.)*