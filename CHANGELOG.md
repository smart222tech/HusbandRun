# Changelog

## Build 016 — 1.5.2 — Offline SFX and event feedback
- Bundled Soft Giggle locally from the Hugging Face SFXMint CC0 sample set and verified its SHA-256 checksum.
- Added a referee whistle for boss arrival and a trumpet fanfare for major success/mission rewards.
- Removed the runtime SFXMint URL; all built-in game music and effects now play from local assets.
- Bumped Android version to 1.5.2 (versionCode 16).


## Build 015 — 1.5.1 — Visual polish and readable pacing
- Reduced camera zoom and slowed the speed progression.
- Increased minimum obstacle spacing and added action/time-to-contact warning cues.
- Improved HUD contrast, floor depth, background clouds and running motion trails.
- Bumped Android version to 1.5.1 (versionCode 15).


## Build 014 — 1.5.0 — Full music replacement
- Replaced the ten procedural background-music patterns with five CC0 OGG compositions from Hugging Face.
- Added a separate menu theme and four selectable gameplay tracks.
- Added independent persistent music and sound-effect volume controls.
- Preserved custom music import, music/effects toggles, game progression and existing SFX mappings.
- Bundled the music in Android assets for offline playback.
- Bumped Android version to 1.5.0 (versionCode 14).

## Build 013 — 1.4.9 — Soft dodge reaction
- Added SFXMint Soft Giggle (CC0 1.0) for successfully clearing a bad obstacle while airborne.
- Reduced the giggle playback volume to 0.58.
- The dodge giggle currently streams from SFXMint; it therefore needs an internet connection.
- Kept the slap, jump, landing, bonus, coin and other sound mappings unchanged.
- Bumped Android version to 1.4.9 (versionCode 13).

## Build 012 — 1.4.8 — Offline CC0 sound effects
- Added locally bundled Hugging Face CC0 MP3 effects for jumping, landing, collisions, the wife's slap, glass break, coin pickup, and bonuses.
- Added CI download and SHA-256 validation for selected sample files.
- Added local audio playback routing with cloned Audio nodes for overlapping one-shot effects.
- Preserved the EFFECTS ON/OFF toggle and localStorage preference.
- Retained synthesized Web Audio effects for unmapped event types.
- Bumped Android version to 1.4.8 (versionCode 12).

## 2026-12-23
- Added product roadmap, localized store listing drafts, Play Console checklist, privacy-policy preparation checklist, and GitHub Pages setup.
- Added Android CI documentation and consolidated Android build responsibility in `.github/workflows/android.yml`.

> A successful debug APK build does not imply a release-signed AAB or a Play-ready release.
