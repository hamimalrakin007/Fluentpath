#!/usr/bin/env python3
"""
FluentPath Companion Python Voice Service
=========================================
Handles all voice-related operations for the FluentPath Android app without Firebase:
  - GET  /health               -> Reports installed Python STT & TTS engines
  - POST /api/voice/transcribe -> Speech-to-Text + acoustic waveform & filler analysis
  - POST /api/voice/synthesize -> Text-to-Speech synthesis (UK / US / AU English accents)
  - POST /api/voice/analyze    -> Full IELTS speaking voice analysis (STT + acoustics + scoring)

Usage:
    python3 python_voice_service/voice_server.py --host 0.0.0.0 --port 8765
"""

from __future__ import annotations

import argparse
import asyncio
import base64
import importlib.util
import json
import math
import os
import re
import shutil
import struct
import subprocess
import tempfile
import wave
from http import HTTPStatus
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
from typing import Any

MAX_PAYLOAD_BYTES = 20 * 1024 * 1024  # 20 MB cap
FILLER_PATTERN = re.compile(
    r"\b(?:um+|uh+|er+|erm+|ah+|like|you know|actually|basically|sort of|kind of)\b",
    re.IGNORECASE,
)

_FASTER_WHISPER_MODEL = None
_OPENAI_WHISPER_MODEL = None


def _has_module(name: str) -> bool:
    return importlib.util.find_spec(name) is not None


def detect_stt_backends() -> list[str]:
    backends: list[str] = []
    if _has_module("faster_whisper"):
        backends.append("faster-whisper")
    if _has_module("whisper"):
        backends.append("openai-whisper")
    if _has_module("speech_recognition"):
        backends.append("SpeechRecognition")
    return backends


def detect_tts_backends() -> list[str]:
    backends: list[str] = []
    if _has_module("edge_tts"):
        backends.append("edge-tts")
    if _has_module("gtts"):
        backends.append("gTTS")
    if _has_module("pyttsx3"):
        backends.append("pyttsx3")
    for binary in ("espeak-ng", "espeak", "say"):
        if shutil.which(binary):
            backends.append(binary)
            break
    return backends


def _convert_to_wav_if_needed(raw_bytes: bytes, mime_type: str, work_dir: str) -> str:
    """Save incoming audio bytes and ensure a 16kHz mono PCM WAV file exists."""
    is_wav = "wav" in mime_type.lower() or raw_bytes[:4] == b"RIFF"
    ext = ".wav" if is_wav else ".m4a"
    input_path = os.path.join(work_dir, f"input{ext}")
    with open(input_path, "wb") as fh:
        fh.write(raw_bytes)

    if is_wav:
        return input_path

    ffmpeg = shutil.which("ffmpeg")
    if not ffmpeg:
        raise RuntimeError(
            "Received non-WAV audio but ffmpeg is not installed. "
            "Record as WAV or install ffmpeg so Python can decode M4A/MP4 audio."
        )
    wav_path = os.path.join(work_dir, "converted.wav")
    proc = subprocess.run(
        [ffmpeg, "-y", "-i", input_path, "-ac", "1", "-ar", "16000", wav_path],
        capture_output=True,
        text=True,
        check=False,
    )
    if proc.returncode != 0 or not os.path.exists(wav_path):
        raise RuntimeError(f"ffmpeg audio conversion failed: {proc.stderr.strip()[:240]}")
    return wav_path


