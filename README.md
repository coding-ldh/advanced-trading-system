# US Signals Desk

Trump-focused US equity news and social monitoring platform.

This repo is now structured as a three-service MVP:

- `apps/api`: Java + Spring Boot for feed APIs, filtering, ranking, and summary aggregation
- `apps/collector`: Python collector for crawling, normalization, and snapshot generation
- `apps/web`: Next.js + TypeScript for the analyst-facing monitoring interface

## Why this stack

For this product, Java is the better choice for the main backend service:

- stable service layer for APIs, auth, persistence, scheduling, and deployment
- strong fit for Dockerized backend services
- easier long-term extension into Postgres, Redis, Kafka, and internal jobs

TypeScript stays on the Web side because it is a better fit for:

- a responsive dashboard
- filters, search, detail views, and operator workflows
- long-term maintainability for front-end code

Python stays on the collector side because it is a better fit for:

- source adapters and crawling workflows
- HTML/API normalization and text cleanup
- later expansion into browser automation, NLP, and enrichment

## Repo layout

```text
apps/
  api/
    src/main/java/...  Spring Boot API, connectors, services, DTOs
    Dockerfile         backend container image
  collector/
    collector/         Python connectors and snapshot pipeline
    Dockerfile         collector container image
  web/
    app/               Next.js app router UI
    lib/               shared API and demo loaders
```

## V1 scope

First version includes:

- news aggregation
- social monitoring for X and Truth Social
- a Web interface with:
  - feed timeline
  - live source filters
  - Trump-first mode toggle
  - search
  - watchlists
  - top mentioned symbols
  - collector source health

## Unified feed item

All sources normalize into one structure:

```json
{
  "id": "truth-1",
  "kind": "social",
  "source": "truth-social",
  "platform": "Truth Social",
  "title": "Primary account post drives immediate pickup across election-watch lists",
  "body": "A fresh post from Trump's Truth Social orbit is being reposted into market and political monitoring groups.",
  "author": "@realDonaldTrump",
  "url": "https://truthsocial.com/...",
  "publishedAt": "2026-03-30T10:00:00.000Z",
  "symbols": ["DJT", "RUM"],
  "entities": ["Donald Trump", "campaign messaging"],
  "engagement": 2240,
  "trumpScore": 100,
  "sentiment": "positive"
}
```

## API endpoints

The Spring Boot layer exposes:

- `GET /api/v1/health`
- `GET /api/v1/feed?source=all|news|x|truth-social&only_trump=true|false&search=...`
- `GET /api/v1/summary`
- `GET /api/v1/watchlists`
- `GET /api/v1/dashboard`

## Docker development

Your local machine currently has Java 8, which is too old for Spring Boot 3.
This repo is therefore set up to run the backend through Docker by default.

```bash
docker compose up --build
```

After startup:

- Web: `http://localhost:3000`
- API: `http://localhost:8080/api/v1/health`
- Collector writes snapshots into a shared Docker volume mounted at `/data`

## Local development without Docker

### API

```bash
cd apps/api
mvn spring-boot:run
```

### Web

```bash
cd apps/web
npm install
npm run dev
```

Set `NEXT_PUBLIC_API_BASE_URL=http://localhost:8080`.

### Collector

```bash
cd apps/collector
python3 -m collector.main
```

## Practical note on X / Truth Social

These two sources should be treated as replaceable connectors, not hard-wired scrapers.

Recommended order:

1. official API if available and commercially acceptable
2. compliant third-party provider
3. browser automation / HTML capture as a fallback

That keeps the system stable when source policies or page structures change.

## Backend notes

- the Python collector produces a normalized snapshot file
- the Java API reads that snapshot and exposes query/filter endpoints
- all sources normalize into one `FeedItem`
- feed ranking uses Trump relevance, recency, and engagement
- if the collector snapshot is absent, the API falls back to seeded items so the app still boots

## Implemented core features

- Python collector adapters for `news`, `x`, and `truth-social`
- normalized feed snapshot with per-source collection status
- Java endpoints for:
  - filtered feed
  - summary
  - watchlists
  - dashboard payload
- Web UI for:
  - source filter
  - text search
  - Trump-only toggle
  - feed rendering
  - watchlists
  - source freshness/status

## Next implementation steps

- replace mock connectors with real source clients
- add Postgres persistence
- add Redis-backed queueing and dedupe
- add account watchlists, keyword watchlists, and alerting
- add entity extraction and ticker impact scoring
