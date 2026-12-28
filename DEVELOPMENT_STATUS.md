# Development status

## Build 014 — 1.5.0 (versionCode 14)
Full background-music replacement is implemented in source.

- Five CC0 OGG tracks are configured: one menu theme and four selectable gameplay tracks.
- Music is loaded from local Android assets; no runtime network connection is required for background music.
- Independent music and SFX volume sliders persist their values locally.
- Existing custom music import, sound effects, gameplay and progression are preserved.
- The Soft Giggle dodge effect remains streamed from SFXMint and currently requires internet access.

## Verification
- Source changes: committed in `0343b423e2016d08ef177fcaa031d7e09b6fe982`.
- Hugging Face audio downloads and OGG signature/size checks: passed in GitHub Actions run 147.
- JavaScript syntax/startup validation: passed in GitHub Actions run 147.
- Android debug APK and release AAB: built and uploaded successfully in GitHub Actions run 147.
- Physical-device audio quality and loop check: pending.
- Volume slider persistence and custom music regression: pending.
- Full offline audio check: pending (Soft Giggle is still remote).

Do not describe Build 014 as verified or ready to install until GitHub Actions succeeds and both expected artifacts are confirmed. Device listening is still required.
