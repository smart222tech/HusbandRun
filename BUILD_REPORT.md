# Build report — Build 016

- Version: 1.5.2 (versionCode 16).
- Target: Husband, Run! Android app (`com.pvul.husbandrun`).
- Scope: remove the remaining runtime audio dependency and improve boss/reward event feedback.
- Soft Giggle is bundled locally from the Hugging Face SFXMint CC0 sample set.
- Added dedicated whistle and fanfare sounds for boss arrival and major rewards.
- The built-in music and SFX catalogue is local; no runtime network request is needed for game audio.
- CI: passed in GitHub Actions run 152.
- Debug APK artifact: `HusbandRun-debug-apk`, 6,381,360 bytes.
- Release AAB artifact: `HusbandRun-release-aab`, 6,197,678 bytes.
- Physical-device audio QA: pending.

## Added CC0 sound effects
| Event | Local file | Source sample |
|---|---|---|
| Successful dodge | `soft-giggle.mp3` | Soft Giggle |
| Boss warning | `whistle.mp3` | Instrument Whistle 08 |
| Major success / mission complete | `fanfare.mp3` | Trumpet Fanfare 05 |

Dataset: https://huggingface.co/datasets/flreey/sfxmint-cc0-sound-effects
All selected files are marked CC0-1.0 in the dataset metadata. CI verifies their published SHA-256 checksums.

## Verification
- JavaScript syntax/startup validation: passed in GitHub Actions run 152.
- Hugging Face MP3 downloads and SHA-256 validation: passed in GitHub Actions run 152.
- Android debug APK and release AAB: built and uploaded successfully.
- Offline audio playback and event-volume check on physical Android device: pending.