def analyze_wav_acoustics(wav_path: str) -> dict[str, Any]:
    """Compute real duration, RMS loudness, and silence/pause ratio from PCM WAV frames."""
    try:
        with wave.open(wav_path, "rb") as wf:
            sample_rate = wf.getframerate() or 16000
            channels = wf.getnchannels() or 1
            sample_width = wf.getsampwidth() or 2
            frame_count = wf.getnframes()
            duration_sec = round(frame_count / float(sample_rate), 2) if frame_count else 0.0

            if sample_width != 2 or frame_count == 0:
                return {
                    "duration_seconds": duration_sec,
                    "rms_db": -30.0,
                    "pause_ratio": 0.15,
                }

            raw = wf.readframes(frame_count)
            total_samples = len(raw) // 2
            if total_samples == 0:
                return {"duration_seconds": duration_sec, "rms_db": -60.0, "pause_ratio": 1.0}

            # Downsample window analysis in 50ms chunks for pause/silence ratio
            chunk_samples = max(1, int(sample_rate * 0.05) * channels)
            sum_sq = 0.0
            silent_chunks = 0
            total_chunks = 0

            for offset in range(0, total_samples, chunk_samples):
                end = min(total_samples, offset + chunk_samples)
                count = end - offset
                if count <= 0:
                    continue
                slice_bytes = raw[offset * 2 : end * 2]
                samples = struct.unpack(f"<{count}h", slice_bytes)
                chunk_sq = sum(s * s for s in samples)
                sum_sq += chunk_sq
                chunk_rms = math.sqrt(chunk_sq / count) / 32768.0
                if chunk_rms < 0.015:
                    silent_chunks += 1
                total_chunks += 1

            overall_rms = math.sqrt(sum_sq / total_samples) / 32768.0
            rms_db = round(20.0 * math.log10(max(overall_rms, 1e-6)), 1)
            pause_ratio = round(silent_chunks / float(max(total_chunks, 1)), 2)
            return {
                "duration_seconds": duration_sec,
                "rms_db": rms_db,
                "pause_ratio": pause_ratio,
            }
    except Exception:
        return {"duration_seconds": 0.0, "rms_db": -30.0, "pause_ratio": 0.15}


def transcribe_wav(wav_path: str, language_hint: str = "en-GB") -> tuple[str, str]:
    """Transcribe a WAV file using the best available Python STT engine."""
    global _FASTER_WHISPER_MODEL, _OPENAI_WHISPER_MODEL
    short_lang = (language_hint.split("-")[0] if language_hint else "en").lower()

    if _has_module("faster_whisper"):
        from faster_whisper import WhisperModel  # type: ignore

        if _FASTER_WHISPER_MODEL is None:
            model_size = os.environ.get("WHISPER_MODEL_SIZE", "base.en")
            _FASTER_WHISPER_MODEL = WhisperModel(model_size, device="cpu", compute_type="int8")
        segments, _ = _FASTER_WHISPER_MODEL.transcribe(wav_path, language=short_lang, vad_filter=True)
        text = " ".join(seg.text.strip() for seg in segments if seg.text.strip()).strip()
        return text, "faster-whisper"

    if _has_module("whisper"):
        import whisper  # type: ignore

        if _OPENAI_WHISPER_MODEL is None:
            model_size = os.environ.get("WHISPER_MODEL_SIZE", "base.en")
            _OPENAI_WHISPER_MODEL = whisper.load_model(model_size)
        result = _OPENAI_WHISPER_MODEL.transcribe(wav_path, language=short_lang)
        return str(result.get("text", "")).strip(), "openai-whisper"

    if _has_module("speech_recognition"):
        import speech_recognition as sr  # type: ignore

        recognizer = sr.Recognizer()
        with sr.AudioFile(wav_path) as source:
            audio_data = recognizer.record(source)
        try:
            text = recognizer.recognize_google(audio_data, language=language_hint or "en-GB")
            return text.strip(), "SpeechRecognition"
        except sr.UnknownValueError:
            return "", "SpeechRecognition"
        except sr.RequestError as exc:
            raise RuntimeError(f"SpeechRecognition service error: {exc}") from exc

    raise RuntimeError(
        "No Python STT library installed. Run: pip install faster-whisper SpeechRecognition"
    )


