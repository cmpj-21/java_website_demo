# Java Website Demo

A simple HTTP server built in Java that serves a JSON response to a frontend.

## How to Run

### 1. Manual Compilation
```powershell
javac Main.java
java Main
```
The server will start running on port `8081`.

### 2. Open the Frontend
Simply open `index.html` in your browser. The frontend will communicate with the Java server.

---

## Running with Docker

If you have Docker installed, you can run the entire backend without needing a local Java environment.

### 1. Build and Run
```powershell
docker compose up --build
```

### 2. Stop
```powershell
docker compose down
```

## Features
- Minimalist Java HTTP Server using `com.sun.net.httpserver`.
- Dockerized setup for cross-platform deployment.
- JSON API endpoint (`/hello`).
- Vanilla HTML/JS frontend.