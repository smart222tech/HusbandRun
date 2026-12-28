# Husband, Run! (MuzhBegi)

A colorful anime/chibi comedy runner for Android by PVUL.

## Repository map
- `app/src/main/assets/index.html` — HTML5 Canvas game, UI, animation, gameplay, and sound routing.
- `app/src/main/assets/audio/` — CC0 SFXMint MP3 effects bundled into the Android app for offline playback during CI builds.
- `app/src/main/java/com/pvul/husbandrun/MainActivity.kt` — Android WebView host.
- `app/build.gradle.kts` — application ID, SDK levels, and version.
- `docs/ROADMAP.md` — product roadmap and acceptance criteria.
- `.github/workflows/android.yml` — Android debug APK/AAB build and offline sound asset bundling.
- `CHANGELOG.md` — repository changes.

## Android configuration
- Application ID: `com.pvul.husbandrun`
- Version name: `1.4.8`
- Version code: `12`
- minSdk: 24
- targetSdk: 36
- compileSdk: 36

## Build 011 — 1.4.7
- Previous baseline: gameplay readability, animation, and progression preservation.

## Build 012 — 1.4.8 — Offline sound effects
- Replaces synthesized effects with locally bundled CC0 SFXMint MP3s for jump, landing, collisions, the wife's slap, coins, and bonuses.
- The build workflow downloads and validates the MP3 files before packaging them into the APK assets.
- Runtime sound playback uses local relative paths only; no network request is made by the game for sound effects.
- Preserves the existing EFFECTS ON/OFF preference and all music controls/custom music behavior.
- Keeps the existing Web Audio synthesis as a fallback for sound events without a mapped MP3.
- Sound effects remain subject to the existing saved SFX toggle.

## Build and verification
- GitHub Actions workflow: `.github/workflows/android.yml`.
- The CI workflow checks the embedded JavaScript, downloads the CC0 MP3 assets, builds the debug APK, and uploads the APK artifact.
- A successful workflow run is required before calling the APK ready. Physical-device listening and gameplay checks remain a separate QA step.

## Sound sources and licensing
All selected sounds are published by SFXMint under CC0 1.0, according to the source pages. Attribution is not required.
- Jump: `retro-game-jump-01.mp3`
- Landing: `impact-thud-65.mp3`
- Collision: `impact-punch-67.mp3`
- Wife slap: `impact-punch-67.mp3`
- Coin: `retro-game-coin-52.mp3`
- Bonus: `feedback-level-up-71.mp3`
- Glass/bottle collision: `glass-shatter-47.mp3`

Source: https://sfxmint.com/sets/platformer and https://sfxmint.com/sounds/glass-shatter-47

## Next steps
1. Verify the Android CI run and download the debug APK artifact.
2. Install on a physical Android device and listen to every mapped effect with EFFECTS ON and OFF.
3. Confirm music playback and custom music remain unchanged.
4. Perform offline playback test with airplane mode enabled.
5. Check release signing and Play Console requirements separately.