def synthesize_tts(text: str, accent: str = "en-GB", rate: float = 1.0) -> tuple[bytes, str, str]:
    """Synthesize spoken English audio using the best available Python TTS backend."""
    clean_text = text.strip()
    if not clean_text:
        raise ValueError("Text to synthesize cannot be empty.")

    norm_accent = accent.lower()
    rate_pct = int(round((max(0.65, min(1.35, rate)) - 1.0) * 100))
    rate_str = f"{rate_pct:+d}%"

    with tempfile.TemporaryDirectory(prefix="fluentpath_tts_") as work_dir:
        if _has_module("edge_tts"):
            import edge_tts  # type: ignore

            voice = (
                "en-US-JennyNeural"
                if "us" in norm_accent
                else "en-AU-NatashaNeural"
                if "au" in norm_accent
                else "en-GB-SoniaNeural"
            )
            out_path = os.path.join(work_dir, "speech.mp3")

            async def _run_edge() -> None:
                communicate = edge_tts.Communicate(clean_text, voice=voice, rate=rate_str)
                await communicate.save(out_path)

            asyncio.run(_run_edge())
            with open(out_path, "rb") as fh:
                return fh.read(), "audio/mpeg", "edge-tts"

        if _has_module("gtts"):
            from gtts import gTTS  # type: ignore

            tld = "com" if "us" in norm_accent else "com.au" if "au" in norm_accent else "co.uk"
            out_path = os.path.join(work_dir, "speech.mp3")
            gTTS(text=clean_text, lang="en", tld=tld, slow=(rate < 0.85)).save(out_path)
            with open(out_path, "rb") as fh:
                return fh.read(), "audio/mpeg", "gTTS"

        if _has_module("pyttsx3"):
            import pyttsx3  # type: ignore

            out_path = os.path.join(work_dir, "speech.wav")
            engine = pyttsx3.init()
            base_rate = engine.getProperty("rate") or 175
            engine.setProperty("rate", int(base_rate * max(0.65, min(1.35, rate))))
            engine.save_to_file(clean_text, out_path)
            engine.runAndWait()
            if os.path.exists(out_path) and os.path.getsize(out_path) > 44:
                with open(out_path, "rb") as fh:
                    return fh.read(), "audio/wav", "pyttsx3"

        for espeak_bin in ("espeak-ng", "espeak"):
            exe = shutil.which(espeak_bin)
            if exe:
                out_path = os.path.join(work_dir, "speech.wav")
                voice_code = "en-us" if "us" in norm_accent else "en-gb"
                wpm = str(int(165 * max(0.65, min(1.35, rate))))
                proc = subprocess.run(
                    [exe, "-v", voice_code, "-s", wpm, "-w", out_path, clean_text],
                    capture_output=True,
                    check=False,
                )
                if proc.returncode == 0 and os.path.exists(out_path):
                    with open(out_path, "rb") as fh:
                        return fh.read(), "audio/wav", espeak_bin

        say_exe = shutil.which("say")
        if say_exe:
            out_path = os.path.join(work_dir, "speech.wav")
            wpm = str(int(175 * max(0.65, min(1.35, rate))))
            proc = subprocess.run(
                [say_exe, "-r", wpm, "--data-format=LEI16@22050", "-o", out_path, clean_text],
                capture_output=True,
                check=False,
            )
            if proc.returncode == 0 and os.path.exists(out_path):
                with open(out_path, "rb") as fh:
                    return fh.read(), "audio/wav", "say"

    raise RuntimeError(
        "No Python TTS backend installed. Run: pip install edge-tts gTTS pyttsx3"
    )


