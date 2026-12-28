# Husband, Run! (MuzhBegi)

A colorful anime/chibi comedy runner for Android by PVUL.

## Repository map
- `app/src/main/assets/index.html` — HTML5 Canvas game, UI, animation, gameplay, and sound routing.
- `app/src/main/assets/audio/` — CC0 MP3 effects bundled into the Android app for offline playback during CI builds.
- `app/src/main/java/com/pvul/husbandrun/MainActivity.kt` — Android WebView host.
- `app/build.gradle.kts` — application ID, SDK levels, and version.
- `docs/ROADMAP.md` — product roadmap and acceptance criteria.
- `.github/workflows/android.yml` — Android debug APK/AAB build and offline sound asset bundling.
- `CHANGELOG.md` — repository changes.

## Android configuration
- Application ID: `com.pvul.husbandrun`
- Version name: `1.4.9`
- Version code: `13`
- minSdk: 24
- targetSdk: 36
- compileSdk: 36

## Build 013 — 1.4.9 — Soft dodge reaction
- Adds SFXMint Soft Giggle (CC0 1.0) for successful airborne dodges, played at volume 0.58.\n- Uses real CC0 MP3 assets from the Hugging Face dataset `flreey/sfxmint-cc0-sound-effects`.
- Adds dedicated sounds for jump, landing, collisions, the wife's slap, coins, glass break, and bonuses.
- The CI workflow downloads the sample MP3s from Hugging Face, verifies each Hugging Face SHA-256 checksum, validates the SFXMint MP3 signature and size, and packages all audio into the APK assets.
- Runtime sound playback uses local relative paths only; no network request is made by the game for sound effects.
- Preserves the existing EFFECTS ON/OFF preference and all music controls/custom music behavior.
- Keeps the existing Web Audio synthesis as fallback for sound events without a mapped MP3.

## Selected audio mapping
| Game event | Local file | Hugging Face sample |
|---|---|---|
| Jump | `jump.mp3` | `retro-game-jump-01.mp3` |
| Landing | `land.mp3` | `skateboard-roll-and-landing-01.mp3` |
| Collision | `hit.mp3` | `retro-game-hit-02.mp3` |
| Wife slap | `slap.mp3` | `impact-slam-35.mp3` |
| Beer/glass break | `glass.mp3` | `glass-shatter-01.mp3` |
| Coin pickup | `coin.mp3` | `ready-coin-04.mp3` |
| Bonus/shield/success | `powerup.mp3` | `retro-game-power-up-31.mp3` |\n| Successful dodge | `soft-giggle.mp3` | SFXMint Soft Giggle (CC0 1.0) |

Dataset: https://huggingface.co/datasets/flreey/sfxmint-cc0-sound-effects
Dataset license: CC0 1.0, as declared by the dataset.

## Build and verification
- GitHub Actions workflow: `.github/workflows/android.yml`.
- CI checks the embedded JavaScript, downloads and verifies all MP3 assets, builds the debug APK, and uploads the APK artifact.
- A successful workflow run is required before calling the APK ready. Physical-device listening and offline playback remain separate QA steps.

## Next steps
1. Verify the Android CI run and download the debug APK artifact.
2. Install on a physical Android device and listen to every mapped effect with EFFECTS ON and OFF.
3. Confirm music playback and custom music remain unchanged.
4. Perform offline playback test with airplane mode enabled.
5. Check release signing and Play Console requirements separately.
