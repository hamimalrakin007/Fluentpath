# FluentPath Python Voice Service

Standalone Python script that powers all voice-related operations for the FluentPath Android app (Speech-to-Text transcription, Text-to-Speech synthesis with UK/US/AU accents, and acoustic fluency/pronunciation analysis) with zero Firebase dependency.

## Quick Start

```bash
cd python_voice_service
python3 -m venv .venv
source .venv/bin/activate
pip install -r requirements.txt
python3 voice_server.py
```

By default the server listens on `http://0.0.0.0:8765`, which the Android Emulator reaches automatically via `http://10.0.2.2:8765`.

## Endpoints

- `GET /health` — Check installed STT & TTS backends
- `POST /api/voice/transcribe` — Transcribe WAV/M4A voice clips and return acoustic metrics
- `POST /api/voice/synthesize` — Synthesize spoken English audio (`en-GB`, `en-US`, `en-AU`)
- `POST /api/voice/analyze` — Transcribe + compute WPM, pause ratio, filler count, and pronunciation notes