def build_acoustic_analysis(
    transcript: str,
    duration_seconds: float,
    rms_db: float,
    pause_ratio: float,
) -> dict[str, Any]:
    """Compute speech rate, fillers, lexical diversity, and coaching notes in Python."""
    words = re.findall(r"[A-Za-z']+", transcript)
    word_count = len(words)
    unique_words = len({w.lower() for w in words})
    filler_matches = FILLER_PATTERN.findall(transcript)
    filler_count = len(filler_matches)

    effective_dur = duration_seconds if duration_seconds > 0.5 else max(1.0, word_count / 2.2)
    wpm = int(round((word_count / effective_dur) * 60.0)) if word_count > 0 else 0
    lexical_ratio = round(unique_words / float(max(word_count, 1)), 2)

    notes: list[str] = []
    if wpm == 0:
        notes.append("Speech pace could not be measured cleanly; speak steadily near the mic.")
    elif wpm < 105:
        notes.append(f"Measured pace was {wpm} WPM (deliberate); aim for 120–150 WPM for stronger IELTS fluency.")
    elif wpm > 175:
        notes.append(f"Measured pace was {wpm} WPM (fast); add brief clause pauses for clearer articulation.")
    else:
        notes.append(f"Steady IELTS speaking pace at {wpm} WPM.")

    if pause_ratio > 0.35:
        notes.append(f"Silence/pause ratio was {int(pause_ratio * 100)}% — bridge ideas with discourse markers instead of long pauses.")
    else:
        notes.append(f"Controlled pause ratio ({int(pause_ratio * 100)}%) with clear audio energy ({rms_db:.0f} dBFS).")

    if filler_count >= 3:
        notes.append(f"Detected {filler_count} hesitation fillers; replace fillers with crisp transitional phrases.")

    def _clamp_half(val: float) -> float:
        return round(max(4.0, min(9.0, val)) * 2.0) / 2.0

    fluency_est = _clamp_half(
        6.5
        + (0.5 if 115 <= wpm <= 165 else -0.5 if wpm < 90 else 0.0)
        - min(1.5, filler_count * 0.25)
        - (0.5 if pause_ratio > 0.4 else 0.0)
    )
    lexical_est = _clamp_half(5.5 + min(2.0, lexical_ratio * 2.4) + (0.5 if word_count >= 45 else 0.0))
    pronunciation_est = _clamp_half(6.5 + (0.5 if -28.0 <= rms_db <= -8.0 and pause_ratio <= 0.3 else -0.5 if rms_db < -42.0 else 0.0))
    grammar_est = _clamp_half(6.0 + (0.5 if word_count >= 35 else 0.0))

    return {
        "word_count": word_count,
        "words_per_minute": wpm,
        "filler_count": filler_count,
        "pause_ratio": pause_ratio,
        "rms_db": rms_db,
        "lexical_diversity": lexical_ratio,
        "acoustic_notes": " ".join(notes),
        "fluency_band": fluency_est,
        "lexical_band": lexical_est,
        "grammar_band": grammar_est,
        "pronunciation_band": pronunciation_est,
    }


