# Document Versioning Module with Spring Boot and MongoDB

This is a small pet-project demonstrating hybrid persistence:
- Main documents stored in PostgreSQL (relational).
- Version history stored in MongoDB (document-oriented) for flexible, fast versioning.

## Features
- Create/update main document → automatically saves a new version in MongoDB (dual write).
- Retrieve full version history for a document.
- Get specific version.
- Simple diff between two versions.
- Indexes for fast queries on `documentId` and `version`.
- Uses Java 21, Spring Boot 3, Spring Data JPA + MongoDB.

## Tech Stack
- Java 21
- Spring Boot 3.3+
- Spring Data JPA (PostgreSQL)
- Spring Data MongoDB
- Lombok
- PostgreSQL + MongoDB (local or Docker)

## Setup
1. Run PostgreSQL and MongoDB (e.g., via Docker):
   ```yaml
   # docker-compose.yml
   services:
     postgres:
       image: postgres:16
       environment:
         POSTGRES_DB: docsdb
         POSTGRES_USER: postgres
         POSTGRES_PASSWORD: password
       ports: ["5432:5432"]
     mongo:
       image: mongo:7
       ports: ["27017:27017"]