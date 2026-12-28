# Build report — Build 012

- Version: 1.4.8 (versionCode 12).
- Target: Husband, Run! Android app (`com.pvul.husbandrun`).
- Scope: offline sound-effect integration only; gameplay mechanics and progression are unchanged.

## Selected CC0 SFXMint assets
| Game event | Bundled file | Source |
|---|---|---|
| Jump | `jump.mp3` | `retro-game-jump-01.mp3` |
| Landing | `land.mp3` | `impact-thud-65.mp3` |
| General impact/collision | `hit.mp3` | `impact-punch-67.mp3` |
| Wife slap | `punch.mp3` | `impact-punch-67.mp3` |
| Coin pickup | `coin.mp3` | `retro-game-coin-52.mp3` |
| Bonus/success/shield | `win.mp3` | `feedback-level-up-71.mp3` |
| Beer/glass break | `glass.mp3` | `glass-shatter-47.mp3` |

All selected source pages declare CC0 1.0. The CI workflow downloads the MP3 files and checks that each file is non-empty and has an MPEG audio signature before packaging.

## Compatibility and preservation
- Existing EFFECTS ON/OFF state and `husbandrun_sfx` localStorage key are preserved.
- Existing music generation, music toggle, track selection, and custom music selection are not modified.
- Unmapped sound events retain their existing synthesized Web Audio implementation.
- No runtime sound URL points to an external host.

## Test status
- JavaScript syntax CI: pending.
- MP3 download and file validation: pending.
- Android debug APK build: pending.
- APK artifact upload: pending.
- Physical-device listening and airplane-mode test: pending.

## Release decision
No install link should be shared until CI completes successfully and the debug APK artifact is confirmed. A successful CI build alone does not replace physical-device audio QA.