class VoiceRequestHandler(BaseHTTPRequestHandler):
    server_version = "FluentPathPythonVoice/1.0"

    def log_message(self, format: str, *args: Any) -> None:
        print(f"[PythonVoice] {self.address_string()} - {format % args}")

    def _send_json(self, status: int, payload: dict[str, Any]) -> None:
        body = json.dumps(payload).encode("utf-8")
        self.send_response(status)
        self.send_header("Content-Type", "application/json; charset=utf-8")
        self.send_header("Content-Length", str(len(body)))
        self.end_headers()
        self.wfile.write(body)

    def _read_json_body(self) -> dict[str, Any]:
        length = int(self.headers.get("Content-Length", "0"))
        if length <= 0:
            return {}
        if length > MAX_PAYLOAD_BYTES:
            raise ValueError("Payload exceeds 20 MB voice upload limit.")
        raw = self.rfile.read(length)
        return json.loads(raw.decode("utf-8"))

    def do_GET(self) -> None:
        if self.path.rstrip("/") == "/health":
            self._send_json(
                HTTPStatus.OK,
                {
                    "status": "ok",
                    "service": "FluentPath Python Voice Service",
                    "stt_backends": detect_stt_backends(),
                    "tts_backends": detect_tts_backends(),
                },
            )
            return
        self._send_json(HTTPStatus.NOT_FOUND, {"error": f"Unknown endpoint: {self.path}"})

    def do_POST(self) -> None:
        path = self.path.rstrip("/")
        try:
            data = self._read_json_body()
            if path == "/api/voice/transcribe":
                self._handle_transcribe(data)
            elif path == "/api/voice/synthesize":
                self._handle_synthesize(data)
            elif path == "/api/voice/analyze":
                self._handle_analyze(data)
            else:
                self._send_json(HTTPStatus.NOT_FOUND, {"error": f"Unknown endpoint: {path}"})
        except ValueError as exc:
            self._send_json(HTTPStatus.BAD_REQUEST, {"error": str(exc)})
        except Exception as exc:
            self._send_json(HTTPStatus.INTERNAL_SERVER_ERROR, {"error": str(exc)})

    def _handle_transcribe(self, data: dict[str, Any]) -> None:
        audio_b64 = str(data.get("audio_base64", "")).strip()
        if not audio_b64:
            raise ValueError("Missing 'audio_base64' field.")
        mime_type = str(data.get("mime_type", "audio/wav"))
        language = str(data.get("language", "en-GB"))
        raw_bytes = base64.b64decode(audio_b64)

        with tempfile.TemporaryDirectory(prefix="fluentpath_stt_") as work_dir:
            wav_path = _convert_to_wav_if_needed(raw_bytes, mime_type, work_dir)
            acoustics = analyze_wav_acoustics(wav_path)
            transcript, engine = transcribe_wav(wav_path, language_hint=language)
            summary = build_acoustic_analysis(
                transcript=transcript,
                duration_seconds=acoustics["duration_seconds"],
                rms_db=acoustics["rms_db"],
                pause_ratio=acoustics["pause_ratio"],
            )
            self._send_json(
                HTTPStatus.OK,
                {
                    "transcript": transcript,
                    "engine": engine,
                    "duration_seconds": acoustics["duration_seconds"],
                    **summary,
                },
            )

    def _handle_synthesize(self, data: dict[str, Any]) -> None:
        text = str(data.get("text", "")).strip()
        accent = str(data.get("accent", "en-GB"))
        rate = float(data.get("rate", 1.0))
        audio_bytes, mime_type, engine = synthesize_tts(text=text, accent=accent, rate=rate)
        self.send_response(HTTPStatus.OK)
        self.send_header("Content-Type", mime_type)
        self.send_header("X-Voice-Engine", engine)
        self.send_header("Content-Length", str(len(audio_bytes)))
        self.end_headers()
        self.wfile.write(audio_bytes)

    def _handle_analyze(self, data: dict[str, Any]) -> None:
        audio_b64 = str(data.get("audio_base64", "")).strip()
        mime_type = str(data.get("mime_type", "audio/wav"))
        language = str(data.get("language", "en-GB"))
        typed_text = str(data.get("typed_text", "")).strip()
        duration_hint = float(data.get("duration_seconds", 0))

        engine = "text-only"
        acoustics = {"duration_seconds": duration_hint, "rms_db": -22.0, "pause_ratio": 0.14}
        transcript = typed_text

        if audio_b64:
            raw_bytes = base64.b64decode(audio_b64)
            with tempfile.TemporaryDirectory(prefix="fluentpath_analyze_") as work_dir:
                wav_path = _convert_to_wav_if_needed(raw_bytes, mime_type, work_dir)
                acoustics = analyze_wav_acoustics(wav_path)
                transcript, engine = transcribe_wav(wav_path, language_hint=language)
                if not transcript and typed_text:
                    transcript = typed_text

        summary = build_acoustic_analysis(
            transcript=transcript,
            duration_seconds=acoustics["duration_seconds"] or duration_hint,
            rms_db=acoustics["rms_db"],
            pause_ratio=acoustics["pause_ratio"],
        )
        self._send_json(
            HTTPStatus.OK,
            {
                "transcript": transcript,
                "engine": engine,
                "duration_seconds": acoustics["duration_seconds"] or duration_hint,
                **summary,
            },
        )


def main() -> None:
    parser = argparse.ArgumentParser(description="FluentPath Python Voice Service")
    parser.add_argument("--host", default=os.environ.get("VOICE_SERVER_HOST", "0.0.0.0"))
    parser.add_argument("--port", type=int, default=int(os.environ.get("VOICE_SERVER_PORT", "8765")))
    args = parser.parse_args()

    stt = detect_stt_backends()
    tts = detect_tts_backends()
    print(f"FluentPath Python Voice Service listening on http://{args.host}:{args.port}")
    print(f"  STT backends detected: {stt or ['none — install faster-whisper or SpeechRecognition']}")
    print(f"  TTS backends detected: {tts or ['none — install edge-tts, gTTS, or pyttsx3']}")

    server = ThreadingHTTPServer((args.host, args.port), VoiceRequestHandler)
    try:
        server.serve_forever()
    except KeyboardInterrupt:
        print("\nShutting down FluentPath Python Voice Service.")
    finally:
        server.server_close()


if __name__ == "__main__":
    main()
