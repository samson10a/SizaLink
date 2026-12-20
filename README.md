# SizaLink — Civic Intelligence Platform

**Founder / original project developer:** Mosa Nkuna  
**Build identifier:** SL-2026-001  
**Version:** 1.0.0  
**Tagline:** Connecting Communities. Powering Accountability.

## Overview
SizaLink is a Java + HTML/Spring Boot prototype for community service-delivery reporting, report tracking and experimental civic analytics. The initial pilot context is Mashemong, Hammanskraal, South Africa, but the area field is configurable.

## Technology
- Java 21
- Spring Boot 3.4.5
- Spring MVC + Thymeleaf (HTML templates)
- Spring Data JPA
- H2 file database
- Maven

## Run locally
1. Install JDK 21 and Maven.
2. In this folder, run `mvn spring-boot:run`.
3. Open `http://localhost:8080`.

The H2 console is available at `http://localhost:8080/h2-console`.
JDBC URL: `jdbc:h2:file:./data/sizalink` | User: `sa` | Password: blank.

## Features
- Submit a service-delivery report.
- Generate a SIZA reference code.
- Track report status using the reference.
- Experimental SizaPriority score (severity 30%, estimated impact 30%, duration 20%, safety risk 20%).
- Experimental Community Service Pressure Index.
- Responsive light and dark themes with saved browser preference.
- Founder identity, copyright notice and build watermark.

## Important limitations before public launch
- The admin status update route is a demo route without authentication. Do not deploy publicly until proper authentication, authorisation, CSRF protection and audit logging are implemented.
- The current possible-duplicate check is deliberately simple and must be replaced with a tested similarity model before relying on it.
- The index and priority weights are experimental, not validated measures or official municipal ratings.
- Add input validation, rate limiting, privacy notices, consent, data retention controls, backups and secure production database configuration.
- This prototype does not automatically submit reports to a municipality.

## Ownership and third-party software
Original project materials are attributed to Mosa Nkuna in source headers and `NOTICE.md`. Spring Boot, Thymeleaf, H2 and other dependencies are third-party components under their respective licences; see their official licence terms. This notice does not claim ownership of third-party code.

## Build identity
`SL-2026-001` is the project's release/build label, not a secret credential or proof of ownership by itself. For provenance, maintain a private Git repository, dated commits, signed release tags and archived SHA-256 manifests. Never embed a private signing key in this application.
