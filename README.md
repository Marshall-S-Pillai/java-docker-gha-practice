# Java + Docker + GitHub Actions Practice

A simple **Spring Boot 3** (Java 21) application designed for learning and practicing:

- Containerizing a Java app with Docker (multi-stage builds)
- Continuous Integration with GitHub Actions
- Pushing images to GitHub Container Registry (GHCR)

**Repository:** https://github.com/Marshall-S-Pillai/java-docker-gha-practice

---

## What this app does

| Endpoint | Description |
|----------|-------------|
| `GET /` | Welcome message + timestamp |
| `GET /hello?name=YourName` | Personalized greeting |
| `GET /health` | Simple health check |
| `GET /actuator/health` | Spring Actuator health |

---

## Project Structure

```
java-docker-gha-practice/
├── .github/workflows/ci.yml   # GitHub Actions pipeline
├── src/main/java/...          # Application code
├── src/test/java/...          # Unit tests
├── Dockerfile                 # Multi-stage Docker build
├── .dockerignore
├── pom.xml
└── README.md
```

---

## Prerequisites

- Java 21+
- Maven 3.9+
- Docker (for local container testing)
- GitHub account

---

## Local Development

### 1. Clone the repository

```bash
git clone https://github.com/Marshall-S-Pillai/java-docker-gha-practice.git
cd java-docker-gha-practice
```

### 2. Run with Maven

```bash
mvn spring-boot:run
```

Open http://localhost:8080

### 3. Run tests

```bash
mvn test
```

---

## Docker – Local Build & Run

### Build the image

```bash
docker build -t java-docker-gha-practice .
```

### Run the container

```bash
docker run -p 8080:8080 java-docker-gha-practice
```

Test it:

```bash
curl http://localhost:8080/
curl "http://localhost:8080/hello?name=Marshall"
curl http://localhost:8080/health
```

---

## GitHub Actions CI/CD

The workflow (`.github/workflows/ci.yml`) does the following:

1. **On every push / PR to `main`**:
   - Checks out code
   - Sets up Java 21 (Temurin)
   - Builds the project with Maven
   - Runs unit tests

2. **Only on push to `main`**:
   - Builds a Docker image
   - Pushes it to **GitHub Container Registry** (`ghcr.io`)

### Image location after successful run

```
ghcr.io/marshall-s-pillai/java-docker-gha-practice:latest
```

### How to pull and run the published image

```bash
# Authenticate (if the package is private)
echo $GITHUB_TOKEN | docker login ghcr.io -u Marshall-S-Pillai --password-stdin

docker pull ghcr.io/marshall-s-pillai/java-docker-gha-practice:latest
docker run -p 8080:8080 ghcr.io/marshall-s-pillai/java-docker-gha-practice:latest
```

> **Note:** By default packages under GHCR are private.  
> To make the image public: go to the package settings on GitHub → Change visibility → Public.

---

## Practice Ideas

- Modify the greeting message and watch the pipeline rebuild + push a new image
- Add a new endpoint and a corresponding unit test
- Add a `docker-compose.yml` with a database
- Extend the workflow to deploy to a free cloud (Railway, Render, Fly.io, etc.)
- Add code quality checks (SpotBugs, Checkstyle, or SonarCloud)
- Practice multi-architecture builds (`linux/amd64,linux/arm64`)

---

## Tech Stack

- Java 21
- Spring Boot 3.3
- Maven
- Docker (multi-stage + non-root user)
- GitHub Actions
- GitHub Container Registry (GHCR)

Happy practicing! 🚀
