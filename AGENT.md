# Agent Guide

## Scope
- This is a Spring Boot transaction search service using Lucene, JPA/MySQL, security, and shared `home-commons` artifacts.
- The Maven compiler targets Java 25; use the repository wrapper.

## Development
- Build with `./mvnw clean package` and run relevant tests with `./mvnw test`.
- Preserve search/index behavior and API compatibility; add or update tests for query parsing, indexing, and authorization changes.
- Do not use real transaction data in tests, logs, or examples. Keep database and authentication configuration outside the repository.
- Check the service README and existing endpoint implementation before changing search routes or request parameters.