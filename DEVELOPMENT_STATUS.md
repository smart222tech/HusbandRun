# Development status

## Build 016 — 1.5.2 (versionCode 16)
Offline sound effects and event feedback are implemented in source.

- Soft Giggle is downloaded from the Hugging Face SFXMint CC0 sample dataset and bundled locally.
- Removed the direct SFXMint runtime URL; built-in audio playback no longer needs a network connection.
- Added a referee whistle for boss arrival and a trumpet fanfare for major success and mission completion.
- CI verifies all selected MP3 files against SHA-256 checksums.
- GitHub Actions run 152: success.
- Debug APK artifact: `HusbandRun-debug-apk`, 6,381,360 bytes.
- Release AAB artifact: `HusbandRun-release-aab`, 6,197,678 bytes.
- Physical-device audio QA: pending.

## Build 015 — 1.5.1 (versionCode 15)
- Camera zoom reduced from 0.70 to 0.64 for a wider playfield.
- Speed progression reduced and capped at 320 world units per second.
- Minimum obstacle spacing increased; warning cues show the action and estimated time-to-contact.
- HUD contrast, background depth and running motion accents improved.
- GitHub Actions run 150 succeeded; debug APK and release AAB were uploaded.
- Physical-device visual/readability and pacing QA remains pending.

## Build 014 — 1.5.0 (versionCode 14)
- Five CC0 OGG tracks, including a separate menu theme and four gameplay tracks.
- Independent persistent music and SFX volume controls.
- Hugging Face audio download, JavaScript validation, APK and AAB all passed in GitHub Actions run 147.
- Physical-device listening and volume persistence QA remain pending.
