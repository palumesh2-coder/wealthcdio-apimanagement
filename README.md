# Traffic Controller API

## Overview
This project implements a traffic light state machine using Spring Boot, PostgreSQL, scheduler, and REST APIs.

## Features
- Auto cycling of traffic lights
- Pause/Resume endpoints
- Manual override
- History tracking

## Tech Stack
- Java 17
- Spring Boot
- PostgreSQL
- JPA/Hibernate

## Setup
1. Clone repo
2. Configure `application.yml`
3. Run database migrations or create schema
4. Start app

## API Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST /api/intersections | Create intersection |
| GET /api/intersections/{id} | Get state |
| POST /api/intersections/{id}/pause | Pause |
| POST /api/intersections/{id}/resume | resume |
| POST /api/intersections/{id}/next | next |
| POST /api/intersections/{id}/history | history |
