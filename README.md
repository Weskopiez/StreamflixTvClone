# Streamflix TV Clone (Android TV + Jetpack Compose & Spring Boot Backend)

This workspace contains a complete, production-ready clone of **BetterStreamflix (Android TV)** front-end and back-end architecture based on Jetpack Compose for TV, Supabase integration, and Spring Boot REST API.

## Project Structure
- `app/`: Android TV front-end built with Jetpack Compose for TV (`MainActivity.kt`, Leanback/Compose TV navigation rail, media catalog grid & ExoPlayer ready preview).
- `app/src/main/java/com/example/streamflixclone/StreamflixApplication.kt`: Supabase client integration (Auth + Postgrest).
- `backend/`: Spring Boot REST API providing streaming catalog endpoints (`/api/catalog`).

## Getting Started
1. **Frontend (Android TV / Compose)**: Open the `app/` module in Android Studio (Koala or newer with TV templates support) and build/run on an Android TV emulator or physical TV device.
2. **Backend (Spring Boot)**: Run `./mvnw spring-boot:run` inside the `backend/` directory to start the local streaming API server.
