# AGENTS.md — Nimbus Weather Prediction App

This file is the project context and build plan for AI agents working in this repository. Read it before making changes, follow the architecture and testing decisions below, and update the milestone status as work lands.

Status: Plan approved 2026-12-18 · Implementation not started
Stack: Java 21, Spring Boot 3.5.x, Maven, Open-Meteo (no API key)
Working name: **Nimbus** (package `org.revature.nimbus`)

---

## 1. Goal

Build a Spring Boot REST service that answers: *"What is the most likely weather for this place over the next few days?"*

The "prediction" is an **ensemble forecast**: fetch the same forecast from several independent weather models, then combine them into one answer with a confidence level. We are not training a model — the value is in aggregation, clean API design, and a test suite that demonstrates SDET practices.

### In scope
- City name → coordinates (geocoding), with disambiguation (`Charlotte, NC` vs `Charlotte, MI`).
- 1–16 day daily forecast: min/max temperature, precipitation amount, precipitation chance, condition, confidence.
- Ensemble aggregation with per-day model spread.
- Input validation, consistent JSON errors (RFC 9457 `ProblemDetail`).
- Unit, contract (WireMock), and integration (Rest Assured) tests.
- Swagger UI + a Postman collection.

### Out of scope (for v1)
- User accounts, saved locations, alerts, historical climate data, ML training.
- Hourly forecasts (easy follow-up once daily works).
- Production deployment (Docker/CI can be a stretch milestone).

---

## 2. What "prediction" means here

Open-Meteo can return multiple models in one request via `models=...`, where each model becomes a suffix on the field name. Verified against the live API on 2026-12-18:

```
GET https://api.open-meteo.com/v1/forecast
  ?latitude=35.2271&longitude=-80.8431
  &daily=temperature_2m_max,temperature_2m_min,precipitation_sum,weather_code
  &timezone=auto&forecast_days=3
  &models=icon_seamless,gfs_seamless,ecmwf_ifs025
```

Response shape:

```json
"daily": {
  "time": ["2026-12-18", "..."],
  "temperature_2m_max_icon_seamless": [10.6, 6.5, 10.5],
  "temperature_2m_max_gfs_seamless":  [10.1, 5.1, 11.4],
  "temperature_2m_max_ecmwf_ifs025":  [11.0, 6.6, 10.2],
  "precipitation_sum_icon_seamless":  [0.00, 0.20, 0.00],
  "precipitation_sum_gfs_seamless":   [0.00, 0.00, 0.00],
  "precipitation_sum_ecmwf_ifs025":   [0.00, 0.50, 0.00],
  "weather_code_icon_seamless": [45, 61, 0],
  "weather_code_gfs_seamless":  [3, 3, 0],
  "weather_code_ecmwf_ifs025":  [2, 71, 0]
}
```

Models to start with (global coverage, free): `ecmwf_ifs025`, `gfs_seamless`, `icon_seamless`. Model availability varies by location; the aggregator must tolerate fewer than three models and `null` values.

**Aggregation rules (deterministic, unit-testable):**
| Field | Rule |
|---|---|
| `tempMinC` / `tempMaxC` | Median across models reporting that day |
| `precipitationMm` | Mean of model precipitation sums |
| `precipitationChance` | % of reporting models with `precipitation_sum >= 0.1 mm`, clamped to 5–95 when not unanimous |
| `condition` | Mode of models' WMO code categories; ties broken toward the wetter/more severe category |
| `confidence` | From spread of daily max temp: `<= 2 °C` HIGH, `<= 4 °C` MEDIUM, else LOW; forced to LOW if only 1 model reports |
| `modelsReporting` | Count of models with usable data for that day |

All data is normalized to Celsius/mm internally; unit conversion can come later.

---

## 3. Architecture

```
Controller  →  Service  →  Client (Open-Meteo)   +   Domain (pure aggregation)
    ↑             ↑                                      ↑
  DTOs       caching, mapping                       no Spring, no I/O
```

Package layout:

