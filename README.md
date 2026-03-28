# Asteroid Calculator

**Asteroid Calculator** (*asteroid-calculator*) is a full-stack app inspired by *Asteroid City* styling: **Spring Boot** API and **React** + **Bootstrap** UI (pastel, minimalist layout). The backend evaluates expressions with `+`, `-`, `*`, `/`, and parentheses over HTTP.

## Prerequisites

- **JDK 21** (LTS; matches `java.version` in [backend/pom.xml](backend/pom.xml))
- **Maven** 3.9+ (or use the included Maven Wrapper once it has downloaded)
- **Node.js** 18+ (20+ recommended; Vite 5 is pinned for broad compatibility)
- **PostgreSQL** listening on **localhost:5432** (default port). You do **not** run a separate “DB server” from this repo—the Spring app is only a client. Create an empty database once (see below); Hibernate creates/updates tables automatically.

### Wrong Java version / “release version not supported”

Maven uses **`JAVA_HOME`** and the `java` on your **`PATH`**. If you use SDKMAN, select JDK 21 before building:

```bash
sdk list java              # pick any 21.x id, e.g. 21.0.6-tem
sdk install java 21.0.6-tem
sdk use java 21.0.6-tem
java -version              # should show 21
```

From the repo root, [`.sdkmanrc`](.sdkmanrc) pins a default; run `sdk env` (and `sdk env install` if your SDKMAN supports it) so this project uses that JDK.

If you use **IntelliJ / VS Code**, set the project JDK to **21** there as well—the IDE can compile with a different JDK than your terminal.

## Run locally

### 1. PostgreSQL setup (one time)

With your PostgreSQL server already running on the default port, create a database (name must match [application.properties](backend/src/main/resources/application.properties), default **`asteroid_calculator`**):

```bash
psql -U postgres -h localhost -c "CREATE DATABASE asteroid_calculator;"
```

Default connection in the project: **`postgres` / `postgres`**. If your user or password differs, either change [backend/src/main/resources/application.properties](backend/src/main/resources/application.properties) or override with environment variables:

- `SPRING_DATASOURCE_URL` (e.g. `jdbc:postgresql://localhost:5432/asteroid_calculator`)
- `SPRING_DATASOURCE_USERNAME`
- `SPRING_DATASOURCE_PASSWORD`

### 2. Backend

```bash
cd backend
./mvnw spring-boot:run
```

On first run, the wrapper downloads Maven from the URL in [backend/.mvn/wrapper/maven-wrapper.properties](backend/.mvn/wrapper/maven-wrapper.properties) (defaults to Maven Central). If `./mvnw` is not executable: `chmod +x mvnw`.

The API listens on **http://localhost:8080**. Hibernate uses **`spring.jpa.hibernate.ddl-auto=update`** so the `operations` table is created/updated automatically—no manual SQL migrations for local dev.

**Tests** still use an in-memory **H2** database only on the test classpath (see [backend/src/test/resources/application.properties](backend/src/test/resources/application.properties)).

**Endpoints**

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/calculate` | Evaluate and persist an operation (`shared` starts as `false`). |
| `POST` | `/operations/{id}/share` | Set `shared = true` for that row (idempotent). **204** on success; **404** if id is unknown. |

`POST /calculate`  
**Body:** `{ "expression": "1+3*(2+1)" }`  
**Success:** `{ "expression": "1+3*(2+1)", "result": 10, "id": "<uuid>" }`  
**Error (400):** `{ "error": "...", "expression": "..." }` (expression may be null)

### 3. Frontend

```bash
cd frontend
cp .env.example .env
npm install
npm run dev
```

Open the URL printed by Vite (usually **http://localhost:5173**). The dev server proxies nothing by default; the app calls `VITE_API_URL` (see `.env`).

### 4. CORS

The backend allows origins from `app.cors.allowed-origins` in [backend/src/main/resources/application.properties](backend/src/main/resources/application.properties) (`http://localhost:5173` and `http://127.0.0.1:5173` by default).

## Keyboard shortcuts (web UI)

- **0–9**, **+**, **-**, **\*** (multiply), **/** (divide), **(**, **)** — append to the expression (other keys are ignored)
- **Enter** — calculate
- **Backspace** — delete last character
- **Escape** — clear

## WhatsApp share

After a successful calculation, the WhatsApp icon calls `POST /operations/{id}/share` (using the `id` from the last `/calculate` response) so **`shared` is stored**, then opens WhatsApp Web/App with the prefilled message in Portuguese.

## Production build (frontend only)

```bash
cd frontend
npm run build
```

Static files are emitted to `frontend/dist`. Serving them from Spring Boot is optional and not configured in this repo.
