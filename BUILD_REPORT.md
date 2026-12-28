# Build report — Build 013

- Version: 1.4.9 (versionCode 13).
- Target: Husband, Run! Android app (`com.pvul.husbandrun`).
- Scope: use Soft Giggle only when successfully clearing a bad obstacle while airborne; retain other gameplay and audio mappings.
- Added `soft-giggle.mp3` from SFXMint Soft Giggle, CC0 1.0; playback volume is 0.58.
- CI downloads the MP3 directly from SFXMint, checks file size and MPEG signature, and packages it locally for offline playback.
- CI, APK artifact and device audio QA: pending.

---

# Previous build report — Build 012

- Version: 1.4.8 (versionCode 12).
- Target: Husband, Run! Android app (`com.pvul.husbandrun`).
- Scope: offline sound-effect integration only; gameplay mechanics and progression are unchanged.

## Selected CC0 Hugging Face sample assets
| Game event | Bundled file | Source sample |
|---|---|---|
| Jump | `jump.mp3` | `retro-game-jump-01.mp3` |
| Landing | `land.mp3` | `skateboard-roll-and-landing-01.mp3` |
| General impact/collision | `hit.mp3` | `retro-game-hit-02.mp3` |
| Wife slap | `slap.mp3` | `impact-slam-35.mp3` |
| Beer/glass break | `glass.mp3` | `glass-shatter-01.mp3` |
| Coin pickup | `coin.mp3` | `ready-coin-04.mp3` |
| Bonus/success/shield | `powerup.mp3` | `retro-game-power-up-31.mp3` |

- Dataset: https://huggingface.co/datasets/flreey/sfxmint-cc0-sound-effects
- Declared license: CC0 1.0.
- CI downloads the sample files from Hugging Face and verifies each SHA-256 checksum before packaging.

## Compatibility and preservation
- Existing EFFECTS ON/OFF state and `husbandrun_sfx` localStorage key are preserved.
- Existing music generation, music toggle, track selection, and custom music selection are not modified.
- Unmapped sound events retain their existing synthesized Web Audio implementation.
- No runtime sound URL points to an external host.

## Test status
- JavaScript syntax CI: pending.
- Audio downloads and SHA-256 verification: pending.
- Android debug APK build: pending.
- APK artifact upload: pending.
- Physical-device listening and airplane-mode test: pending.

## Release decision
No install link should be shared until CI completes successfully and the debug APK artifact is confirmed. A successful CI build alone does not replace physical-device audio QA.