```
org.revature.nimbus
├── NimbusApplication.java
├── config/            RestClientConfig, CacheConfig
├── web/
│   ├── ForecastController.java
│   ├── LocationController.java
│   ├── GlobalExceptionHandler.java
│   └── dto/           ForecastResponse, DailyForecast, LocationDto, ErrorResponse
├── service/
│   ├── ForecastService.java
│   └── GeocodingService.java
├── client/
│   ├── OpenMeteoForecastClient.java
│   ├── OpenMeteoGeocodingClient.java
│   └── dto/           upstream JSON records (Jackson)
└── domain/
    ├── ForecastAggregator.java   ← pure functions, the heart of the app
    ├── ModelForecast.java
    ├── AggregatedDay.java
    ├── Confidence.java
    └── WmoCode.java              ← code → category + label
```

Key choices:
- **Spring `RestClient`** (not `WebClient`) — synchronous, simple, no reactive learning curve.
- **Java records** for DTOs; no Lombok.
- **Caffeine cache**: geocoding 24 h, forecasts 10 min (key = lat/lon/days/models). Keeps us polite to a free API.
- **Aggregator has zero framework dependencies** so its tests are fast and exhaustive.

Base URLs configurable in `application.yml`, overridden in tests:
```yaml
open-meteo:
  forecast-base-url: https://api.open-meteo.com
  geocoding-base-url: https://geocoding-api.open-meteo.com
```

---

## 4. Public API

### `GET /api/v1/forecast`
Query params (one location form required):
- `city` (e.g. `Charlotte`, `Charlotte, NC`, `Paris, FR`)
- or `lat` + `lon` (both required, validated ranges)
- `days` (default `7`, range `1..16`)

```json
{
  "location": {
    "name": "Charlotte",
    "region": "North Carolina",
    "country": "United States",
    "latitude": 35.2271,
    "longitude": -80.8431,
    "timezone": "America/New_York"
  },
  "generatedAt": "2026-12-18T14:05:00Z",
  "units": { "temperature": "C", "precipitation": "mm" },
  "modelsUsed": ["ecmwf_ifs025", "gfs_seamless", "icon_seamless"],
  "days": [
    {
      "date": "2026-12-18",
      "tempMinC": -1.6,
      "tempMaxC": 10.6,
      "precipitationMm": 0.0,
      "precipitationChance": 5,
      "condition": "Fog",
      "confidence": "HIGH",
      "modelSpreadC": 1.0,
      "modelsReporting": 3
    }
  ]
}
```

### `GET /api/v1/locations?q=char`
Returns up to 5 geocoding matches (id, name, region, country, lat, lon, timezone). Used to disambiguate cities.

### Errors (RFC 9457)
| Case | Status | `type` |
|---|---|---|
| Missing/conflicting location params, bad `days` | 400 | `validation-error` |
| City not found | 404 | `location-not-found` |
| Ambiguous city with no region and >1 strong match | 300/409 → decide: return first match + `alternatives` field | — |
| Upstream timeout / 5xx / rate limited | 502 or 503 | `upstream-error` |
| Unexpected | 500 | `internal-error` |

Decision pending: ambiguous cities. Proposal: return the most likely match and include an `alternatives` array, so the endpoint is never blocked by ambiguity.

### Other
- `GET /actuator/health`
- `GET /swagger-ui.html` (springdoc-openapi)
- `GET /` → tiny static page with a city search box (stretch)

---

## 5. Testing strategy (the SDET part)

| Layer | Tool | What it proves |
|---|---|---|
| Aggregation unit tests | JUnit 5 + AssertJ, parameterized | median/mean/mode, null days, 1-model, ties, spread thresholds, WMO mapping |
| Client contract tests | WireMock + captured JSON fixtures | correct URL/query params, parsing of suffixed fields, error translation |
| Web slice tests | `@WebMvcTest` + `@MockitoBean` | validation rules, status codes, error body shape |
| Integration tests | `@SpringBootTest(RANDOM_PORT)` + WireMock + Rest Assured | full request → upstream stub → aggregated JSON contract |
| Live smoke tests | `@Tag("live")`, excluded from `mvn test` | real Open-Meteo still works; run manually/CI nightly |
| Manual/API regression | Postman collection + environment | demo-friendly checks, optional Newman run |

Test data: save 2–3 real Open-Meteo responses (normal, partial-model, malformed) under `src/test/resources/fixtures/` so contract tests never hit the network.

Maven config: surefire excludes `live` tag by default; `-Dgroups=live` runs them.

---

## 6. Tooling decisions & gaps

