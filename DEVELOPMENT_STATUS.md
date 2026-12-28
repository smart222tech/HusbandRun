# Development status

## Build 014 — 1.5.0 (versionCode 14)
Full background-music replacement is implemented in source.

- Five CC0 OGG tracks are configured: one menu theme and four selectable gameplay tracks.
- Music is loaded from local Android assets; no runtime network connection is required for background music.
- Independent music and SFX volume sliders persist their values locally.
- Existing custom music import, sound effects, gameplay and progression are preserved.
- The Soft Giggle dodge effect remains streamed from SFXMint and currently requires internet access.

## Verification
- Source changes: prepared for CI.
- Hugging Face audio downloads and OGG signature/size checks: pending.
- JavaScript syntax/startup validation: pending.
- Android debug APK and release AAB: pending.
- Physical-device audio quality and loop check: pending.
- Volume slider persistence and custom music regression: pending.
- Full offline audio check: pending (Soft Giggle is still remote).

Do not describe Build 014 as verified or ready to install until GitHub Actions succeeds and both expected artifacts are confirmed. Device listening is still required.
