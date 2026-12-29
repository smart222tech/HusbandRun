# Husband, Run! (MuzhBegi)

A colorful anime/chibi comedy endless-runner for Android by PVUL.

## Repository map
- `app/src/main/assets/index.html` — HTML5 Canvas game, UI, animation, gameplay, and audio routing.
- `app/src/main/assets/audio/` — CC0 MP3 sound effects and OGG background music bundled into the Android app for offline playback during CI builds.
- `app/src/main/java/com/pvul/husbandrun/MainActivity.kt` — Android WebView host.
- `app/build.gradle.kts` — application ID, SDK levels, and version.
- `docs/ROADMAP.md` — product roadmap and acceptance criteria.
- `.github/workflows/android.yml` — Android debug APK/AAB build and offline audio asset bundling.
- `AUDIO_CREDITS.md` — music and sound-effect source/licensing notes.
- `CHANGELOG.md` — repository changes.

## Android configuration
- Application ID: `com.pvul.husbandrun`
- Version name: `1.5.2`
- Version code: `16`
- minSdk: 24
- targetSdk: 36
- compileSdk: 36

## Build 016 — 1.5.2 — Offline SFX and event feedback
- Bundled Soft Giggle locally from the Hugging Face SFXMint CC0 sample set; no runtime network request is needed for the dodge reaction.
- Added dedicated whistle and fanfare cues for boss warnings, mission completion and major success events.
- Verified MP3 assets against published SHA-256 checksums during CI.

## Build 015 — 1.5.1 — Visual polish and readable pacing
- Reduced camera zoom and adjusted the speed curve for a more readable run.
- Increased obstacle spacing and added an always-on approach cue with action and estimated time-to-contact.
- Improved HUD contrast, background depth and character motion accents.
- Preserved the music system and existing gameplay progression.

## Build 014 — 1.5.0 — Full music replacement
- Replaced all ten procedurally synthesized background-music loops with five real, locally bundled OGG compositions from Hugging Face.
- Added a calm menu theme plus four selectable gameplay tracks.
- Added independent persistent music and SFX volume sliders.
- Preserved custom music import, track cycling, music/effects toggles, gameplay and existing sound-effect mappings.
- Background music is loaded from local Android assets; it does not require internet access during play.
- The selected tracks are CC0 1.0 assets. See `AUDIO_CREDITS.md`.

## Build and verification
- Build 016 / version 1.5.2 passed GitHub Actions run 152; debug APK and release AAB artifacts were uploaded.
- Build 015 / version 1.5.1 passed GitHub Actions run 150; both debug APK and release AAB artifacts were uploaded.
- GitHub Actions workflow: `.github/workflows/android.yml`.
- CI validates the JavaScript, downloads the selected CC0 MP3/OGG files from Hugging Face, checks their signatures and sizes, builds the debug APK and release AAB, and uploads artifacts.
- A successful workflow run is required before calling the APK/AAB ready.
- Physical-device listening, offline playback, visual quality and gameplay balance remain separate QA steps.

## Next steps
1. Install the latest successful Build 016 APK and listen to all four gameplay tracks and the menu theme.
2. Check independent volume sliders and persistence after app restart.
3. Verify Soft Giggle, whistle and fanfare with EFFECTS ON/OFF and airplane mode enabled.
4. Continue the visual polish, obstacle readability, animation and gameplay-balance milestone.
5. Check release signing and Play Console requirements separately.