- **Spring Boot 3.5.16** (latest 3.5.x). Boot 4.2.1 exists but 3.5 has the most matching tutorials and known-good Rest Assured/WireMock/springdoc combinations. Revisit after v1.
- Java 21 is installed (`21.0.9`).
- **Gap:** `mvn` is not on PATH and the project has no Maven wrapper (`.mvn/` is empty). Fix in Milestone 0 by either installing Maven (`winget install Apache.Maven`) or adding `mvnw`/`mvnw.cmd`. IntelliJ's bundled Maven is a fallback.
- Dependencies to add: `spring-boot-starter-web`, `spring-boot-starter-validation`, `spring-boot-starter-actuator`, `spring-boot-starter-cache`, `com.github.ben-manes.caffeine:caffeine`, `org.springdoc:springdoc-openapi-starter-webmvc-ui`, `spring-boot-starter-test`, `io.rest-assured:rest-assured`, `org.wiremock:wiremock-standalone` (test), `org.assertj:assertj-core` (already via starter-test).
- CI (GitHub Actions) and Dockerfile are stretch, not required for the class.

---

## 7. Milestones

Each milestone ends with a green `mvn test` and a short note in `README.md`. Milestones are worked in order; progress is tracked by the `Status:` line under each heading (`Not started` → `In progress (YYYY-MM-DD)` → `Complete (YYYY-MM-DD)`). Use the `milestone-work` skill to execute the current milestone.

### M0 — Project foundation (~30–45 min)
Status: Complete (2026-12-18)
- Add parent/deps, package structure, `application.yml`, Maven wrapper or local Maven.
- App starts; `/actuator/health` returns UP.
- **Done when:** `mvn test` runs and health test passes.

### M1 — Walking skeleton (~1 h)
Status: Not started
- `GET /api/v1/forecast?city=Charlotte&days=3` returns hardcoded response with correct shape.
- `@WebMvcTest` covers 200 + validation errors for missing location params.
- **Done when:** endpoint contract is locked and tested; no upstream calls yet.

### M2 — Location lookup (~1.5 h)
Status: Not started
- Geocoding client + service + `GET /api/v1/locations?q=`.
- City string parsing (`"Charlotte, NC"`), 404 handling, 24 h cache.
- WireMock contract test with captured geocoding fixture.
- **Done when:** `city` resolves to lat/lon with region/country in the response.

### M3 — Forecast fetch (~2 h)
Status: Not started
- Forecast client builds the multi-model request, parses suffixed fields into `ModelForecast` list.
- Handles nulls, short arrays, unknown model suffixes, timeouts.
- WireMock tests for happy path + partial-model fixture.
- **Done when:** raw per-model data is available to the aggregator.

### M4 — Aggregation (~2 h)
Status: Not started
- Implement `ForecastAggregator` per rules in §2, plus `WmoCode`.
- Exhaustive unit tests; no network.
- Wire into `ForecastService`; endpoint returns real aggregated data.
- **Done when:** integration test with WireMock stubs returns expected median/confidence values.

### M5 — Hardening & docs (~1.5 h)
Status: Not started
- `ProblemDetail` error handling for all cases in §4; upstream error translation.
- Bean validation ranges; cache config; springdoc annotations.
- Postman collection checked in.
- **Done when:** Swagger UI usable; all error paths tested.

### M6 — Test suite completion (~1.5 h)
Status: Not started
- Rest Assured integration suite, live smoke tests behind `live` tag.
- Surefire tag config; README with run instructions and design notes.
- **Done when:** `mvn test` is fully offline and green; `mvn test -Dgroups=live` passes locally.

### Stretch (pick any)
- Hourly forecast + charts, Open-Meteo precipitation probability field per model, unit conversion (`?units=imperial`), static HTML UI, Docker image, GitHub Actions CI, caching metrics, compare ensemble vs. `best_match` accuracy.

---

## 8. Open decisions for you

1. **Name/package:** "Nimbus" + `org.revature.nimbus`, or keep it plain (`org.revature.weather`)?
2. **Temperature units:** Celsius-only for v1, or include `units` query param from day one?
3. **Spring Boot version:** 3.5.16 (recommended) or 4.2.1?
4. **Scope check:** is daily forecast enough, or is hourly needed for the demo?
5. **Maven:** install Maven globally, or commit the wrapper?

---

## 9. Proposed next step

Build **M0 + M1** in one pass: wire up the POM, add the health endpoint and a stubbed `/api/v1/forecast`, and land the first tests. Everything stays offline and inspectable before we touch Open-Meteo.
