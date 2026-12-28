# Development status

## Build 012 — 1.4.8 (versionCode 12)
Offline sound-effect integration has been committed to source.

- Local CC0 MP3 routing added for jump, landing, collision, slap, glass break, coin, and bonus events.
- Android CI downloads the MP3 files from the Hugging Face dataset and validates their SHA-256 checksums before APK packaging.
- Runtime paths are local Android asset paths; sound playback does not require internet access.
- EFFECTS ON/OFF and existing music/custom music code are preserved.
- Synthesized effects remain available for unmapped events.

## Verification
- GitHub Actions build: pending.
- Hugging Face audio downloads and checksum validation: pending.
- APK artifact: pending.
- Physical-device audio check: pending.
- Airplane-mode/offline check: pending.
- Effects toggle and music regression check: pending.

Do not describe the build as verified or ready to install until GitHub Actions succeeds and the APK artifact is available. Device listening is still required after installation.
