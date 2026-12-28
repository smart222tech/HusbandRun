# Development status

## Build 015 — 1.5.1 (versionCode 15)
Visual polish and readable pacing are implemented in source.

- Camera zoom reduced from 0.70 to 0.64 for a wider playfield.
- Speed progression reduced and capped at 320 world units per second.
- Minimum obstacle spacing increased; the warning cue now appears before the collision line with an action prompt and estimated time-to-contact.
- HUD contrast, background depth and running motion accents improved.
- Build 014 music replacement is preserved.

## Build 014 — 1.5.0 (versionCode 14)
- Five CC0 OGG tracks, including a separate menu theme and four gameplay tracks.
- Independent persistent music and SFX volume controls.
- Hugging Face audio download, JavaScript validation, APK and AAB all passed in GitHub Actions run 147.
- Physical-device listening and volume persistence QA remain pending.
- Soft Giggle dodge effect still streams from SFXMint and requires internet access.

## Build 015 verification
- CI workflow run: 150 — success.
- Debug APK artifact: `HusbandRun-debug-apk`, 6,285,928 bytes.
- Release AAB artifact: `HusbandRun-release-aab`, 6,101,648 bytes.
- JavaScript syntax/startup validation: passed in GitHub Actions run 150.
- Android debug APK and release AAB: built and uploaded in GitHub Actions run 150.
- Physical-device visual/readability and pacing QA: pending.
- Check music playback and volume controls have not regressed.
