# Real-time Speech to Text

Spring Boot + PostgreSQL + faster-whisper (open source). Hindi/English mixed speech is transcribed live over WebSocket; transcripts are stored in PostgreSQL and managed from a CRUD dashboard.

## Run
    docker compose up --build
Open http://localhost:8080 (first start downloads the Whisper "small" model, ~500 MB).

## REST API
- GET /api/transcriptions
- GET /api/transcriptions/{id}
- POST /api/transcriptions
- PUT /api/transcriptions/{id}
- DELETE /api/transcriptions/{id}

WebSocket: /ws/transcribe (binary audio segments in, JSON text out)

Note: microphone access requires HTTPS on any non-localhost URL.
