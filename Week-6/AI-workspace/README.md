# Nimbus — Weather Prediction App

Spring Boot REST service that builds an ensemble weather forecast from several
Open-Meteo models and reports the combined answer with a confidence level.

See [`AGENTS.md`](AGENTS.md) for the full plan, architecture, and milestones.

## Requirements

- Java 21
- No global Maven install needed — use the included Maven wrapper (`mvnw` / `mvnw.cmd`)

## Run

```powershell
.\mvnw.cmd spring-boot:run     # Windows
./mvnw spring-boot:run         # macOS / Linux
```

- Health check: <http://localhost:8080/actuator/health>
- Swagger UI: <http://localhost:8080/swagger-ui.html>

## Test

```powershell
.\mvnw.cmd test
```

The default test run is fully offline (no live network calls).

## Milestone notes

### M0 — Project foundation (2026-12-18)
- Added Spring Boot 3.5.16 parent, `org.revature:nimbus` coordinates, and the planned dependencies (web, validation, actuator, cache, Caffeine, springdoc 2.10.2, test, Rest Assured, WireMock 3.13.3).
- Added the Maven wrapper (`mvnw`, `mvnw.cmd`, `.mvn/wrapper/maven-wrapper.properties`, Maven 3.9.12) so no global Maven install is required.
- Added `NimbusApplication`, `application.yml` (Open-Meteo base URLs, actuator exposure, springdoc UI path), and `package-info.java` placeholders for the planned packages.
- Added `NimbusApplicationTests`: context loads and `/actuator/health` returns `200` with `"status":"UP"`.
