# Build report — Build 015

- Version: 1.5.1 (versionCode 15).
- Scope: visual polish, camera framing, obstacle readability and more deliberate pacing.
- Reduced camera zoom, slowed the speed curve and increased minimum obstacle spacing.
- Added approach indicators with localized action prompts and estimated time-to-contact.
- Improved HUD contrast, background depth and running motion trails.
- CI: passed in GitHub Actions run 150.
- Debug APK artifact: `HusbandRun-debug-apk`, 6,285,928 bytes.
- Release AAB artifact: `HusbandRun-release-aab`, 6,101,648 bytes.
- Physical-device visual/readability and pacing QA: pending.

---

# Previous build report — Build 014

- Version: 1.5.0 (versionCode 14).
- Target: Husband, Run! Android app (`com.pvul.husbandrun`).
- Scope: replace procedural background music with locally bundled CC0 compositions; add separate persistent music/SFX volume controls.
- Added a dedicated menu theme and four selectable gameplay tracks from the Hugging Face Purple Maple game-BGM dataset.
- Added local OGG playback and retained custom music import.
- Preserved gameplay mechanics, existing SFX mappings, music/effects toggles and progress persistence.
- CI: passed (GitHub Actions run 147).
- Debug APK artifact: `HusbandRun-debug-apk`, 6,285,300 bytes.
- Release AAB artifact: `HusbandRun-release-aab`, 6,101,144 bytes.
- Physical-device audio QA: pending.

## Selected CC0 background music
| Game context | Bundled file | Dataset track |
|---|---|---|
| Menu | `pm-23-musicbox-horizon-loop.ogg` | Musicbox Horizon |
| Gameplay | `pm-25-pixel-hero-dash-loop.ogg` | Pixel Hero Dash |
| Gameplay | `pm-26-dungeon-bit-crawler-loop.ogg` | Dungeon Bit Crawler |
| Gameplay | `pm-55-sky-island-8bit-loop.ogg` | Sky Island 8bit |
| Gameplay | `pm-56-cyber-castle-16bit-loop.ogg` | Cyber Castle 16bit |

- Dataset: https://huggingface.co/datasets/AI-Purple-maple/purplemaple-anime-game-bgm
- Each selected track is marked CC0-1.0 in the dataset metadata.
- Audio format: 48 kHz stereo OGG Vorbis.
- Runtime music playback uses local Android assets.

## Audio controls
- Music volume: 0–100%, stored as `husbandrun_music_volume`.
- SFX volume: 0–100%, stored as `husbandrun_sfx_volume`.
- Existing music/effects ON/OFF controls and custom audio import are preserved.

## Risks and outstanding QA
- Soft Giggle still streams from SFXMint and is not yet available offline.
- Confirm actual audio balance and seamless loop points on a physical Android device.
- Verify volume settings survive app restart.
- Verify the custom music import replaces bundled playback and can be disabled/recovered cleanly.
- Confirm all game events remain audible with the new SFX volume scaling.

## Release decision
No Build 014 install link should be shared until CI completes successfully and both APK/AAB artifacts are confirmed. A successful CI build does not replace physical-device audio QA.
