# Build report — Build 016

- Version: 1.5.2 (versionCode 16).
- Target: Husband, Run! Android app (`com.pvul.husbandrun`).
- Scope: remove the remaining runtime audio dependency and improve boss/reward event feedback.
- Soft Giggle is bundled locally from the Hugging Face SFXMint CC0 sample set.
- Added dedicated whistle and fanfare sounds for boss arrival and major rewards.
- The built-in music and SFX catalogue is local; no runtime network request is needed for game audio.
- CI, APK/AAB artifacts and physical-device QA: pending.

## Added CC0 sound effects
| Event | Local file | Source sample |
|---|---|---|
| Successful dodge | `soft-giggle.mp3` | Soft Giggle |
| Boss warning | `whistle.mp3` | Instrument Whistle 08 |
| Major success / mission complete | `fanfare.mp3` | Trumpet Fanfare 05 |

Dataset: https://huggingface.co/datasets/flreey/sfxmint-cc0-sound-effects
All selected files are marked CC0-1.0 in the dataset metadata. CI verifies their published SHA-256 checksums.

## Verification
- JavaScript syntax/startup validation: pending.
- Hugging Face MP3 downloads and SHA-256 validation: pending.
- Android debug APK and release AAB: pending.
- Offline audio playback and event-volume check on physical Android device: pending.
