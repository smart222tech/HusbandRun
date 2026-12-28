# Development status

## Build 012 — 1.4.8 (versionCode 12)
Offline sound-effect integration has been committed to source.

- Local SFXMint MP3 routing added for jump, landing, collision, slap, coin, and bonus events.
- Android CI downloads the CC0 MP3 files into `app/src/main/assets/audio/` before building the APK.
- Runtime paths are local asset paths; sound playback does not require internet access.
- EFFECTS ON/OFF and existing music/custom music code are preserved.
- Synthesized effects remain available for unmapped events.

## Verification
- GitHub Actions build: pending.
- APK artifact: pending.
- Physical-device audio check: pending.
- Airplane-mode/offline check: pending.
- Effects toggle and music regression check: pending.

Do not describe the build as verified or ready to install until GitHub Actions succeeds and the APK artifact is available. Device listening is still required after installation.
